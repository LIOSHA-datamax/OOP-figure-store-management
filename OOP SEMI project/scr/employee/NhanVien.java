package employee;

import java.util.Scanner;

public class NhanVien {
    private String maNV;
    private String hoTen;
    private int tuoi;
    private String chucVu;
    private double luong;
    private double heSoLuong;

    public NhanVien(String maNV, String hoTen, int tuoi,  String chucVu, double luong, double heSoLuong) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.chucVu = chucVu;
        this.tuoi = tuoi;
        this.luong= luong;
        this.heSoLuong = heSoLuong;
    }

    public String getMaNV() {
        return maNV;
    }
    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }
    public String getHoTen() {
        return hoTen;
    }
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }
    public int getTuoi() {
        return tuoi;
    }
    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }
    public String getChucVu() {
        return chucVu;
    }
    public void setChucVu(String chucVu) {
        this.chucVu = chucVu;
    }
    public double getLuong() {
        return luong;
    }
    public void setLuong(double luong) {
        this.luong = luong;
    }
    public double getHeSoLuong() {
        return heSoLuong;
    }
    public void setHeSoLuong(double heSoLuong) {
        this.heSoLuong = heSoLuong;
    }
    public double tinhLuong() {
        return luong * heSoLuong;
    }
    public void inThongTin() {
        System.out.printf("%-10s %-20s %-5d %-15s %10.2f %10.2f %10.2f%n",
                maNV, hoTen, tuoi, chucVu, luong, heSoLuong, tinhLuong());
    }

    public static NhanVien nhapNhanVien(Scanner sc) {
        System.out.print("Nhập mã nhân viên: ");
        String ma = sc.nextLine();
        System.out.print("Nhập họ tên nhân viên: ");
        String ten = sc.nextLine();
        System.out.print("Nhập tuổi: ");
        int tuoi = Integer.parseInt(sc.nextLine());
        System.out.print("Nhập chức vụ: ");
        String cv = sc.nextLine();
        System.out.print("Nhập lương cơ bản: ");
        double luong = Double.parseDouble(sc.nextLine());
        System.out.print("Nhập hệ số lương: ");
        double heso = Double.parseDouble(sc.nextLine());

        return new NhanVien(ma, ten, tuoi, cv, luong, heso);
    }

    public String toFileString() {
        return String.format("%s,%s,%d,%s,%.0f,%.1f",
                maNV, hoTen, tuoi, chucVu, luong, heSoLuong);
    }
}