package com.cjade.config;

import java.util.ArrayList;
import java.util.List;

import com.cjade.entity.*;
import com.cjade.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.context.annotation.Bean;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;


@Component
public class DataSeeder implements ApplicationListener<ContextRefreshedEvent> {

    @Autowired
    private NguoiDungRepository nguoiDungRepository;

    @Autowired
    private VaiTroRepository vaiTroRepository;

    @Autowired
    private NguoiDungVaiTroRepository nguoiDungVaiTroRepository;

    @Autowired
    private KhachHangRepository khachHangRepository;

    @Autowired
    private GioHangRepository gioHangRepository;

    @Autowired
    TrangThaiRepository trangThaiRepository;

    @Bean
    public PasswordEncoder passwordEncorder() {
        return new BCryptPasswordEncoder();
    }

    @Override
    public void onApplicationEvent(ContextRefreshedEvent arg0) {
        // vai trò
        if (vaiTroRepository.findByTenVaiTro("ADMIN") == null) {
            VaiTro vaiTro = new VaiTro();
            vaiTro.setName("Quản trị viên");
            vaiTro.setCode("ADMIN");
            vaiTroRepository.save(vaiTro);
        }

        if (vaiTroRepository.findByTenVaiTro("STAFF") == null) {
            VaiTro vaiTro = new VaiTro();
            vaiTro.setName("Nhân viên");
            vaiTro.setCode("STAFF");
            vaiTroRepository.save(vaiTro);
        }

        if (vaiTroRepository.findByTenVaiTro("CUSTOMER") == null) {
            VaiTro vaiTro = new VaiTro();
            vaiTro.setName("Khách hàng");
            vaiTro.setCode("CUSTOMER");
            vaiTroRepository.save(vaiTro);
        }

        //Trạng thái hóa đơn
        if (trangThaiRepository.findByTenTrangThai("Chờ xác nhận") == null) {
            TrangThai trangThai = new TrangThai();
            trangThai.setName("Chờ xác nhận");
            trangThaiRepository.save(trangThai);
        }

        if (trangThaiRepository.findByTenTrangThai("Chờ giao hàng") == null) {
            TrangThai trangThai = new TrangThai();
            trangThai.setName("Chờ giao hàng");
            trangThaiRepository.save(trangThai);
        }

        if (trangThaiRepository.findByTenTrangThai("Đang giao hàng") == null) {
            TrangThai trangThai = new TrangThai();
            trangThai.setName("Đang giao hàng");
            trangThaiRepository.save(trangThai);
        }

        if (trangThaiRepository.findByTenTrangThai("Đã giao hàng") == null) {
            TrangThai trangThai = new TrangThai();
            trangThai.setName("Đã giao hàng");
            trangThaiRepository.save(trangThai);
        }

        if (trangThaiRepository.findByTenTrangThai("Đã hủy") == null) {
            TrangThai trangThai = new TrangThai();
            trangThai.setName("Đã hủy");
            trangThaiRepository.save(trangThai);
        }

        if (trangThaiRepository.findByTenTrangThai("Đang bán") == null) {
            TrangThai trangThai = new TrangThai();
            trangThai.setName("Đang bán");
            trangThaiRepository.save(trangThai);
        }

        if (trangThaiRepository.findByTenTrangThai("Đã thanh toán") == null) {
            TrangThai trangThai = new TrangThai();
            trangThai.setName("Đã thanh toán");
            trangThaiRepository.save(trangThai);
        }

        if (trangThaiRepository.findByTenTrangThai("Hủy đơn") == null) {
            TrangThai trangThai = new TrangThai();
            trangThai.setName("Hủy đơn");
            trangThaiRepository.save(trangThai);
        }

        String demoAdminPassword = System.getenv("CJADE_DEMO_ADMIN_PASSWORD");
        String demoStaffPassword = System.getenv("CJADE_DEMO_STAFF_PASSWORD");
        String demoCustomerPassword = System.getenv("CJADE_DEMO_CUSTOMER_PASSWORD");

        // Seed demo accounts only when explicitly configured.
        if (demoAdminPassword == null || demoAdminPassword.length() < 12 ||
            demoStaffPassword == null || demoStaffPassword.length() < 12 ||
            demoCustomerPassword == null || demoCustomerPassword.length() < 12) {
            return;
        }

        // Admin account
        if (nguoiDungRepository.findByEmail("admin@example.invalid") == null) {
            NguoiDung admin = new NguoiDung();
            admin.setEmail("admin@example.invalid");
            admin.setMatKhau(passwordEncorder().encode(demoAdminPassword));
            admin.setTenNguoiDung("Demo Customer");
            admin.setSoDienThoai(null);
            admin.setTrangThai(0);
            admin.setDaXoa(false);
            admin.setMaNguoiDung("NV01");
            admin.setAuthProvider(AuthenticationProvider.LOCAL);
            nguoiDungRepository.save(admin);
            List<NguoiDungVaiTro> listNguoiDungVaiTro = new ArrayList<>();
            NguoiDungVaiTro nguoiDungVaiTroAdmin = new NguoiDungVaiTro();
            nguoiDungVaiTroAdmin.setNguoiDung(nguoiDungRepository.findByEmail("admin@example.invalid"));
            nguoiDungVaiTroAdmin.setVaiTro(vaiTroRepository.findByTenVaiTro("ADMIN"));
            listNguoiDungVaiTro.add(nguoiDungVaiTroAdmin);
            for (NguoiDungVaiTro nguoiDungVaiTro : listNguoiDungVaiTro) {
                nguoiDungVaiTroRepository.save(nguoiDungVaiTro);
            }
        }
        if (khachHangRepository.findByEmail("admin@example.invalid") == null) {
            KhachHang admin = new KhachHang();
            admin.setEmail("admin@example.invalid");
            admin.setMatKhau(passwordEncorder().encode(demoAdminPassword));
            admin.setHoTen("Đỗ Hồng Dương");
            admin.setSoDienThoai(null);
            admin.setTrangThai(1);
            admin.setSoLanMua(0);
            admin.setAuthProvider(AuthenticationProvider.LOCAL);
            admin = khachHangRepository.save(admin);
            GioHang gioHang = new GioHang(null, null, admin, 1, 0, null);
            gioHangRepository.save(gioHang);
        }

        // Member account
        if (nguoiDungRepository.findByEmail("staff@example.invalid") == null) {
            NguoiDung staff = new NguoiDung();
            staff.setEmail("staff@example.invalid");
            staff.setMatKhau(passwordEncorder().encode(demoStaffPassword));
            staff.setTenNguoiDung("Staff");
            staff.setSoDienThoai(null);
            staff.setTrangThai(0);
            staff.setDaXoa(false);
            staff.setMaNguoiDung("NV02");
            staff.setAuthProvider(AuthenticationProvider.LOCAL);
            nguoiDungRepository.save(staff);
            List<NguoiDungVaiTro> listNguoiDungVaiTro = new ArrayList<>();
            NguoiDungVaiTro nguoiDungVaiTroSTAFF = new NguoiDungVaiTro();
            nguoiDungVaiTroSTAFF.setNguoiDung(nguoiDungRepository.findByEmail("staff@example.invalid"));
            nguoiDungVaiTroSTAFF.setVaiTro(vaiTroRepository.findByTenVaiTro("STAFF"));
            listNguoiDungVaiTro.add(nguoiDungVaiTroSTAFF);
            for (NguoiDungVaiTro nguoiDungVaiTro : listNguoiDungVaiTro) {
                nguoiDungVaiTroRepository.save(nguoiDungVaiTro);
            }
        }
        if (khachHangRepository.findByEmail("staff@example.invalid") == null) {
            KhachHang staff = new KhachHang();
            staff.setEmail("staff@example.invalid");
            staff.setMatKhau(passwordEncorder().encode(demoStaffPassword));
            staff.setHoTen("Staff");
            staff.setSoDienThoai(null);
            staff.setTrangThai(1);
            staff.setSoLanMua(0);
            staff.setAuthProvider(AuthenticationProvider.LOCAL);
            staff = khachHangRepository.save(staff);
            GioHang gioHang = new GioHang(null, null, staff, 1, 0, null);
            gioHangRepository.save(gioHang);
        }
        if (nguoiDungRepository.findByEmail("customer@example.invalid") == null) {
            NguoiDung member = new NguoiDung();
            member.setEmail("customer@example.invalid");
            member.setMatKhau(passwordEncorder().encode(demoCustomerPassword));
            member.setTenNguoiDung("Customer");
            member.setSoDienThoai(null);
            member.setTrangThai(0);
            member.setDaXoa(false);
            member.setMaNguoiDung("NV03");
            member.setAuthProvider(AuthenticationProvider.LOCAL);
            nguoiDungRepository.save(member);
            List<NguoiDungVaiTro> listNguoiDungVaiTro = new ArrayList<>();
            NguoiDungVaiTro nguoiDungVaiTroCUSTOMER = new NguoiDungVaiTro();
            nguoiDungVaiTroCUSTOMER.setNguoiDung(nguoiDungRepository.findByEmail("customer@example.invalid"));
            nguoiDungVaiTroCUSTOMER.setVaiTro(vaiTroRepository.findByTenVaiTro("CUSTOMER"));
            listNguoiDungVaiTro.add(nguoiDungVaiTroCUSTOMER);
            for (NguoiDungVaiTro nguoiDungVaiTro : listNguoiDungVaiTro) {
                nguoiDungVaiTroRepository.save(nguoiDungVaiTro);
            }
        }
        if (khachHangRepository.findByEmail("customer@example.invalid") == null) {
            KhachHang customer = new KhachHang();
            customer.setEmail("customer@example.invalid");
            customer.setMatKhau(passwordEncorder().encode(demoCustomerPassword));
            customer.setHoTen("Customer");
            customer.setSoDienThoai(null);
            customer.setTrangThai(1);
            customer.setSoLanMua(0);
            customer.setAuthProvider(AuthenticationProvider.LOCAL);
            customer = khachHangRepository.save(customer);
            GioHang gioHang = new GioHang(null, null, customer, 1, 0, null);
            gioHangRepository.save(gioHang);
        }
    }
}