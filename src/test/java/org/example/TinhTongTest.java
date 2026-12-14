package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

class TinhTongTest {
    @ParameterizedTest
    @CsvSource({"-5,0", "0,0", "1,1", "2,2", "500,500", "999,999", "1000,1000", "1001,0"})
    void kiemTraBien(int so, long tong) {
        assertEquals(tong, TinhTong.tinhTong(new int[]{so}));
    }

    @Test
    void mangHonHopCoSoLap() {
        assertEquals(2006, TinhTong.tinhTong(new int[]{-2, 0, 1, 5, 1000, 1000, 1001}));
    }

    @Test
    void mangRong() {
        assertEquals(0, TinhTong.tinhTong(new int[0]));
    }

    @Test
    void mangNull() {
        assertThrows(IllegalArgumentException.class, () -> TinhTong.tinhTong(null));
    }
}
