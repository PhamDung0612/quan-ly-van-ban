package vn.demo.quanlyvanban.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import vn.demo.quanlyvanban.domain.enumeration.HanhDongXuLy;
import vn.demo.quanlyvanban.domain.enumeration.TrangThaiVanBan;
import vn.demo.quanlyvanban.domain.enumeration.TrangThaiVanBan;

/**
 * A DTO for the {@link vn.demo.quanlyvanban.domain.LichSuXuLy} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class LichSuXuLyDTO implements Serializable {

    private Long id;

    @NotNull
    private HanhDongXuLy hanhDong;

    private TrangThaiVanBan trangThaiTruoc;

    @NotNull
    private TrangThaiVanBan trangThaiSau;

    @Size(max = 1000)
    private String ghiChu;

    @NotNull
    private Instant thoiDiem;

    @NotNull
    private VanBanDTO vanBan;

    @NotNull
    private UserDTO nguoiThucHien;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public HanhDongXuLy getHanhDong() {
        return hanhDong;
    }

    public void setHanhDong(HanhDongXuLy hanhDong) {
        this.hanhDong = hanhDong;
    }

    public TrangThaiVanBan getTrangThaiTruoc() {
        return trangThaiTruoc;
    }

    public void setTrangThaiTruoc(TrangThaiVanBan trangThaiTruoc) {
        this.trangThaiTruoc = trangThaiTruoc;
    }

    public TrangThaiVanBan getTrangThaiSau() {
        return trangThaiSau;
    }

    public void setTrangThaiSau(TrangThaiVanBan trangThaiSau) {
        this.trangThaiSau = trangThaiSau;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

    public Instant getThoiDiem() {
        return thoiDiem;
    }

    public void setThoiDiem(Instant thoiDiem) {
        this.thoiDiem = thoiDiem;
    }

    public VanBanDTO getVanBan() {
        return vanBan;
    }

    public void setVanBan(VanBanDTO vanBan) {
        this.vanBan = vanBan;
    }

    public UserDTO getNguoiThucHien() {
        return nguoiThucHien;
    }

    public void setNguoiThucHien(UserDTO nguoiThucHien) {
        this.nguoiThucHien = nguoiThucHien;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LichSuXuLyDTO)) {
            return false;
        }

        LichSuXuLyDTO lichSuXuLyDTO = (LichSuXuLyDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, lichSuXuLyDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "LichSuXuLyDTO{" +
            "id=" + getId() +
            ", hanhDong='" + getHanhDong() + "'" +
            ", trangThaiTruoc='" + getTrangThaiTruoc() + "'" +
            ", trangThaiSau='" + getTrangThaiSau() + "'" +
            ", ghiChu='" + getGhiChu() + "'" +
            ", thoiDiem='" + getThoiDiem() + "'" +
            ", vanBan=" + getVanBan() +
            ", nguoiThucHien=" + getNguoiThucHien() +
            "}";
    }
}
