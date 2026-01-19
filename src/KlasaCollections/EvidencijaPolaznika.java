package KlasaCollections;

import InterfaceMap.Polaznik;

import java.util.*;

public class EvidencijaPolaznika {
    private static Scanner sc = new Scanner(System.in);
    private static HashMap<String, Polaznik> polaznici = new HashMap<>();
//    private static TreeMap<String, Polaznik> polaznici = new TreeMap<>();

    public static void main(String[] args) {
        int odabir;

        do {
            System.out.println("Odaberi 1 za unos polaznika, 2 za ispis svih polaznika ili 3 za prekid upita.");
            odabir = Integer.parseInt(sc.nextLine());

            switch (odabir) {
                case 1:
                    dodajPolaznike();
                    break;
                case 2:
                    ispisiPolaznike();
                    break;
                case 3:
                    System.out.println("Prekid upita");
                    break;
                default:
                    System.out.println("Krivi odabir.");
                    break;
            }
        } while (odabir != 3);
    }

    public static void dodajPolaznike() {
        String ime, prezime, email;
        System.out.println("Unesite ime polaznika:");
        ime = sc.nextLine();
        System.out.println("Unesite prezime polaznika:");
        prezime = sc.nextLine();
        System.out.println("Unesite email polaznika:");
        email = sc.nextLine();
        if (!polaznici.containsKey(email)) {
            polaznici.put(email, new Polaznik(ime, prezime, email));
            System.out.println("Polaznik uspjesno upisan.");
        } else {
            System.out.println("Vec postoji polaznik s tom email adresom!");
        }
    }

    public static void ispisiPolaznike() {
        ArrayList<Polaznik> kolekcija = new ArrayList<>(polaznici.values());
        Collections.shuffle(kolekcija);
        for (Polaznik polaznik : kolekcija) {
            polaznik.printPolaznik();
        }
    }
}
