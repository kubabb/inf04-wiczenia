package com.example.a2026styczen;

import java.util.Random;

public class Kosc {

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
    }

    public void losuj() {
        if (czyDostepna) {
            Random random = new Random();
            this.koscNum = random.nextInt(6) + 1;
            this.koscNumPng = this.koscNum;
        }
    }
}