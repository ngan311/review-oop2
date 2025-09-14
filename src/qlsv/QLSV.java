
package qlsv;

import java.util.*;
import java.time.*;

public class QLSV {

    public static void main(String[] args) {
        ArrayList<Sinh_vien> ds = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int chon;
        
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Them sinh vien");
            System.out.println("2. In tat ca");
            System.out.println("3. In theo lop");
            System.out.println("4. In theo nganh");
            System.out.println("5. Sap xep theo diem");
            System.out.println("6. Tim theo thang sinh");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            chon = Integer.parseInt(sc.nextLine());
        
        switch(chon) {
            case 1:
                System.out.print("Ma SV: "); String ma = sc.nextLine();
                System.out.print("Ho ten: "); String ten = sc.nextLine();
                System.out.print("Ngay sinh (yyyy-mm-dd): "); LocalDate ns = LocalDate.parse(sc.nextLine());
                System.out.print("Nganh (CNTT/KTPM): "); String nganh = sc.nextLine();
                System.out.print("Diem TB: "); double diem = Double.parseDouble(sc.nextLine());
                System.out.print("Lop SH: "); String lop = sc.nextLine();
                ds.add(new Sinh_vien(ma, ten, ns, nganh, diem, lop));
                break;
            case 2:
                ds.forEach(System.out::println);
                break;
            case 3:
                System.out.print("Nhap lop: ");
                String lopCanTim = sc.nextLine();
                ds.stream().filter(s -> s.getLopSH().equalsIgnoreCase(lopCanTim)).forEach(System.out::println);
                break;
            case 4:
                System.out.print("Nhap nganh: ");
                String nganhCanTim = sc.nextLine();
                ds.stream().filter(s -> s.getNganh().equalsIgnoreCase(nganhCanTim)).forEach(System.out::println);
                break;
            case 5:
                ds.stream().sorted(Comparator.comparingDouble(Sinh_vien::getDiemTB).reversed())
                  .forEach(System.out::println);
                break;
            case 6:
                System.out.print("Nhap thang: ");
                int thang = Integer.parseInt(sc.nextLine());
                ds.stream().filter(s -> s.getNgaySinh().getMonthValue() == thang).forEach(System.out::println);
                break;
            }
        }while(chon != 0);
    }
}
