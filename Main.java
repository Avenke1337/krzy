import java.util.Random;
import java.util.Scanner;

public class Main {
    static void wypelnijTablice(int[] tablica) {
        Random los = new Random();

        for (int i = 0; i < tablica.length - 1; i++) {
            tablica[i] = los.nextInt(100) + 1;
        }
    }

    static int szukajZWartownikiem(int[] tablica, int szukana) {
        int indeksWartownika = tablica.length - 1;
        tablica[indeksWartownika] = szukana;

        int i = 0;
        while (tablica[i] != szukana) {
            i++;
        }

        if (i == indeksWartownika) {
            return -1;
        }

        return i;
    }

    public static void main(String[] args) {
        int[] tablica = new int[51];
        wypelnijTablice(tablica);

        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj liczbę całkowitą: ");
        int szukana = scanner.nextInt();

        int wynik = szukajZWartownikiem(tablica, szukana);

        System.out.print("Tablica: ");
        for (int i = 0; i < tablica.length - 1; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(tablica[i]);
        }
        System.out.println();

        if (wynik == -1) {
            System.out.println("Nie znaleziono liczby w tablicy.");
        } else {
            System.out.println("Indeks pierwszego wystąpienia: " + wynik);
        }
    }
}
