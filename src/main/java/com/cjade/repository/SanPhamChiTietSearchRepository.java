package com.cjade.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.cjade.dto.search.SPAndSPCTSearchDto;
import com.cjade.entity.SanPhamChiTiet;

public interface SanPhamChiTietSearchRepository {

	Page<SanPhamChiTiet> searchProductDetailExist(SPAndSPCTSearchDto data, Pageable pageable);

}
