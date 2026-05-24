void main() {
    Kosc kosc = new Kosc();
    System.out.println("Liczba instancji: " + kosc.liczbaInstancji);
    System.out.println(kosc.wylosowana());
    System.out.println(kosc.koscTab[kosc.koscNumPng]);






    System.out.println("Podaj liczbe do losowania");
    Scanner sc = new Scanner(System.in);
    int userNum =  sc.nextInt();
    Kosc userKosc = new Kosc(userNum);
    System.out.println("Liczba instancji: " + userKosc.liczbaInstancji);
    System.out.println(userKosc.wylosowana());
    System.out.println(userKosc.koscTab[userKosc.koscNumPng]);


}
