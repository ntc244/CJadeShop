package com.cjade.entity;

import lombok.*;

import javax.persistence.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "giao_dich")
public class GiaoDich extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "nguoi_dung_id")
    private NguoiDung nguoiDung;

    @ManyToOne
    @JoinColumn(name = "hoa_don_id")
    private HoaDon hoaDon;

    @OneToOne
    @JoinColumn(name = "trang_thai_id")
    private TrangThai trangThai;
}
