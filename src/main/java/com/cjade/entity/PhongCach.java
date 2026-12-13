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
@Table(name = "phong_cach")
@EntityListeners(AuditingEntityListener.class)
public class PhongCach extends BaseEntity implements Serializable{
	@Column(name = "ten_phong_cach",columnDefinition = "nvarchar(50) not null")
	private String tenPhongCach;
		
	@OneToMany(mappedBy = "phongCach", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<SanPham> sanPhams;
	
	@Column
	private Boolean daXoa;
}
