package utile;
import modele.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.Random;
import java.util.Date;
import java.util.Calendar;
import java.util.HashSet;

public class GeneratorDate {
    public static final Random random = ThreadLocalRandom.current();

    //facem array-uri pentru date intr-un mod aleator, random:
    //pentru nume:
    private static final String[] NUME = {"Amza", "Barbu", "Calinescu", "Dinu", "Enache", "Florinescu", "Gherman", "Huidu", "Ivanovici", "Jianu", "Lupu", "Marinescu", "Neagoe", "Oprea", "Parvu"};
    private static final String[] PRENUME = {"Anca", "Bogdan", "Carina", "David", "Elena", "Florin", "Georgiana", "Horia", "Ileana", "Jean", "Laura", "Marius", "Natalia", "Ovidiu", "Paula"};
    private static final String[] ORASE = {"Alba-Iulia", "Bucuresti", "Craiova", "Constanta", "Deva", "Focsani", "Giurgiu", "Iasi", "Jimbolia", "Lugoj", "Miercurea-Ciuc", "Oradea", "Piatra-Neamt", "Resita", "Targoviste"};
    private static final String[] OCUPATII = {"Lucrator comercial", "Medic", "Asistent Medical", "Inginer Software", "Mecanic Auto", "Agent Politie", "Ofiter", "Profesor", "Inginer Constructii", "Bucatar"};
    private static final String[] TIP_INFRACTIUNE = {"Furt", "Omor", "Trafic de droguri", "Trafic de persoane"};
    private static final String[] GRAVITATE = {"Mica", "Medie", "Ridicata", "Foarte ridicata"};
    private static final String[] STATUS_CAZ = {"Deschis", "In curs de rezolvare", "Rezolvat", "Arhivat"};
    private static final String[] TIP_PROBA = {"ADN", "Amprente", "Arma", "Fotografie", "Obiect ascutit", "Articol vestimentar", "Inregistrare"};
    private static final String[] SURSA_ADN = {"Sange", "Saliva", "Par", "Piele/mucoase", "Lichid seminal", "Urina"};
    private static final String[] METODA_POTRIVIRE = {"Test PCR", "Analiza markerilor STR", "mtDNA", "Y-STR"};
    private static final String[] STATUS_CORELARE = {"In asteptare", "Preliminar", "Confirmat", "Respins"};
    private static final String[] TIP_DEGET = {"Police Drept", "Aratator Drept", "Mijlociu Drept", "Inelar Drept", "Mic Drept", "Police Stang", "Aratator Stang", "Mijlociu Stang", "Inelar Stang", "Mic Stang"};
    private static final String[] PEDEAPSA = {"Amenda", "Inchisoare 1 an", "Munca in folosul comunitatii", "Inchisoare 3 ani", "Inchisoare 5 ani", "Inchisoare 10 ani"};
    private static final String[] BUNURI = {"Smartphone", "Laptop", "Teren intravilan", "Teren extravilan", "Casa", "Bijuterii", "Ceasuri", "Apartament", "Masina"};
    private static final String[] METODA_INTRARE = {"Spargerea geamului", "Fortarea incuietorii usii", "Chei potrivite"};
    private static final String[] INSTRUMENTE = {"Cutit", "Arma", "Fierastrau", "Foarfece", "Maceta"};
    private static final String[] ROL_UTILIZATOR = {"Administrator", "Specilaist Criminialist", "Ofiter", "Locotenent", "Comisar", "Procuror", "Judecator"};

    //metodele de generare de valori random sunt:
    public static String randomNume() {return NUME[random.nextInt(NUME.length)];}
    public static String randomPrenume() {return PRENUME[random.nextInt(PRENUME.length)];}
    public static String randomOras() {return ORASE[random.nextInt(ORASE.length)];}
    public static String randomOcupatie() {return OCUPATII[random.nextInt(OCUPATII.length)];}
    private static java.util.HashSet<String> cnpFolosite = new java.util.HashSet<>();
    private static int contorCNP = 1;
    public static String randomCNP() {
        // Folosim un contor pentru a genera CNP-uri unice
        // Format: 1 + anul + luna + ziua + cod unic
        int an = 2000 + random.nextInt(26);
        int luna = 1 + random.nextInt(12);
        int ziua = 1 + random.nextInt(28);
        String cnp = String.format("1%02d%02d%02d%05d",
                an % 100,  // ultimele 2 cifre din an
                luna,
                ziua,
                contorCNP);
        contorCNP++;
        if (contorCNP > 99999) {
            contorCNP = 1;
        }

        return cnp;
    }

    public static String randomSex() {
        return random.nextBoolean() ? "Masculin" : "Feminin";
    }
    public static double randomAlela() {
        //generam valori cuprinse intre 8 si 30 cu o zecimala
        return Math.round((8.0 + random.nextDouble() * 22.0) * 10) / 10.0;
    }
    public static Date randomData() {
        //luam data din 2000 pana in prezent adica 2000-2026
        long anul = 2000 + random.nextInt(26);
        long luna = 1 + random.nextInt(12);
        long ziua = 1 + random.nextInt(28);

        Calendar calend = Calendar.getInstance();
        calend.set(Calendar.YEAR, (int) anul);
        calend.set(Calendar.MONTH, (int) luna - 1);
        calend.set(Calendar.DAY_OF_MONTH, (int) ziua);

        return new Date(calend.getTimeInMillis());
    }
    public static String randomSursaADN() {
        return SURSA_ADN[random.nextInt(SURSA_ADN.length)];
    }
    public static String randomTipInfractiune() {
        return TIP_INFRACTIUNE[random.nextInt(TIP_INFRACTIUNE.length)];
    }
    public static String randomGravitate() {
        return GRAVITATE[random.nextInt(GRAVITATE.length)];
    }
    public static String randomStatusCaz() {
        return STATUS_CAZ[random.nextInt(STATUS_CAZ.length)];
    }
    public static String randomTipProba() {
        return TIP_PROBA[random.nextInt(TIP_PROBA.length)];
    }
    public static String randomDescriere() {
        String[] descrieri = {"Proba gasita la locul faptei", "Proba colectata de la suspect", "Amprenta digitala", "Proba ADN", "Arma crimei", "Documente gasite"};
        return descrieri[random.nextInt(descrieri.length)];
    }
    public static String randomMetodaPotrivire() {
        return METODA_POTRIVIRE[random.nextInt(METODA_POTRIVIRE.length)];
    }
    public static String randomStatusCorelare() {
        return STATUS_CORELARE[random.nextInt(STATUS_CORELARE.length)];
    }
    public static String randomTipDeget() {
        return TIP_DEGET[random.nextInt(TIP_DEGET.length)];
    }
    public static String randomHash() {
        StringBuilder hash = new StringBuilder();
        String chars = "0123456789abcdef";
        for(int i = 0; i < 64; i++) {
            hash.append(chars.charAt(random.nextInt(chars.length())));
        }
        return hash.toString();
    }
    public static int randomScorCalitate() {
        return 50 + random.nextInt(50); //scorul sa fie intre 50 si 100
    }
    public static int randomScorPotrivire() {
        return random.nextInt(101); //scor de la 0 la 100
    }
    public static String randomPedeapsa() {
        return PEDEAPSA[random.nextInt(PEDEAPSA.length)];
    }
    public static String randomBun() {
        return BUNURI[random.nextInt(BUNURI.length)];
    }
    public static double randomValoare() {
        return Math.round((100 + random.nextDouble() * 9900) * 100) / 100.0; // 100 - 10000
    }
    public static String randomMetodaIntrare() {
        return METODA_INTRARE[random.nextInt(METODA_INTRARE.length)];
    }
    public static String randomInstrumente() {
        int nrInstrumente = 1 + random.nextInt(7);
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < nrInstrumente; i++) {
            if(i > 0) sb.append(", ");
            sb.append(INSTRUMENTE[random.nextInt(INSTRUMENTE.length)]);
        }
        return sb.toString();
    }
    public static String randomSemnatura() {
        String[] semnaturi = {"Initiala numelui pictata la locul crimei", "Ucidere prin decapitare", "Ucidere plus furtul obiectelor valoroase", "Urme de incaltaminte"};
        return semnaturi[random.nextInt(semnaturi.length)];
    }
    public static String randomRolUtilizator() {
        return ROL_UTILIZATOR[random.nextInt(ROL_UTILIZATOR.length)];
    }
    public static String randomParola() {
        return randomHash().substring(0, 20); //folosim primele 20 de caractere din hash
    }
    public static int randomInt(int min, int max) {
        return min + random.nextInt(max - min + 1);
    }
}