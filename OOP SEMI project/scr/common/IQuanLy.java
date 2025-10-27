package common;

import java.util.Scanner;

public interface IQuanLy<T> {
    void them(Scanner sc);
    void hienThi();
    T tim(String ma);
    void xoa(String ma);
    void sua(Scanner sc);
}