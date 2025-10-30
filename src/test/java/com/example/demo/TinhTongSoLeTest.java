package com.example.demo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TinhTongSoLeTest {
    public TinhTongSoLe tt;

    @BeforeEach
    public void setUp()  {
        tt = new TinhTongSoLe();
    }

    @Test
    void testTongHopLe_1_1000() {
        int result = tt.tinhTongSoLe(1, 1000);
        assertEquals(250000, result);
    }

    @Test
    void testBienDuoi_1_1() {
        int result = tt.tinhTongSoLe(1, 1);
        assertEquals(1, result);
    }

    @Test
    void testBienTren_999_1000() {
        int result = tt.tinhTongSoLe(999, 1000);
        assertEquals(999, result);
    }

    @Test
    void testStartLonHonEnd() {
        assertThrows(IllegalArgumentException.class, () -> {
            tt.tinhTongSoLe(100, 1);
        });
    }

    @Test
    void testStartAm() {
        assertThrows(IllegalArgumentException.class, () -> {
            tt.tinhTongSoLe(-5, 10);
        });
    }
}