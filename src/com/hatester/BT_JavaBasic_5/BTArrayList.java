package com.hatester.BT_JavaBasic_5;

import java.util.ArrayList;
import java.util.List;

public class BTArrayList {
    public void thongTinNhanVien(String ten, String diaChi, String phongBan) {
        List<String> listThongTin = new ArrayList<>();
        listThongTin.add(ten);
        listThongTin.add(diaChi);
        listThongTin.add(phongBan);

        System.out.println("\nThông tin nhân viên: ");

        for (int i = 0; i < listThongTin.size(); i++) {
            System.out.println(listThongTin.get(i));
        }
    }

    public void soChan() {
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
    }

    public static void main(String[] args) {
        BTArrayList arrayList = new BTArrayList();

        arrayList.soChan();
        System.out.println("\n==========================================");
        arrayList.thongTinNhanVien("Trần Thị Thu Hà", "Hà Nội", "Test");

    }
}
