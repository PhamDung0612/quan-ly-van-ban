package vn.demo.quanlyvanban.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import vn.demo.quanlyvanban.domain.enumeration.LoaiVanBan;
import vn.demo.quanlyvanban.domain.enumeration.TrangThaiVanBan;

/**
 * A VanBan.
 */
@Entity
@Table(name = "van_ban")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class VanBan implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 500)
    @Column(name = "trich_yeu", length = 500, nullable = false)
    private String trichYeu;

    @Size(max = 50)
    @Column(name = "so_ky_hieu", length = 50)
    private String soKyHieu;

    @Min(value = 1)
    @Column(name = "so_vao_so")
    private Integer soVaoSo;

    @Min(value = 1)
    @Column(name = "so_di")
    private Integer soDi;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "loai", nullable = false)
    private LoaiVanBan loai;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "trang_thai", nullable = false)
    private TrangThaiVanBan trangThai;

    @Size(max = 255)
    @Column(name = "co_quan_gui", length = 255)
    private String coQuanGui;

    @Size(max = 500)
    @Column(name = "noi_nhan", length = 500)
    private String noiNhan;

    @Column(name = "ngay_den")
    private LocalDate ngayDen;

    @Column(name = "ngay_phat_hanh")
    private LocalDate ngayPhatHanh;

    @Column(name = "han_xu_ly")
    private LocalDate hanXuLy;

    @NotNull
    @Column(name = "ngay_tao", nullable = false)
    private Instant ngayTao;

    @ManyToOne(optional = false)
    @NotNull
    private User nguoiTao;

    @ManyToOne(fetch = FetchType.LAZY)
    private User nguoiPhuTrach;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "nguoiTao", "nguoiPhuTrach", "vanBanDenDuocTraLoi" }, allowSetters = true)
    private VanBan vanBanDenDuocTraLoi;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public VanBan id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTrichYeu() {
        return this.trichYeu;
    }

    public VanBan trichYeu(String trichYeu) {
        this.setTrichYeu(trichYeu);
        return this;
    }

    public void setTrichYeu(String trichYeu) {
        this.trichYeu = trichYeu;
    }

    public String getSoKyHieu() {
        return this.soKyHieu;
    }

    public VanBan soKyHieu(String soKyHieu) {
        this.setSoKyHieu(soKyHieu);
        return this;
    }

    public void setSoKyHieu(String soKyHieu) {
        this.soKyHieu = soKyHieu;
    }

    public Integer getSoVaoSo() {
        return this.soVaoSo;
    }

    public VanBan soVaoSo(Integer soVaoSo) {
        this.setSoVaoSo(soVaoSo);
        return this;
    }

    public void setSoVaoSo(Integer soVaoSo) {
        this.soVaoSo = soVaoSo;
    }

    public Integer getSoDi() {
        return this.soDi;
    }

    public VanBan soDi(Integer soDi) {
        this.setSoDi(soDi);
        return this;
    }

    public void setSoDi(Integer soDi) {
        this.soDi = soDi;
    }

    public LoaiVanBan getLoai() {
        return this.loai;
    }

    public VanBan loai(LoaiVanBan loai) {
        this.setLoai(loai);
        return this;
    }

    public void setLoai(LoaiVanBan loai) {
        this.loai = loai;
    }

    public TrangThaiVanBan getTrangThai() {
        return this.trangThai;
    }

    public VanBan trangThai(TrangThaiVanBan trangThai) {
        this.setTrangThai(trangThai);
        return this;
    }

    public void setTrangThai(TrangThaiVanBan trangThai) {
        this.trangThai = trangThai;
    }

    public String getCoQuanGui() {
        return this.coQuanGui;
    }

    public VanBan coQuanGui(String coQuanGui) {
        this.setCoQuanGui(coQuanGui);
        return this;
    }

    public void setCoQuanGui(String coQuanGui) {
        this.coQuanGui = coQuanGui;
    }

    public String getNoiNhan() {
        return this.noiNhan;
    }

    public VanBan noiNhan(String noiNhan) {
        this.setNoiNhan(noiNhan);
        return this;
    }

    public void setNoiNhan(String noiNhan) {
        this.noiNhan = noiNhan;
    }

    public LocalDate getNgayDen() {
        return this.ngayDen;
    }

    public VanBan ngayDen(LocalDate ngayDen) {
        this.setNgayDen(ngayDen);
        return this;
    }

    public void setNgayDen(LocalDate ngayDen) {
        this.ngayDen = ngayDen;
    }

    public LocalDate getNgayPhatHanh() {
        return this.ngayPhatHanh;
    }

    public VanBan ngayPhatHanh(LocalDate ngayPhatHanh) {
        this.setNgayPhatHanh(ngayPhatHanh);
        return this;
    }

    public void setNgayPhatHanh(LocalDate ngayPhatHanh) {
        this.ngayPhatHanh = ngayPhatHanh;
    }

    public LocalDate getHanXuLy() {
        return this.hanXuLy;
    }

    public VanBan hanXuLy(LocalDate hanXuLy) {
        this.setHanXuLy(hanXuLy);
        return this;
    }

    public void setHanXuLy(LocalDate hanXuLy) {
        this.hanXuLy = hanXuLy;
    }

    public Instant getNgayTao() {
        return this.ngayTao;
    }

    public VanBan ngayTao(Instant ngayTao) {
        this.setNgayTao(ngayTao);
        return this;
    }

    public void setNgayTao(Instant ngayTao) {
        this.ngayTao = ngayTao;
    }

    public User getNguoiTao() {
        return this.nguoiTao;
    }

    public void setNguoiTao(User user) {
        this.nguoiTao = user;
    }

    public VanBan nguoiTao(User user) {
        this.setNguoiTao(user);
        return this;
    }

    public User getNguoiPhuTrach() {
        return this.nguoiPhuTrach;
    }

    public void setNguoiPhuTrach(User user) {
        this.nguoiPhuTrach = user;
    }

    public VanBan nguoiPhuTrach(User user) {
        this.setNguoiPhuTrach(user);
        return this;
    }

    public VanBan getVanBanDenDuocTraLoi() {
        return this.vanBanDenDuocTraLoi;
    }

    public void setVanBanDenDuocTraLoi(VanBan vanBan) {
        this.vanBanDenDuocTraLoi = vanBan;
    }

    public VanBan vanBanDenDuocTraLoi(VanBan vanBan) {
        this.setVanBanDenDuocTraLoi(vanBan);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof VanBan)) {
            return false;
        }
        return getId() != null && getId().equals(((VanBan) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "VanBan{" +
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
            "}";
    }
}
