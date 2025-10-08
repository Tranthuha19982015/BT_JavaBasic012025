package com.hatester.BT_JavaBasic_3;

public class OnTapToanTuVaIfElse {
    static int a = 10;
    static int b = 7;
    static int c = 5;
    int number = 100;

    public void soSanh(int n) {
        if (n == number) {
            System.out.println("n == number");
        } else if (n < number) {
            System.out.println("n < number");
        } else {
            System.out.println("n > number");
        }
    }

    public static void main(String[] args) {
        OnTapToanTuVaIfElse ot1 = new OnTapToanTuVaIfElse();
        ot1.soSanh(50);
        OnTapToanTuVaIfElse ot2 = new OnTapToanTuVaIfElse();
        ot2.soSanh(200);
        OnTapToanTuVaIfElse ot3 = new OnTapToanTuVaIfElse();
        ot3.soSanh(100);

        boolean d = (a > b) && (b > c);
        System.out.println(d);

        boolean e = (a == b) || (b < c);
        System.out.println(e);
    }
}
