package org.example;

import java.util.HashMap;
import java.util.Map;

public class SinhVienService {
    private final Map<String, SinhVien> danhSach = new HashMap<>();

    public void them(SinhVien sv) {
        kiemTra(sv);
        if (danhSach.putIfAbsent(sv.maSV(), sv) != null)
            throw new IllegalArgumentException("Mã sinh viên đã tồn tại");
    }

    public SinhVien tim(String maSV) {
        return danhSach.get(maSV);
    }

    public void sua(SinhVien sv) {
        kiemTra(sv);
        if (danhSach.replace(sv.maSV(), sv) == null)
            throw new IllegalArgumentException("Không tìm thấy sinh viên");
    }

    private void kiemTra(SinhVien sv) {
        if (sv == null) throw new IllegalArgumentException("Thiếu sinh viên");
        if (trong(sv.maSV()) || trong(sv.ten()) || trong(sv.chuyenNganh()))
            throw new IllegalArgumentException("Vui lòng nhập mã, tên và chuyên ngành");
        if (sv.tuoi() <= 0 || sv.kyHoc() <= 0)
            throw new IllegalArgumentException("Tuổi và kỳ học phải lớn hơn 0");
        float diem = sv.diemTrungBinh();
        if (!Float.isFinite(diem) || diem < 0 || diem > 10)
            throw new IllegalArgumentException("Điểm phải từ 0 đến 10");
    }

    private boolean trong(String s) {
        return s == null || s.isBlank();
    }
}
