package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import static org.junit.jupiter.api.Assertions.*;

class SinhVienServiceTest {
    private final SinhVienService service = new SinhVienService();
    private final SinhVien banDau = new SinhVien("SV01", "An", 19, 7, 2, "CNTT");

    @BeforeEach
    void khoiTao() {
        service.them(banDau);
    }

    @ParameterizedTest
    @ValueSource(floats = {0, 0.01f, 5, 9.99f, 10})
    void suaThanhCong(float diem) {
        SinhVien moi = new SinhVien("SV01", "Bình", 20, diem, 3, "Marketing");
        service.sua(moi);
        assertEquals(moi, service.tim("SV01"));
    }

    private void tuChoi(SinhVien sv) {
        assertThrows(IllegalArgumentException.class, () -> service.sua(sv));
        assertEquals(banDau, service.tim("SV01"));
    }

    @ParameterizedTest
    @ValueSource(floats = {-5, -0.01f, 10.01f, 15, Float.NaN, Float.POSITIVE_INFINITY})
    void diemSai(float diem) {
        tuChoi(new SinhVien("SV01", "An", 19, diem, 2, "CNTT"));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void truongTrong(String trong) {
        tuChoi(new SinhVien(trong, "An", 19, 7, 2, "CNTT"));
        tuChoi(new SinhVien("SV01", trong, 19, 7, 2, "CNTT"));
        tuChoi(new SinhVien("SV01", "An", 19, 7, 2, trong));
    }

    @Test
    void thieuDuLieu() {
        tuChoi(null);
        tuChoi(new SinhVien("SV01", "An", 0, 7, 2, "CNTT"));
        tuChoi(new SinhVien("SV01", "An", 19, 7, 0, "CNTT"));
    }

    @Test
    void maKhongTonTai() {
        tuChoi(new SinhVien("SV02", "An", 19, 7, 2, "CNTT"));
        assertNull(service.tim("SV02"));
    }
}
