package com.hatester.BT_JavaBasic_2;

public class Caculator {
    public int tongHaiSoNguyen(int a, int b) {
        return a + b;
    }

    public float tichHaiSoThuc(float a, float b) {
        return a * b;
    }

    public static void main(String[] args) {
        Caculator caculator = new Caculator();
        System.out.println("Tổng 2 số nguyên a và b là: " + caculator.tongHaiSoNguyen(5, 6));
        System.out.println("Tích 2 số thực a và b là: " + caculator.tichHaiSoThuc(5.5f, 7.5f));
    }
}
