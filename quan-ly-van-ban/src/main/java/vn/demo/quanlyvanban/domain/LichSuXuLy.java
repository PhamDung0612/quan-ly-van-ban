package vn.demo.quanlyvanban.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import vn.demo.quanlyvanban.domain.enumeration.HanhDongXuLy;
import vn.demo.quanlyvanban.domain.enumeration.TrangThaiVanBan;
import vn.demo.quanlyvanban.domain.enumeration.TrangThaiVanBan;

/**
 * A LichSuXuLy.
 */
@Entity
@Table(name = "lich_su_xu_ly")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class LichSuXuLy implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "hanh_dong", nullable = false)
    private HanhDongXuLy hanhDong;

    @Enumerated(EnumType.STRING)
    @Column(name = "trang_thai_truoc")
    private TrangThaiVanBan trangThaiTruoc;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "trang_thai_sau", nullable = false)
    private TrangThaiVanBan trangThaiSau;

    @Size(max = 1000)
    @Column(name = "ghi_chu", length = 1000)
    private String ghiChu;

    @NotNull
    @Column(name = "thoi_diem", nullable = false)
    private Instant thoiDiem;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "nguoiTao", "nguoiPhuTrach", "vanBanDenDuocTraLoi" }, allowSetters = true)
    private VanBan vanBan;

    @ManyToOne(optional = false)
    @NotNull
    private User nguoiThucHien;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public LichSuXuLy id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public HanhDongXuLy getHanhDong() {
        return this.hanhDong;
    }

    public LichSuXuLy hanhDong(HanhDongXuLy hanhDong) {
        this.setHanhDong(hanhDong);
        return this;
    }

    public void setHanhDong(HanhDongXuLy hanhDong) {
        this.hanhDong = hanhDong;
    }

    public TrangThaiVanBan getTrangThaiTruoc() {
        return this.trangThaiTruoc;
    }

    public LichSuXuLy trangThaiTruoc(TrangThaiVanBan trangThaiTruoc) {
        this.setTrangThaiTruoc(trangThaiTruoc);
        return this;
    }

    public void setTrangThaiTruoc(TrangThaiVanBan trangThaiTruoc) {
        this.trangThaiTruoc = trangThaiTruoc;
    }

    public TrangThaiVanBan getTrangThaiSau() {
        return this.trangThaiSau;
    }

    public LichSuXuLy trangThaiSau(TrangThaiVanBan trangThaiSau) {
        this.setTrangThaiSau(trangThaiSau);
        return this;
    }

    public void setTrangThaiSau(TrangThaiVanBan trangThaiSau) {
        this.trangThaiSau = trangThaiSau;
    }

    public String getGhiChu() {
        return this.ghiChu;
    }

    public LichSuXuLy ghiChu(String ghiChu) {
        this.setGhiChu(ghiChu);
        return this;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

    public Instant getThoiDiem() {
        return this.thoiDiem;
    }

    public LichSuXuLy thoiDiem(Instant thoiDiem) {
        this.setThoiDiem(thoiDiem);
        return this;
    }

    public void setThoiDiem(Instant thoiDiem) {
        this.thoiDiem = thoiDiem;
    }

    public VanBan getVanBan() {
        return this.vanBan;
    }

    public void setVanBan(VanBan vanBan) {
        this.vanBan = vanBan;
    }

    public LichSuXuLy vanBan(VanBan vanBan) {
        this.setVanBan(vanBan);
        return this;
    }

    public User getNguoiThucHien() {
        return this.nguoiThucHien;
    }

    public void setNguoiThucHien(User user) {
        this.nguoiThucHien = user;
    }

    public LichSuXuLy nguoiThucHien(User user) {
        this.setNguoiThucHien(user);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LichSuXuLy)) {
            return false;
        }
        return getId() != null && getId().equals(((LichSuXuLy) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "LichSuXuLy{" +
            "id=" + getId() +
            ", hanhDong='" + getHanhDong() + "'" +
            ", trangThaiTruoc='" + getTrangThaiTruoc() + "'" +
            ", trangThaiSau='" + getTrangThaiSau() + "'" +
            ", ghiChu='" + getGhiChu() + "'" +
            ", thoiDiem='" + getThoiDiem() + "'" +
            "}";
    }
}
