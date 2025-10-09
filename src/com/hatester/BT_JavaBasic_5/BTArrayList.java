package com.hatester.BT_JavaBasic_5;

import java.util.ArrayList;
import java.util.List;

public class BTArrayList {
    public static List<String> thongTinNhanVien(String ten, String diaChi, String phongBan) {
        List<String> listThongTin = new ArrayList<>();
        listThongTin.add(ten);
        listThongTin.add(diaChi);
        listThongTin.add(phongBan);
        return listThongTin;
    }

    public static void main(String[] args) {
        List<Integer> dsSoChan = new ArrayList<>();

        System.out.println("Các số chẵn từ 0-50 là: ");
        for (int i = 0; i <= 50; i++) {
            if (i % 2 == 0) {
                System.out.print(i + ", ");
                dsSoChan.add(i);
            }
        }

        System.out.println("\nCác giá trị trong ds mảng là: ");
        for (int i : dsSoChan) {
            System.out.print(i + ", ");
        }

        System.out.println("\nThông tin nhân viên: ");
        for (String tt : thongTinNhanVien("Hà", "Hà Nội", "Test")) {
            System.out.print(tt + ", ");
        }

    }
}
