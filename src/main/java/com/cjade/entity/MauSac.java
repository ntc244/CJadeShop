package com.cjade.entity;

import java.io.Serializable;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.FetchType;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "mau_sac")
@EntityListeners(AuditingEntityListener.class)
public class MauSac extends BaseEntity implements Serializable{
	
	@OneToMany(mappedBy = "mauSac", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<SanPhamChiTiet> sanPhamChiTiets;
	
	@OneToMany(mappedBy = "mauSac", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<HinhAnh> hinhAnhs;
	
	@Column(columnDefinition = "nvarchar(50) not null")
	private String tenMauSac;
	
	@Column(columnDefinition = "nvarchar(30) not null")
	private String maMauSac;
	
	@Column
	private Boolean daXoa;
}
