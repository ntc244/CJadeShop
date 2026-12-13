package com.cjade.controller.admin.NhanVien;

import com.cjade.entity.NguoiDung;
import com.cjade.entity.NguoiDungVaiTro;
import com.cjade.repository.NguoiDungRepository;
import com.cjade.repository.NguoiDungVaiTroRepository;
import com.cjade.security.NguoiDungDetails;
import com.cjade.util.SecurityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ThongTinNhanVienController {
    @Autowired
    NguoiDungRepository nguoiDungRepository;

    @Autowired
    NguoiDungVaiTroRepository nguoiDungVaiTroRepository;

    @RequestMapping("admin/thongTinNhanVienDangDangNhap")
    public String thongTinNhanVienDangDangNhap(Model model) {
        NguoiDungDetails nd = SecurityUtil.getPrincipal();
        String maNguoiDung = nd.getMaNguoiDung();
        NguoiDung nguoiDung = nguoiDungRepository.findNguoiDungByMaNguoiDung(maNguoiDung);
        NguoiDungVaiTro phanQuyen = nguoiDungVaiTroRepository.findByNguoiDungId(nguoiDung.getId());
        model.addAttribute("nguoiDung", nguoiDung);
        model.addAttribute("phanQuyen", phanQuyen);
        return "admin/NhanVien/ThongTinNhanVien/thongTinNhanVien";
    }

    @RequestMapping("admin/thongTinNhanVien/MaNhanVien={maNhanVien}")
    public String thongTinNhanVien(@PathVariable("maNhanVien") String maNhanVien, Model model) {
        NguoiDung nguoiDung = nguoiDungRepository.findNguoiDungByMaNguoiDung(maNhanVien);
        NguoiDungVaiTro phanQuyen = nguoiDungVaiTroRepository.findByNguoiDungId(nguoiDung.getId());
        model.addAttribute("nguoiDung", nguoiDung);
        model.addAttribute("phanQuyen", phanQuyen);
        return "admin/NhanVien/ThongTinNhanVien/thongTinNhanVien";
    }
}
