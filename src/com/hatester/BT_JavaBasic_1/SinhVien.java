package com.hatester.BT_JavaBasic_1;

public class SinhVien {
    static String lop = "Kỹ thuật phần mềm";
    String monHoc = "Java";

    public void thongTin() {
        String ten = "Trần Thị Thu Hà";
        int tuoi = 26;
        String diaChi = "Hà Nội";
        System.out.println("Họ tên: " + ten);
        System.out.println("Tuổi: " + tuoi);
        System.out.println("Địa chỉ: " + diaChi);
    }

    public static void main(String[] args) {
        SinhVien sv = new SinhVien();
        sv.thongTin();
        System.out.println("Môn học: " + sv.monHoc);
        System.out.println("Lớp: " + lop);
        System.out.println("Trường: " + ThongTin.truong);
    }
}
