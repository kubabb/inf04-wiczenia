import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        egz array = new egz(25);


        System.out.println("Elementy tablicy:");
        array.printAll();

        System.out.print("Podaj wartość do wyszukania: ");
        int value = scanner.nextInt();

        int index = array.findFirst(value);

        if (index != -1) {
            System.out.println("Wartość " + value + " znajduje się na indeksie: " + index);
        }


        System.out.println("Nieparzyste wartości w tablicy:");
        int oddCount = array.printOddAndCount();
        System.out.println("Liczba nieparzystych wartości: " + oddCount);

        double avg = array.calculateAverage();
        System.out.println("Średnia arytmetyczna wartości w tablicy: " + avg);

        scanner.close();
    }
}