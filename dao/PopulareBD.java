package dao;
import modele.*;
import utile.GeneratorDate;
import database.ConexiuneBD;
import java.sql.*;
import java.util.*;
import java.util.concurrent.*;

public class PopulareBD {

    //  CONSTANTE
    // Aici setam cate date vrem sa generam
    private static final int NUMAR_THREADURI = 4;        // Cate fire de executie folosim
    private static final int NUMAR_PERSOANE = 2000;      // MINIM 2000 de persoane (cerinta)
    private static final int NUMAR_CAZURI = 500;         // 500 de cazuri penale
    private static final int MARIME_BATCH = 100;         // Cate inseram odata (pentru viteza)

    //  VARIABILE PENTRU STATISTICI
    // Acestea vor fi accesate de toate thread-urile
    private static int totalPersoane = 0;
    private static int totalProfileADN = 0;
    private static int totalAmprente = 0;
    private static int totalCazuri = 0;
    private static int totalCaziere = 0;
    private static int totalBunuri = 0;
    private static int totalModuriOperare = 0;
    private static int totalUtilizatori = 0;

    public static void main(String[] args) {
        System.out.println(" POPULAREA BAZEI DE DATE ");
        System.out.println("Vom genera urmatoarele date:");
        System.out.println("  - " + NUMAR_PERSOANE + " persoane");
        System.out.println("  - " + NUMAR_CAZURI + " cazuri penale");
        System.out.println("  - 5 amprente pentru fiecare persoana");
        System.out.println("  - Bunuri pentru fiecare persoana");
        System.out.println("  - Caziere pentru unele persoane");
        System.out.println("Folosim " + NUMAR_THREADURI + " thread-uri care lucreaza in paralel\n");

        // Masuram timpul de inceput
        long timpInceput = System.currentTimeMillis();

        // PAS 1: Inseram cazurile penale
        try {
            inserareCazuriParalela();
        } catch (Exception e) {
            System.out.println("EROARE la inserarea cazurilor: " + e.getMessage());
            e.printStackTrace();
        }

        // PAS 2: Inseram persoanele si datele lor
        try {
            inserarePersoaneParalela();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // PAS 3: Inseram utilizatorii sistemului
        try {
            inserareUtilizatori();
        } catch (Exception e) {
            System.out.println("EROARE la inserarea utilizatorilor: " + e.getMessage());
            e.printStackTrace();
        }

        // Calculam timpul total
        long timpSfarsit = System.currentTimeMillis();
        double timpSecunde = (timpSfarsit - timpInceput) / 1000.0;

        // Afisam rezultatele
        afisareStatistici(timpSecunde);
    }

    // METODA 1: Inserare cazuri penale
    private static void inserareCazuriParalela() throws Exception {
        System.out.println("\nIncepem inserarea a " + NUMAR_CAZURI + " cazuri penale.");

        // Cream un "pool" de thread-uri
        ExecutorService executor = Executors.newFixedThreadPool(NUMAR_THREADURI);

        // Lista unde pastram rezultatele fiecarui thread
        List<Future<Integer>> listaRezultate = new ArrayList<>();

        // Calculam cate cazuri da la fiecare thread
        int cazuriPerThread = NUMAR_CAZURI / NUMAR_THREADURI;
        int rest = NUMAR_CAZURI % NUMAR_THREADURI;

        // Cream cate un task pentru fiecare thread
        for (int i = 0; i < NUMAR_THREADURI; i++) {
            final int idThread = i + 1;  // ID-ul thread-ului (1, 2, 3, 4)

            // Calculam cate cazuri are acest thread
            int nrCazuriThread;
            if (i == NUMAR_THREADURI - 1) {
                // Ultimul thread primeste si restul
                nrCazuriThread = cazuriPerThread + rest;
            } else {
                nrCazuriThread = cazuriPerThread;
            }

            //CE FACE FIECARE THREAD
            Callable<Integer> task = new Callable<Integer>() {
                @Override
                public Integer call() throws Exception {
                    System.out.println(" Thread " + idThread + " incepe - va insera " + nrCazuriThread + " cazuri");

                    // Cream obiectele care fac inserarea in baza de date
                    CazPenalDAO cazDAO = new CazPenalDAO();
                    ModOperareDAO modDAO = new ModOperareDAO();

                    int countCazuri = 0;  // Cate a inserat pana acum

                    // Inseram in bucati (batch-uri) pentru ca e mai rapid
                    for (int j = 0; j < nrCazuriThread; j += MARIME_BATCH) {
                        // Cate cazuri punem in aceasta bucata
                        int catDeMareBatch = MARIME_BATCH;
                        if (j + MARIME_BATCH > nrCazuriThread) {
                            catDeMareBatch = nrCazuriThread - j;
                        }

                        //PAS 1: Generam cazurile pentru aceasta bucata
                        List<CazPenal> listaCazuri = new ArrayList<>();

                        for (int k = 0; k < catDeMareBatch; k++) {
                            // Cream un caz nou cu date random
                            CazPenal caz = new CazPenal(
                                    GeneratorDate.randomTipInfractiune(),  // Tipul faptei
                                    GeneratorDate.randomGravitate(),       // Cat de grav e
                                    GeneratorDate.randomOras(),            // Unde s-a intamplat
                                    GeneratorDate.randomData(),            // Cand s-a intamplat
                                    GeneratorDate.randomStatusCaz()        // In ce stare e cazul
                            );
                            listaCazuri.add(caz);
                        }

                        // PAS 2: Inseram cazurile in baza de date
                        List<Integer> iduriCazuri = cazDAO.insertBatch(listaCazuri);
                        countCazuri += iduriCazuri.size();

                        //PAS 3: Pentru fiecare caz, adaugam moduri de operare
                        for (int idCaz : iduriCazuri) {
                            // Fiecare caz are 1-3 moduri de operare
                            int nrModuri = GeneratorDate.random.nextInt(3) + 1;  // 1, 2 sau 3

                            List<ModOperare> listaModuri = new ArrayList<>();

                            for (int m = 0; m < nrModuri; m++) {
                                ModOperare mod = new ModOperare(
                                        idCaz,                                   // ID-ul cazului
                                        GeneratorDate.randomMetodaIntrare(),    // Cum a intrat infractorcul/criminalul
                                        GeneratorDate.randomInstrumente(),      // Ce instrumente a folosit
                                        GeneratorDate.randomSemnatura()         // Ce a lasat in urma
                                );
                                listaModuri.add(mod);
                            }

                            // Inseram toate modurile de operare
                            modDAO.insertBatch(listaModuri);

                            // Adunam la statistici (sincronizat ca sa nu se incurce thread-urile)
                            synchronized (PopulareBD.class) {
                                totalModuriOperare += listaModuri.size();
                            }
                        }

                        // Afisam progresul din 200 in 200
                        if (j % 200 == 0) {
                            System.out.println(" Thread " + idThread + ": a inserat " + j + " din " + nrCazuriThread + " cazuri");
                        }
                    }

                    // Adunam la statisticile totale
                    synchronized (PopulareBD.class) {
                        totalCazuri += countCazuri;
                    }

                    System.out.println(" Thread " + idThread + " a terminat - a inserat " + countCazuri + " cazuri");
                    return countCazuri;
                }
            };

            // Trimitem thread-ul sa lucreze
            Future<Integer> rezultat = executor.submit(task);
            listaRezultate.add(rezultat);
        }

        // Asteptam sa termine TOATE thread-urile
        for (Future<Integer> rezultat : listaRezultate) {
            rezultat.get();  // .get() asteapta pana termina thread-ul
        }

        // Oprim executorul
        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        System.out.println(" Gata cu cazurile! Total: " + totalCazuri + " cazuri");
    }

    //METODA 2: Inserare persoane
    private static void inserarePersoaneParalela() throws Exception {
        System.out.println("\nIncepem inserarea a " + NUMAR_PERSOANE + " persoane.");

        ExecutorService executor = Executors.newFixedThreadPool(NUMAR_THREADURI);
        List<Future<Integer>> listaRezultate = new ArrayList<>();

        int persoanePerThread = NUMAR_PERSOANE / NUMAR_THREADURI;
        int rest = NUMAR_PERSOANE % NUMAR_THREADURI;

        for (int i = 0; i < NUMAR_THREADURI; i++) {
            final int idThread = i + 1;

            int nrPersoaneThread;
            if (i == NUMAR_THREADURI - 1) {
                nrPersoaneThread = persoanePerThread + rest;
            } else {
                nrPersoaneThread = persoanePerThread;
            }

            Callable<Integer> task = new Callable<Integer>() {
                @Override
                public Integer call() throws Exception {
                    System.out.println(" Thread " + idThread + " incepe - va insera " + nrPersoaneThread + " persoane");

                    // Pregatim toate DAO-urile de care avem nevoie
                    PersoanaDAO persoanaDAO = new PersoanaDAO();
                    ProfilADNDAO profilDAO = new ProfilADNDAO();
                    AmprentaDAO amprentaDAO = new AmprentaDAO();
                    BunuriPersoanaDAO bunuriDAO = new BunuriPersoanaDAO();

                    int countPersoane = 0;

                    for (int j = 0; j < nrPersoaneThread; j += MARIME_BATCH) {
                        int catDeMareBatch = MARIME_BATCH;
                        if (j + MARIME_BATCH > nrPersoaneThread) {
                            catDeMareBatch = nrPersoaneThread - j;
                        }

                        //PAS 1: GENERAM PERSOANELE
                        List<Persoana> listaPersoane = new ArrayList<>();

                        for (int k = 0; k < catDeMareBatch; k++) {
                            Persoana p = new Persoana(
                                    GeneratorDate.randomNume(),
                                    GeneratorDate.randomPrenume(),
                                    GeneratorDate.randomCNP(),
                                    GeneratorDate.randomOras(),
                                    GeneratorDate.randomSex(),
                                    GeneratorDate.randomOcupatie()
                            );
                            listaPersoane.add(p);
                        }

                        // PAS 2: INSERAM PERSOANELE
                        List<Integer> iduriPersoane = persoanaDAO.insertBatch(listaPersoane);
                        countPersoane += iduriPersoane.size();

                        // PAS 3: PENTRU FIECARE PERSOANA, ADAUGAM CELELALTE DATE
                        for (int idPersoana : iduriPersoane) {

                            // ADAUGAM PROFIL ADN
                            ProfilADN profil = new ProfilADN(
                                    idPersoana,
                                    GeneratorDate.randomAlela(),  // D3S1358 alela 1
                                    GeneratorDate.randomAlela(),  // D3S1358 alela 2
                                    GeneratorDate.randomAlela(),  // vWA alela 1
                                    GeneratorDate.randomAlela(),  // vWA alela 2
                                    GeneratorDate.randomAlela(),  // FGA alela 1
                                    GeneratorDate.randomAlela(),  // FGA alela 2
                                    GeneratorDate.randomAlela(),  // D8S1179 alela 1
                                    GeneratorDate.randomAlela(),  // D8S1179 alela 2
                                    GeneratorDate.randomSursaADN(),
                                    GeneratorDate.randomData()
                            );

                            List<ProfilADN> listaProfile = new ArrayList<>();
                            listaProfile.add(profil);
                            profilDAO.insertBatch(listaProfile);

                            // ADAUGAM 5 AMPRENTE
                            List<Amprenta> listaAmprente = new ArrayList<>();

                            // Lista cu cele 5 degete (o varianta mai simpla)
                            String[] degete = {"Police", "Aratator", "Mijlociu", "Inelar", "Mic"};

                            for (int d = 0; d < 5; d++) {
                                Amprenta a = new Amprenta(
                                        idPersoana,
                                        degete[d] + " stanga",  // Numele degetului
                                        GeneratorDate.randomHash(),
                                        GeneratorDate.randomScorCalitate(),
                                        GeneratorDate.randomData()
                                );
                                listaAmprente.add(a);
                            }
                            amprentaDAO.insertBatch(listaAmprente);

                            // ADAUGAM BUNURI (3-5 BUNURI)
                            int nrBunuri = GeneratorDate.random.nextInt(3) + 3;  // 3, 4 sau 5
                            List<BunuriPersoana> listaBunuri = new ArrayList<>();

                            for (int b = 0; b < nrBunuri; b++) {
                                BunuriPersoana bun = new BunuriPersoana(
                                        idPersoana,
                                        GeneratorDate.randomBun(),
                                        GeneratorDate.randomValoare()
                                );
                                listaBunuri.add(bun);
                            }
                            bunuriDAO.insertBatch(listaBunuri);

                            //DACA ARE CAZIER (30% SANSE)
                            if (GeneratorDate.random.nextInt(100) < 30) {
                                // Aici am pus o varianta simplificata
                                // (in realitate ar trebui sa luam cazuri random din baza)
                                System.out.println(" Persoana " + idPersoana + " are cazier.");
                            }

                            // Adunam la statistici
                            synchronized (PopulareBD.class) {
                                totalProfileADN++;
                                totalAmprente += 5;
                                totalBunuri += nrBunuri;
                            }
                        }

                        if (j % 400 == 0) {
                            System.out.println(" Thread " + idThread + ": a inserat " + j + " din " + nrPersoaneThread + " persoane");
                        }
                    }

                    synchronized (PopulareBD.class) {
                        totalPersoane += countPersoane;
                    }

                    System.out.println(" Thread " + idThread + " a terminat - a inserat " + countPersoane + " persoane");
                    return countPersoane;
                }
            };

            listaRezultate.add(executor.submit(task));
        }

        for (Future<Integer> rezultat : listaRezultate) {
            rezultat.get();
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);
    }

    // ===== METODA 3: Inserare utilizatori =====
    private static void inserareUtilizatori() throws Exception {
        System.out.println("\n Inseram utilizatorii sistemului...");

        UtilizatorDAO utilizatorDAO = new UtilizatorDAO();
        List<Utilizator> listaUtilizatori = new ArrayList<>();

        // Lista de roluri posibile
        String[] roluri = {"Administrator", "Criminalist", "Ofiter", "Procuror"};

        // Generam 20 de utilizatori
        for (int i = 0; i < 20; i++) {
            String nume = GeneratorDate.randomNume() + " " + GeneratorDate.randomPrenume();
            String parola = "parola" + i;  // Parola simpla pentru test
            String rol = roluri[GeneratorDate.random.nextInt(roluri.length)];

            Utilizator u = new Utilizator(nume, parola, rol);
            listaUtilizatori.add(u);
        }

        utilizatorDAO.insertBatch(listaUtilizatori);
        totalUtilizatori = listaUtilizatori.size();

        System.out.println(" S-au inserat " + totalUtilizatori + " utilizatori");
    }

    // ===== METODA 4: Afisare statistici =====
    private static void afisareStatistici(double timpSecunde) {
        System.out.println("\n STATISTICI FINALE ");
        System.out.println(" Timp total: " + String.format("%.2f", timpSecunde) + " secunde");
        System.out.println(" Thread-uri folosite: " + NUMAR_THREADURI);
        System.out.println("\n Ce am inserat:");
        System.out.println("  Persoane: " + totalPersoane);
        System.out.println(" Profile ADN: " + totalProfileADN);
        System.out.println(" Amprente: " + totalAmprente);
        System.out.println(" Cazuri: " + totalCazuri);
        System.out.println(" Bunuri: " + totalBunuri);
        System.out.println(" Utilizatori: " + totalUtilizatori);

        int totalGeneral = totalPersoane + totalProfileADN + totalAmprente +
                totalCazuri + totalBunuri + totalUtilizatori;

        System.out.println("\n TOTAL INREGISTRARI: " + totalGeneral);
        System.out.println(" Viteza: " + String.format("%.2f", totalGeneral / timpSecunde) + " inreg/secunda");

        System.out.println("\n BAZA DE DATE ESTE POPULATA! :)");

    }
}