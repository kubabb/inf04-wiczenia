import java.util.Random;

public class Kosc {
    public static int liczbaInstancji;
    String[] koscTab = {"kosc0.png", "kosc1.png","kosc2.png", "kosc3.png",
    "kosc4.png", "kosc5.png", "kosc6.png"};
    public int koscNum;
    public int koscNumPng;
    public boolean czyDostepna;

    public Kosc(int koscNum) {

        if (koscNum < 1 || koscNum > 6) {
            koscNum = 0;
        }

        this.koscNum = koscNum;
        this.koscNumPng = koscNum;
        this.czyDostepna = true;
        Kosc.liczbaInstancji++;
//        koscTab[koscNumPng]
    }

    public Kosc(){
        Random random = new Random();
        koscNum = random.nextInt(1, 7);
        czyDostepna = true;
        koscNumPng = koscNum;
        liczbaInstancji++;
    }

    public void losuj(){
        if (czyDostepna){
            Random random = new Random();
            koscNum = random.nextInt(1, 7);
            koscNumPng = koscNum;
        }
    }

    public void niedostepna(){
        System.out.println("Blokuje kosc");
        czyDostepna = false;
    }

    public String wylosowana(){
        String info = "Twoja wylosowana liczba to " + koscNum;
        return info;
    }




}
