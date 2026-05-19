import java.util.Random;

public class egz {
    private int elems;
    private int[] tab;

    public egz(int elems) {
        this.elems = elems;
        this.tab = new int[elems];

        Random rand = new Random();
        for (int i = 0; i < elems; i++) {
            tab[i] = rand.nextInt(1000) + 1;  // 1–1000
        }
    }


    public void printAll() {
        for (int i = 0; i < elems; i++) {
            System.out.println(i + ": " + tab[i]);
        }
    }


    public int findFirst(int value) {
        for (int i = 0; i < elems; i++) {
            if (tab[i] == value) {
                return i;
            }
        }
        return -1;
    }


    public int printOddAndCount() {
        int count = 0;
        for (int i = 0; i < elems; i++) {
            if (tab[i] % 2 != 0) {
                System.out.println(tab[i]);
                count++;
            }
        }
        return count;
    }


    public double calculateAverage() {
        int sum = 0;
        for (int i = 0; i < elems; i++) {
            sum += tab[i];
        }
        return (double) sum / elems;
    }
}