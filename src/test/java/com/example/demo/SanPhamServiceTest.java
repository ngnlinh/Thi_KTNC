package com.example.demo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamServiceTest {
    SanPhamService sp;

    @BeforeEach
    public void setUp() {
        sp = new SanPhamService();
    }

    @Test
    public void test_themThanhCong() {
        SanPham sanPham = new SanPham("Sp01","Bim bim",2029,2000f,25,"Do an");
        assertTrue(sp.add(sanPham));
    }

    @Test
    public void test_themSoLuongBienDuoi() {
        SanPham sanPham = new SanPham("Sp02","Bim bim 2",2029,2000f,1,"Do an");
        assertTrue(sp.add(sanPham));
    }

    @Test
    public void test_themSoLuongBienTren() {
        SanPham sanPham = new SanPham("Sp03","Bim bim 3",2029,2000f,100,"Do an");
        assertTrue(sp.add(sanPham));
    }

    @Test
    public void test_themSoLuongAm(){
        assertThrows(IllegalArgumentException.class,() -> {
            sp.add(new SanPham("Sp04","Bim bim 4",2029,2000f,-1,"Do an"));
        });
    }

    @Test
    public void test_themSoLuong0(){
        assertThrows(IllegalArgumentException.class,() -> {
            sp.add(new SanPham("Sp04","Bim bim 4",2029,2000f,0,"Do an"));
        });
    }

}