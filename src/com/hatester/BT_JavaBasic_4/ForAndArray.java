package com.hatester.BT_JavaBasic_4;

public class ForAndArray {
    public static void main(String[] args) {
        int a[] = new int[(50 / 2) + 1];
        int j = 0;
        System.out.print("Các số chẵn từ 0-50 là: ");
        for (int i = 0; i <= 50; i++) {
            if (i % 2 == 0) {
                System.out.print(i + ", ");
                a[j] = i;
                j++;
            }
        }

        System.out.print("\nCác giá trị trong mảng là: ");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + ", ");
        }

    }
}
