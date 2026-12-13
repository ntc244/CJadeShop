package com.cjade.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cjade.entity.LoaiSanPham;

@Repository
public interface LoaiHangRepository extends JpaRepository<LoaiSanPham,Long> {

}
