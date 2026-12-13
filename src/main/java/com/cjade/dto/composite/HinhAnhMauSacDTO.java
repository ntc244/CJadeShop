package com.cjade.dto.composite;

import java.util.List;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import com.cjade.dto.HinhAnhDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HinhAnhMauSacDTO {
	//mau sac id
	private Long mauSacAddImagesId;
	
	private List<MultipartFile> imgFiles;
	
	private List<HinhAnhDTO> hinhAnhDTOs;
	
	private List<String> imgLaAnhChinh;
	
	private List<String> imgCoHienThi;
	
	private List<Resource> imgFilesResource;
	
	private Integer laAnhChinh;
	
	private String tenMauSacAddImg;

	private Integer coHienThiHinhAnh;
}
