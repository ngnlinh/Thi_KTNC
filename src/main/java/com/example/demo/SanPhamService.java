package com.example.demo;

import java.util.ArrayList;
import java.util.List;

public class SanPhamService {
    private List<SanPham> ds = new ArrayList<>();
        public Boolean add(SanPham sanPham) {

            if(sanPham.getSoLuong()<1||sanPham.getSoLuong()>100){
                throw new IllegalArgumentException("So luong phai nam trong khoang tu 1-100");
            }

            for (SanPham sp : ds) {
                if (sp.getMa().equalsIgnoreCase(sanPham.getMa())) {
                    throw new IllegalArgumentException("Ma đã tồn tại trong danh sách");
                }
            }
            return ds.add(sanPham);
        }


}
