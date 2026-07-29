package main;

import database.ConexiuneBD;
import utile.GeneratorDate;
import java.sql.*;
import java.util.*;
import java.util.concurrent.*;

public class IdentificareADN {

    private static final int NR_THREADURI = 4;
    private static int totalPersoane = 0;

    // Clasa pentru un profil ADN (simplificat)
    static class Profil {
        int id;
        String nume;
        String prenume;
        String cnp;
        double[] alele = new double[8];

        Profil(int id, String nume, String prenume, String cnp) {
            this.id = id;
            this.nume = nume;
            this.prenume = prenume;
            this.cnp = cnp;
        }
    }

    // Clasa pentru rezultat
    static class Rezultat implements Comparable<Rezultat> {
        int id;
        String nume;
        String prenume;
        String cnp;
        double scor;
        int threadId;

        Rezultat(int id, String nume, String prenume, String cnp, double scor, int threadId) {
            this.id = id;
            this.nume = nume;
            this.prenume = prenume;
            this.cnp = cnp;
            this.scor = scor;
            this.threadId = threadId;
        }

        @Override
        public int compareTo(Rezultat o) {
            return Double.compare(o.scor, this.scor);
        }
    }

    public static void main(String[] args) {
        System.out.println("\n SISTEM PARALEL DE IDENTIFICARE ADN \n");

        try {
            // PAS 1: Generam o proba ADN (de la locul crimei)
            double[] probaCrima = genereazaProbaCrima();
            System.out.println(" PROBA ADN GASITA LA LOCUL CRIMEI:");
            afiseazaProfil(probaCrima);

            // PAS 2: Aflam cate persoane sunt in baza
            totalPersoane = getNumarPersoane();
            System.out.println("\n In baza de date: " + totalPersoane + " persoane");

            // PAS 3: Pornim cautarea paralela
            System.out.println("\n Pornim " + NR_THREADURI + " thread-uri pentru cautare...\n");

            long startTime = System.currentTimeMillis();
            List<Rezultat> rezultate = cautaInParalel(probaCrima);
            long endTime = System.currentTimeMillis();

            // PAS 4: Afisam rezultatele
            afiseazaRezultate(rezultate, (endTime - startTime) / 1000.0);

        } catch (Exception e) {
            System.out.println("Eroare: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Genereaza o proba ADN random
    private static double[] genereazaProbaCrima() {
        double[] proba = new double[8];
        Random rand = new Random();
        for (int i = 0; i < 8; i++) {
            proba[i] = Math.round((5.0 + rand.nextDouble() * 25.0) * 10) / 10.0;
        }
        return proba;
    }

    // Afiseaza un profil ADN
    private static void afiseazaProfil(double[] profil) {
        String[] markeri = {"D3S1358", "vWA", "FGA", "D8S1179"};
        for (int i = 0; i < 4; i++) {
            System.out.println("   " + markeri[i] + ": " + profil[i*2] + " / " + profil[i*2+1]);
        }
    }

    // Numarul total de persoane
    private static int getNumarPersoane() throws SQLException {
        String sql = "SELECT COUNT(*) FROM Persoana";
        try (Connection conn = ConexiuneBD.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }

    // Cautare paralela in baza de date
    private static List<Rezultat> cautaInParalel(double[] proba) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(NR_THREADURI);
        List<Future<List<Rezultat>>> futures = new ArrayList<>();

        int persoanePerThread = totalPersoane / NR_THREADURI;

        for (int i = 0; i < NR_THREADURI; i++) {
            final int threadId = i + 1;
            final int startId = i * persoanePerThread + 1;
            final int endId = (i == NR_THREADURI - 1) ? totalPersoane : (i + 1) * persoanePerThread;

            futures.add(executor.submit(() -> {
                System.out.println("Thread " + threadId + " cauta ID-urile " + startId + " - " + endId);
                List<Rezultat> rezultateThread = new ArrayList<>();

                String sql = "SELECT p.ID, p.Nume, p.Prenume, p.CNP, " +
                        "pa.D3S1358_a1, pa.D3S1358_a2, pa.vWA_a1, pa.vWA_a2, " +
                        "pa.FGA_a1, pa.FGA_a2, pa.D8S1179_a1, pa.D8S1179_a2 " +
                        "FROM Persoana p JOIN ProfilADN pa ON p.ID = pa.IdPersoana " +
                        "WHERE p.ID BETWEEN ? AND ?";

                try (Connection conn = ConexiuneBD.getConnection();
                     PreparedStatement stmt = conn.prepareStatement(sql)) {

                    stmt.setInt(1, startId);
                    stmt.setInt(2, endId);
                    ResultSet rs = stmt.executeQuery();

                    while (rs.next()) {
                        double[] profilBD = new double[8];
                        profilBD[0] = rs.getDouble("D3S1358_a1");
                        profilBD[1] = rs.getDouble("D3S1358_a2");
                        profilBD[2] = rs.getDouble("vWA_a1");
                        profilBD[3] = rs.getDouble("vWA_a2");
                        profilBD[4] = rs.getDouble("FGA_a1");
                        profilBD[5] = rs.getDouble("FGA_a2");
                        profilBD[6] = rs.getDouble("D8S1179_a1");
                        profilBD[7] = rs.getDouble("D8S1179_a2");

                        double scor = calculeazaScor(proba, profilBD);

                        if (scor >= 50) {
                            rezultateThread.add(new Rezultat(
                                    rs.getInt("ID"), rs.getString("Nume"),
                                    rs.getString("Prenume"), rs.getString("CNP"),
                                    scor, threadId
                            ));
                        }
                    }
                }
                System.out.println("Thread " + threadId + " a gasit " + rezultateThread.size() + " potriviri");
                return rezultateThread;
            }));
        }

        // Colectam rezultatele
        List<Rezultat> toateRezultatele = new ArrayList<>();
        for (Future<List<Rezultat>> future : futures) {
            toateRezultatele.addAll(future.get());
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        Collections.sort(toateRezultatele);
        return toateRezultatele;
    }

    // Calculeaza scorul de potrivire intre doua profile
    private static double calculeazaScor(double[] a, double[] b) {
        double suma = 0;
        for (int i = 0; i < 8; i++) {
            double dif = Math.abs(a[i] - b[i]);
            if (dif < 0.1) suma += 1.0;
            else if (dif < 0.3) suma += 0.9;
            else if (dif < 0.5) suma += 0.8;
            else if (dif < 0.7) suma += 0.7;
            else if (dif < 1.0) suma += 0.6;
            else if (dif < 1.5) suma += 0.4;
            else if (dif < 2.0) suma += 0.2;
            else suma += 0.0;
        }
        return (suma / 8.0) * 100;
    }

    // Afiseaza rezultatele
    private static void afiseazaRezultate(List<Rezultat> rezultate, double timp) {
        System.out.println("\n REZULTATE CAUTARE ");
        System.out.println("Timp cautare: " + String.format("%.2f", timp) + " secunde");
        System.out.println("Total profile analizate: " + totalPersoane);
        System.out.println("Potriviri gasite: " + rezultate.size());

        if (rezultate.isEmpty()) {
            System.out.println("\n Nu s-a gasit nicio potrivire semnificativa!");
            return;
        }

        System.out.println("\n TOP 3 CELE MAI BUNE POTRIVIRI:\n");
        System.out.println("| Nume               | Scor    | Thread | Status              |\n");


        for (int i = 0; i < Math.min(3, rezultate.size()); i++) {
            Rezultat r = rezultate.get(i);
            String status;
            if (r.scor >= 90) status = "POTRIVIRE CERTA";
            else if (r.scor >= 70) status = "POTRIVIRE PROBABILA";
            else status = "POTRIVIRE SLABA";

            System.out.printf("| %-17s | %6.2f%% |  %d    | %s |\n",
                    r.nume + " " + r.prenume.charAt(0) + ".",
                    r.scor, r.threadId, status);
        }

        // Cel mai bun rezultat
        Rezultat best = rezultate.get(0);
        System.out.println("\n CEA MAI BUNA POTRIVIRE:");
        System.out.println("Nume: " + best.nume + " " + best.prenume);
        System.out.println("CNP: " + best.cnp);
        System.out.println("Scor: " + String.format("%.2f", best.scor) + "%");

        // Verdict
        System.out.println("\n VERDICT FINAL:");
        if (best.scor >= 90) {
            System.out.println(" PERSOANA IDENTIFICATA! (potrivire certa)");
            System.out.println(" Se poate emite mandat de arestare!");
        } else if (best.scor >= 70) {
            System.out.println(" POSIBIL SUSPECT! (necesita verificari suplimentare)");
            System.out.println(" Se recomanda teste ADN suplimentare");
        } else {
            System.out.println(" NU EXISTA O POTRIVIRE CERTA in baza de date");
            System.out.println(" Suspectul nu este in baza de date");
        }

        System.out.println("\n Am finalizat cautarea cu succes! :D ");
    }
}