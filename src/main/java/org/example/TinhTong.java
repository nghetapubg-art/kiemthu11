package org.example;

public class TinhTong {
    public static long tinhTong(int[] mang) {
        if (mang == null) throw new IllegalArgumentException("Mảng không được null");
        long tong = 0;
        for (int so : mang) {
            if (so >= 1 && so <= 1000) tong += so;
        }
        return tong;
    }
}
