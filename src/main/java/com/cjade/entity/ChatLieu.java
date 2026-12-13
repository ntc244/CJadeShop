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

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "chat_lieu")
@EntityListeners(AuditingEntityListener.class)
public class ChatLieu extends BaseEntity implements Serializable {
	
	
	@Column(name = "ten_chat_lieu",columnDefinition = "nvarchar(30) not null")
	private String tenChatLieu;
	
	@Column(name = "da_xoa")
	private Boolean daXoa;
	
	@OneToMany(mappedBy = "chatLieu", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<SanPham> sanPhams;	
}
