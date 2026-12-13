package com.cjade.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NguoiDungVaiTroDTO {
	private Long id;
	
	private NguoiDungDTO nguoiDungDTO ;
	
	private VaiTroDTO vaiTroDTO ;
	
}
