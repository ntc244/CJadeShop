package com.cjade.service.impl;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.cjade.dto.search.SPAndSPCTSearchDto;
import com.cjade.entity.SanPham;
import com.cjade.repository.SanPhamRepository;
import com.cjade.repository.SanPhamSearchRepository;
import com.cjade.service.SanPhamService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class SanPhamServiceImpl implements SanPhamService{
	private final SanPhamRepository sanPhamRepository;
	private final SanPhamSearchRepository sanPhamSearchRepository;
	
	@Override
	public <S extends SanPham> S save(S entity) {
		entity.setDaXoa(false);
		return sanPhamRepository.save(entity);
	}

	@Override
	public Optional<SanPham> findById(Long id) {
		return sanPhamRepository.findById(id);
	}

	@Override
	public Page<SanPham> getSanPhamExist(Pageable pageable) {
		return sanPhamRepository.getSanPhamExist(pageable);
	}
	
	@Override
	public Page<SanPham> searchProductExist(SPAndSPCTSearchDto data, Pageable pageable) {
		return sanPhamSearchRepository.searchProductExist(data, pageable);
	}
	
	@Override
	public void delete(SanPham entity) {
		entity.setDaXoa(true);
		sanPhamRepository.save(entity);
	}
	
	@Override
	public Page<SanPham> showSanPhamExistHomePage(Pageable pageable) {
		return sanPhamRepository.showSanPhamExistHomePage(pageable);
	}
	
	@Override
	public int selectCountSanPhamByLoaiSanPhamId(Long loaiSanPhamId) {
		return sanPhamRepository.selectCountSanPhamByLoaiSanPhamId(loaiSanPhamId);
	}
	
	@Override
	public int selectCountSanPhamByPhongCachId(Long phongCachId) {
		return sanPhamRepository.selectCountSanPhamByPhongCachId(phongCachId);
	}
	
	@Override
	public int selectCountSanPhamByChatLieuId(Long chatLieuId) {
		return sanPhamRepository.selectCountSanPhamByChatLieuId(chatLieuId);
	}	
	
	
}
