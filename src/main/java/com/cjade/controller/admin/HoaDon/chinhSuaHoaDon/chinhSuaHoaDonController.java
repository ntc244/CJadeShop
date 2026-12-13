package com.cjade.controller.admin.HoaDon.chinhSuaHoaDon;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.cjade.repository.*;
import com.cjade.service.*;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.cjade.dto.ChatLieuDTO;
import com.cjade.dto.KichCoDTO;
import com.cjade.dto.KieuDangDTO;
import com.cjade.dto.LoaiSanPhamDTO;
import com.cjade.dto.MauSacDTO;
import com.cjade.dto.PhongCachDTO;
import com.cjade.dto.search.SPAndSPCTSearchDto;

@Controller
@RequestMapping("/admin")
public class chinhSuaHoaDonController {
    @Autowired
    private SanPhamChiTietService sanPhamChiTietService;

    @Autowired
    private SanPhamService sanPhamService;

    @Autowired
    private MauSacService mauSacService;

    @Autowired
    private ChatLieuService chatLieuService;

    @Autowired
    private KichCoService kichCoService;

    @Autowired
    private LoaiSanPhamService loaiSanPhamService;

    @Autowired
    private PhongCachService phongCachService;

    @Autowired
    private KieuDangService kieuDangService;

    @Autowired
    private StorageService storageService;

    @Autowired
    private HinhAnhService hinhAnhService;

    @Autowired
    HoaDonRepository hoaDonRepository;

    @Autowired
    SanPhamChiTietRepository sanPhamChiTietRepository;

    @Autowired
    HoaDonChiTietRepository hoaDonChiTietRepository;

    @Autowired
    LichSuHoaDonRepository lichSuHoaDonRepository;

    @Autowired
    NguoiDungRepository nguoiDungRepository;

    @Autowired
    HoaDonService hoaDonService;


    @GetMapping("chinhSuaHoaDon/images/{filename:.+}")
    @ResponseBody
    public ResponseEntity<Resource> serveFile(@PathVariable String filename) {
        Resource file = storageService.loadAsResource(filename);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + file.getFilename() + "\"")
                .body(file);
    }

    @ModelAttribute("lstMauSac")
    public List<MauSacDTO> getLstMauSac() {
        return mauSacService.selectAllMauSacExist().stream().map(item -> {
            MauSacDTO dto = new MauSacDTO();
            BeanUtils.copyProperties(item, dto);
            return dto;
        }).collect(Collectors.toList());
    }

    @ModelAttribute("lstKieuDang")
    public List<KieuDangDTO> getLstKieuDang() {
        return kieuDangService.selectAllKieuDangExist().stream().map(item -> {
            KieuDangDTO dto = new KieuDangDTO();
            BeanUtils.copyProperties(item, dto);
            return dto;
        }).collect(Collectors.toList());
    }

    @ModelAttribute("lstChatLieu")
    public List<ChatLieuDTO> getLstChatLieu() {
        return chatLieuService.selectAllChatLieuExist().stream().map(item -> {
            ChatLieuDTO dto = new ChatLieuDTO();
            BeanUtils.copyProperties(item, dto);
            return dto;
        }).collect(Collectors.toList());
    }

    @ModelAttribute("lstKichCo")
    public List<KichCoDTO> getLstKichCo() {
        return kichCoService.selectAllKichCoExist().stream().map(item -> {
            KichCoDTO dto = new KichCoDTO();
            BeanUtils.copyProperties(item, dto);
            return dto;
        }).collect(Collectors.toList());
    }

    @ModelAttribute("lstLoaiSanPham")
    public List<LoaiSanPhamDTO> getLstLoaiHang() {
        return loaiSanPhamService.selectAllLoaiHangExist().stream().map(item -> {
            LoaiSanPhamDTO dto = new LoaiSanPhamDTO();
            BeanUtils.copyProperties(item, dto);
            return dto;
        }).collect(Collectors.toList());
    }

    @ModelAttribute("lstPhongCach")
    public List<PhongCachDTO> getLstPhongCach() {
        return phongCachService.selectAllPhongCachExist().stream().map(item -> {
            PhongCachDTO dto = new PhongCachDTO();
            BeanUtils.copyProperties(item, dto);
            return dto;
        }).collect(Collectors.toList());
    }

    @GetMapping("hoaDon/chinhSuaHoaDon/{id}")
    public String ChinhSuaHoaDon(@PathVariable("id") Long hoaDonId,
                                 @ModelAttribute(name = "dataSearch") SPAndSPCTSearchDto dataSearch,
                                 @RequestParam("page") Optional<Integer> page,
                                 @RequestParam("size") Optional<Integer> size,
                                 Model model,
                                 @RequestParam("messageSuccess") Optional<String> messageSuccess,
                                 @RequestParam("messageDanger") Optional<String> messageDanger) {

        hoaDonService.ChinhSuaHoaDonView(hoaDonId, dataSearch, page, size, model, messageSuccess, messageDanger);
        return "admin/hoadon/ChinhSuaHoaDon/danhSachSanPham";
    }
}
