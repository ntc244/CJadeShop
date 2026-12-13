package com.cjade.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.cjade.dto.search.SPAndSPCTSearchDto;
import com.cjade.entity.SanPham;

public interface SanPhamSearchRepository {

	Page<SanPham> searchProductExist(SPAndSPCTSearchDto data, Pageable pageable);
	
}
