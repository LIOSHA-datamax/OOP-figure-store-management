package employee;

import common.IQuanLy;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QuanLyNhanVien implements IQuanLy<NhanVien> {
    private ArrayList<NhanVien> danhSachNV = new ArrayList<>();

    public ArrayList<NhanVien> getDanhSachNV() {
        return danhSachNV;
    }

    public void setDanhSachNV(List<NhanVien> danhSachNV) {
        this.danhSachNV = new ArrayList<>(danhSachNV);
    }

    @Override
    public void them(Scanner sc) {
        try {
            NhanVien nv = NhanVien.nhapNhanVien(sc);
            danhSachNV.add(nv);
            System.out.println("Đã thêm nhân viên");
        } catch (Exception e) {
            System.out.println("Lỗi nhập liệu: " + e.getMessage());
        }
    }

    @Override
    public void hienThi() {
        if (danhSachNV.isEmpty()) {
            System.out.println("Không có tên nhân viên");
            return;
        }

        System.out.printf("%-10s %-20s %-5s %-15s %10s %10s %10s%n",
                "Mã NV", "Họ tên", "Tuổi", "Chức vụ", "Lương ", "Hệ số", "Thực lãnh");
        System.out.println("----------------------------------------------------------------------------------------------");

        for (NhanVien nv : danhSachNV) {
            nv.inThongTin();
        }
    }

    @Override
    public NhanVien tim(String maNV) {
        for (NhanVien nv : danhSachNV) {
            if (nv.getMaNV().equalsIgnoreCase(maNV)) {
                return nv;
            }
        }
        return null;
    }

    @Override
    public void xoa(String maNV) {
        NhanVien nv = tim(maNV);
        if (nv != null) {
            danhSachNV.remove(nv);
            System.out.println(" Đã xóa nhân viên có mã " + maNV);
        } else {
            System.out.println("Không tìm thấy nhân viên có mã " + maNV);
        }
    }

    @Override
    public void sua(Scanner sc) {
        System.out.print("Nhập mã nhân viên cần sửa: ");
        String ma = sc.nextLine();
        NhanVien nv = tim(ma);

        if (nv == null) {
            System.out.println(" Không tìm thấy nhân viên cần sửa.");
            return;
        }

        try {
            System.out.println("--- Sửa thông tin nhân viên (bỏ trống để giữ cũ) ---");
            System.out.print("Nhập họ tên mới: ");
            String ten = sc.nextLine();
            if (!ten.isEmpty()) nv.setHoTen(ten);

            System.out.print("Nhập tuổi mới: ");
            String tuoiStr = sc.nextLine();
            if (!tuoiStr.isEmpty()) nv.setTuoi(Integer.parseInt(tuoiStr));

            System.out.print("Nhập chức vụ mới: ");
            String cv = sc.nextLine();
            if (!cv.isEmpty()) nv.setChucVu(cv);

            System.out.print("Nhập lương cần đổi: ");
            String luongStr = sc.nextLine();
            if (!luongStr.isEmpty()) nv.setLuong(Double.parseDouble(luongStr));

            System.out.print("Nhập hệ số lương mới: ");
            String hesoStr = sc.nextLine();
            if (!hesoStr.isEmpty()) nv.setHeSoLuong(Double.parseDouble(hesoStr));

            System.out.println(" Đã cập nhật thông tin ");
        } catch (Exception e) {
            System.out.println("Lỗi cập nhật: " + e.getMessage());
        }
    }
}