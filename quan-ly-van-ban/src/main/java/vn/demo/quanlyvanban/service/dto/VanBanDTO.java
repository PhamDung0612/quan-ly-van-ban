package vn.demo.quanlyvanban.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;
import vn.demo.quanlyvanban.domain.enumeration.LoaiVanBan;
import vn.demo.quanlyvanban.domain.enumeration.TrangThaiVanBan;

/**
 * A DTO for the {@link vn.demo.quanlyvanban.domain.VanBan} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class VanBanDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 500)
    private String trichYeu;

    @Size(max = 50)
    private String soKyHieu;

    @Min(value = 1)
    private Integer soVaoSo;

    @Min(value = 1)
    private Integer soDi;

    @NotNull
    private LoaiVanBan loai;

    @NotNull
    private TrangThaiVanBan trangThai;

    @Size(max = 255)
    private String coQuanGui;

    @Size(max = 500)
    private String noiNhan;

    private LocalDate ngayDen;

    private LocalDate ngayPhatHanh;

    private LocalDate hanXuLy;

    @NotNull
    private Instant ngayTao;

    @NotNull
    private UserDTO nguoiTao;

    private UserDTO nguoiPhuTrach;

    private VanBanDTO vanBanDenDuocTraLoi;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTrichYeu() {
        return trichYeu;
    }

    public void setTrichYeu(String trichYeu) {
        this.trichYeu = trichYeu;
    }

    public String getSoKyHieu() {
        return soKyHieu;
    }

    public void setSoKyHieu(String soKyHieu) {
        this.soKyHieu = soKyHieu;
    }

    public Integer getSoVaoSo() {
        return soVaoSo;
    }

    public void setSoVaoSo(Integer soVaoSo) {
        this.soVaoSo = soVaoSo;
    }

    public Integer getSoDi() {
        return soDi;
    }

    public void setSoDi(Integer soDi) {
        this.soDi = soDi;
    }

    public LoaiVanBan getLoai() {
        return loai;
    }

    public void setLoai(LoaiVanBan loai) {
        this.loai = loai;
    }

    public TrangThaiVanBan getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(TrangThaiVanBan trangThai) {
        this.trangThai = trangThai;
    }

    public String getCoQuanGui() {
        return coQuanGui;
    }

    public void setCoQuanGui(String coQuanGui) {
        this.coQuanGui = coQuanGui;
    }

    public String getNoiNhan() {
        return noiNhan;
    }

    public void setNoiNhan(String noiNhan) {
        this.noiNhan = noiNhan;
    }

    public LocalDate getNgayDen() {
        return ngayDen;
    }

    public void setNgayDen(LocalDate ngayDen) {
        this.ngayDen = ngayDen;
    }

    public LocalDate getNgayPhatHanh() {
        return ngayPhatHanh;
    }

    public void setNgayPhatHanh(LocalDate ngayPhatHanh) {
        this.ngayPhatHanh = ngayPhatHanh;
    }

    public LocalDate getHanXuLy() {
        return hanXuLy;
    }

    public void setHanXuLy(LocalDate hanXuLy) {
        this.hanXuLy = hanXuLy;
    }

    public Instant getNgayTao() {
        return ngayTao;
    }

    public void setNgayTao(Instant ngayTao) {
        this.ngayTao = ngayTao;
    }

    public UserDTO getNguoiTao() {
        return nguoiTao;
    }

    public void setNguoiTao(UserDTO nguoiTao) {
        this.nguoiTao = nguoiTao;
    }

    public UserDTO getNguoiPhuTrach() {
        return nguoiPhuTrach;
    }

    public void setNguoiPhuTrach(UserDTO nguoiPhuTrach) {
        this.nguoiPhuTrach = nguoiPhuTrach;
    }

    public VanBanDTO getVanBanDenDuocTraLoi() {
        return vanBanDenDuocTraLoi;
    }

    public void setVanBanDenDuocTraLoi(VanBanDTO vanBanDenDuocTraLoi) {
        this.vanBanDenDuocTraLoi = vanBanDenDuocTraLoi;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof VanBanDTO)) {
            return false;
        }

        VanBanDTO vanBanDTO = (VanBanDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, vanBanDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "VanBanDTO{" +
            "id=" + getId() +
            ", trichYeu='" + getTrichYeu() + "'" +
            ", soKyHieu='" + getSoKyHieu() + "'" +
            ", soVaoSo=" + getSoVaoSo() +
            ", soDi=" + getSoDi() +
            ", loai='" + getLoai() + "'" +
            ", trangThai='" + getTrangThai() + "'" +
            ", coQuanGui='" + getCoQuanGui() + "'" +
            ", noiNhan='" + getNoiNhan() + "'" +
            ", ngayDen='" + getNgayDen() + "'" +
            ", ngayPhatHanh='" + getNgayPhatHanh() + "'" +
            ", hanXuLy='" + getHanXuLy() + "'" +
            ", ngayTao='" + getNgayTao() + "'" +
            ", nguoiTao=" + getNguoiTao() +
            ", nguoiPhuTrach=" + getNguoiPhuTrach() +
            ", vanBanDenDuocTraLoi=" + getVanBanDenDuocTraLoi() +
            "}";
    }
}
