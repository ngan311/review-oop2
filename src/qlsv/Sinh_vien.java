
package qlsv;

import java.time.LocalDate;

public class Sinh_vien {
    private String maSV;
    private String Hoten;
    private LocalDate ngaysinh;
    private String nganh;
    private double dtb;
    private String lopSh;
    
public Sinh_vien(String maSV, String hoTen, LocalDate ngaySinh, String nganh, double diemTB, String lopSH) {
    this.maSV = maSV;
    this.Hoten = hoTen;
    this.ngaysinh = ngaySinh;
    this.nganh = nganh;
    this.dtb = diemTB;
    this.lopSh = lopSH;
}

    public String getMaSV() { return maSV; }
    public String getHoTen() { return Hoten; }
    public LocalDate getNgaySinh() { return ngaysinh; }
    public String getNganh() { return nganh; }
    public double getDiemTB() { return dtb; }
    public String getLopSH() { return lopSh; }

    @Override
    public String toString() {
        return maSV + " - " + Hoten + " - " + ngaysinh + " - " + nganh + " - " + dtb + " - " + lopSh;
    }
}