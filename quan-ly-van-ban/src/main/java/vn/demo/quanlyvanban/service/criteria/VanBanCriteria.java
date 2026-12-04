package vn.demo.quanlyvanban.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;
import vn.demo.quanlyvanban.domain.enumeration.LoaiVanBan;
import vn.demo.quanlyvanban.domain.enumeration.TrangThaiVanBan;

/**
 * Criteria class for the {@link vn.demo.quanlyvanban.domain.VanBan} entity. This class is used
 * in {@link vn.demo.quanlyvanban.web.rest.VanBanResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /van-bans?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class VanBanCriteria implements Serializable, Criteria {

    /**
     * Class for filtering LoaiVanBan
     */
    public static class LoaiVanBanFilter extends Filter<LoaiVanBan> {

        public LoaiVanBanFilter() {}

        public LoaiVanBanFilter(LoaiVanBanFilter filter) {
            super(filter);
        }

        @Override
        public LoaiVanBanFilter copy() {
            return new LoaiVanBanFilter(this);
        }
    }

    /**
     * Class for filtering TrangThaiVanBan
     */
    public static class TrangThaiVanBanFilter extends Filter<TrangThaiVanBan> {

        public TrangThaiVanBanFilter() {}

        public TrangThaiVanBanFilter(TrangThaiVanBanFilter filter) {
            super(filter);
        }

        @Override
        public TrangThaiVanBanFilter copy() {
            return new TrangThaiVanBanFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter keyword;

    private StringFilter trichYeu;

    private StringFilter soKyHieu;

    private IntegerFilter soVaoSo;

    private IntegerFilter soDi;

    private LoaiVanBanFilter loai;

    private TrangThaiVanBanFilter trangThai;

    private StringFilter coQuanGui;

    private StringFilter noiNhan;

    private LocalDateFilter ngayDen;

    private LocalDateFilter ngayPhatHanh;

    private LocalDateFilter hanXuLy;

    private InstantFilter ngayTao;

    private LongFilter nguoiTaoId;

    private LongFilter nguoiPhuTrachId;

    private LongFilter vanBanDenDuocTraLoiId;

    private Boolean distinct;

    public VanBanCriteria() {}

    public VanBanCriteria(VanBanCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.keyword = other.keyword == null ? null : other.keyword.copy();
        this.trichYeu = other.optionalTrichYeu().map(StringFilter::copy).orElse(null);
        this.soKyHieu = other.optionalSoKyHieu().map(StringFilter::copy).orElse(null);
        this.soVaoSo = other.optionalSoVaoSo().map(IntegerFilter::copy).orElse(null);
        this.soDi = other.optionalSoDi().map(IntegerFilter::copy).orElse(null);
        this.loai = other.optionalLoai().map(LoaiVanBanFilter::copy).orElse(null);
        this.trangThai = other.optionalTrangThai().map(TrangThaiVanBanFilter::copy).orElse(null);
        this.coQuanGui = other.optionalCoQuanGui().map(StringFilter::copy).orElse(null);
        this.noiNhan = other.optionalNoiNhan().map(StringFilter::copy).orElse(null);
        this.ngayDen = other.optionalNgayDen().map(LocalDateFilter::copy).orElse(null);
        this.ngayPhatHanh = other.optionalNgayPhatHanh().map(LocalDateFilter::copy).orElse(null);
        this.hanXuLy = other.optionalHanXuLy().map(LocalDateFilter::copy).orElse(null);
        this.ngayTao = other.optionalNgayTao().map(InstantFilter::copy).orElse(null);
        this.nguoiTaoId = other.optionalNguoiTaoId().map(LongFilter::copy).orElse(null);
        this.nguoiPhuTrachId = other.optionalNguoiPhuTrachId().map(LongFilter::copy).orElse(null);
        this.vanBanDenDuocTraLoiId = other.optionalVanBanDenDuocTraLoiId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public VanBanCriteria copy() {
        return new VanBanCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getTrichYeu() {
        return trichYeu;
    }

    public Optional<StringFilter> optionalTrichYeu() {
        return Optional.ofNullable(trichYeu);
    }

    public StringFilter trichYeu() {
        if (trichYeu == null) {
            setTrichYeu(new StringFilter());
        }
        return trichYeu;
    }

    public void setTrichYeu(StringFilter trichYeu) {
        this.trichYeu = trichYeu;
    }

    public StringFilter getSoKyHieu() {
        return soKyHieu;
    }

    public Optional<StringFilter> optionalSoKyHieu() {
        return Optional.ofNullable(soKyHieu);
    }

    public StringFilter soKyHieu() {
        if (soKyHieu == null) {
            setSoKyHieu(new StringFilter());
        }
        return soKyHieu;
    }

    public void setSoKyHieu(StringFilter soKyHieu) {
        this.soKyHieu = soKyHieu;
    }

    public IntegerFilter getSoVaoSo() {
        return soVaoSo;
    }

    public Optional<IntegerFilter> optionalSoVaoSo() {
        return Optional.ofNullable(soVaoSo);
    }

    public IntegerFilter soVaoSo() {
        if (soVaoSo == null) {
            setSoVaoSo(new IntegerFilter());
        }
        return soVaoSo;
    }

    public void setSoVaoSo(IntegerFilter soVaoSo) {
        this.soVaoSo = soVaoSo;
    }

    public IntegerFilter getSoDi() {
        return soDi;
    }

    public Optional<IntegerFilter> optionalSoDi() {
        return Optional.ofNullable(soDi);
    }

    public IntegerFilter soDi() {
        if (soDi == null) {
            setSoDi(new IntegerFilter());
        }
        return soDi;
    }

    public void setSoDi(IntegerFilter soDi) {
        this.soDi = soDi;
    }

    public LoaiVanBanFilter getLoai() {
        return loai;
    }

    public Optional<LoaiVanBanFilter> optionalLoai() {
        return Optional.ofNullable(loai);
    }

    public LoaiVanBanFilter loai() {
        if (loai == null) {
            setLoai(new LoaiVanBanFilter());
        }
        return loai;
    }

    public void setLoai(LoaiVanBanFilter loai) {
        this.loai = loai;
    }

    public TrangThaiVanBanFilter getTrangThai() {
        return trangThai;
    }

    public Optional<TrangThaiVanBanFilter> optionalTrangThai() {
        return Optional.ofNullable(trangThai);
    }

    public TrangThaiVanBanFilter trangThai() {
        if (trangThai == null) {
            setTrangThai(new TrangThaiVanBanFilter());
        }
        return trangThai;
    }

    public void setTrangThai(TrangThaiVanBanFilter trangThai) {
        this.trangThai = trangThai;
    }

    public StringFilter getCoQuanGui() {
        return coQuanGui;
    }

    public Optional<StringFilter> optionalCoQuanGui() {
        return Optional.ofNullable(coQuanGui);
    }

    public StringFilter coQuanGui() {
        if (coQuanGui == null) {
            setCoQuanGui(new StringFilter());
        }
        return coQuanGui;
    }

    public void setCoQuanGui(StringFilter coQuanGui) {
        this.coQuanGui = coQuanGui;
    }

    public StringFilter getNoiNhan() {
        return noiNhan;
    }

    public Optional<StringFilter> optionalNoiNhan() {
        return Optional.ofNullable(noiNhan);
    }

    public StringFilter noiNhan() {
        if (noiNhan == null) {
            setNoiNhan(new StringFilter());
        }
        return noiNhan;
    }

    public void setNoiNhan(StringFilter noiNhan) {
        this.noiNhan = noiNhan;
    }

    public LocalDateFilter getNgayDen() {
        return ngayDen;
    }

    public Optional<LocalDateFilter> optionalNgayDen() {
        return Optional.ofNullable(ngayDen);
    }

    public LocalDateFilter ngayDen() {
        if (ngayDen == null) {
            setNgayDen(new LocalDateFilter());
        }
        return ngayDen;
    }

    public void setNgayDen(LocalDateFilter ngayDen) {
        this.ngayDen = ngayDen;
    }

    public LocalDateFilter getNgayPhatHanh() {
        return ngayPhatHanh;
    }

    public Optional<LocalDateFilter> optionalNgayPhatHanh() {
        return Optional.ofNullable(ngayPhatHanh);
    }

    public LocalDateFilter ngayPhatHanh() {
        if (ngayPhatHanh == null) {
            setNgayPhatHanh(new LocalDateFilter());
        }
        return ngayPhatHanh;
    }

    public void setNgayPhatHanh(LocalDateFilter ngayPhatHanh) {
        this.ngayPhatHanh = ngayPhatHanh;
    }

    public LocalDateFilter getHanXuLy() {
        return hanXuLy;
    }

    public Optional<LocalDateFilter> optionalHanXuLy() {
        return Optional.ofNullable(hanXuLy);
    }

    public LocalDateFilter hanXuLy() {
        if (hanXuLy == null) {
            setHanXuLy(new LocalDateFilter());
        }
        return hanXuLy;
    }

    public void setHanXuLy(LocalDateFilter hanXuLy) {
        this.hanXuLy = hanXuLy;
    }

    public InstantFilter getNgayTao() {
        return ngayTao;
    }

    public Optional<InstantFilter> optionalNgayTao() {
        return Optional.ofNullable(ngayTao);
    }

    public InstantFilter ngayTao() {
        if (ngayTao == null) {
            setNgayTao(new InstantFilter());
        }
        return ngayTao;
    }

    public void setNgayTao(InstantFilter ngayTao) {
        this.ngayTao = ngayTao;
    }

    public LongFilter getNguoiTaoId() {
        return nguoiTaoId;
    }

    public Optional<LongFilter> optionalNguoiTaoId() {
        return Optional.ofNullable(nguoiTaoId);
    }

    public LongFilter nguoiTaoId() {
        if (nguoiTaoId == null) {
            setNguoiTaoId(new LongFilter());
        }
        return nguoiTaoId;
    }

    public void setNguoiTaoId(LongFilter nguoiTaoId) {
        this.nguoiTaoId = nguoiTaoId;
    }

    public LongFilter getNguoiPhuTrachId() {
        return nguoiPhuTrachId;
    }

    public Optional<LongFilter> optionalNguoiPhuTrachId() {
        return Optional.ofNullable(nguoiPhuTrachId);
    }

    public LongFilter nguoiPhuTrachId() {
        if (nguoiPhuTrachId == null) {
            setNguoiPhuTrachId(new LongFilter());
        }
        return nguoiPhuTrachId;
    }

    public void setNguoiPhuTrachId(LongFilter nguoiPhuTrachId) {
        this.nguoiPhuTrachId = nguoiPhuTrachId;
    }

    public LongFilter getVanBanDenDuocTraLoiId() {
        return vanBanDenDuocTraLoiId;
    }

    public Optional<LongFilter> optionalVanBanDenDuocTraLoiId() {
        return Optional.ofNullable(vanBanDenDuocTraLoiId);
    }

    public LongFilter vanBanDenDuocTraLoiId() {
        if (vanBanDenDuocTraLoiId == null) {
            setVanBanDenDuocTraLoiId(new LongFilter());
        }
        return vanBanDenDuocTraLoiId;
    }

    public void setVanBanDenDuocTraLoiId(LongFilter vanBanDenDuocTraLoiId) {
        this.vanBanDenDuocTraLoiId = vanBanDenDuocTraLoiId;
    }

    public StringFilter getKeyword() {
        return keyword;
    }

    public StringFilter keyword() {
        if (keyword == null) keyword = new StringFilter();
        return keyword;
    }

    public void setKeyword(StringFilter keyword) {
        this.keyword = keyword;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final VanBanCriteria that = (VanBanCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(keyword, that.keyword) &&
            Objects.equals(trichYeu, that.trichYeu) &&
            Objects.equals(soKyHieu, that.soKyHieu) &&
            Objects.equals(soVaoSo, that.soVaoSo) &&
            Objects.equals(soDi, that.soDi) &&
            Objects.equals(loai, that.loai) &&
            Objects.equals(trangThai, that.trangThai) &&
            Objects.equals(coQuanGui, that.coQuanGui) &&
            Objects.equals(noiNhan, that.noiNhan) &&
            Objects.equals(ngayDen, that.ngayDen) &&
            Objects.equals(ngayPhatHanh, that.ngayPhatHanh) &&
            Objects.equals(hanXuLy, that.hanXuLy) &&
            Objects.equals(ngayTao, that.ngayTao) &&
            Objects.equals(nguoiTaoId, that.nguoiTaoId) &&
            Objects.equals(nguoiPhuTrachId, that.nguoiPhuTrachId) &&
            Objects.equals(vanBanDenDuocTraLoiId, that.vanBanDenDuocTraLoiId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            keyword,
            trichYeu,
            soKyHieu,
            soVaoSo,
            soDi,
            loai,
            trangThai,
            coQuanGui,
            noiNhan,
            ngayDen,
            ngayPhatHanh,
            hanXuLy,
            ngayTao,
            nguoiTaoId,
            nguoiPhuTrachId,
            vanBanDenDuocTraLoiId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "VanBanCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalTrichYeu().map(f -> "trichYeu=" + f + ", ").orElse("") +
            optionalSoKyHieu().map(f -> "soKyHieu=" + f + ", ").orElse("") +
            optionalSoVaoSo().map(f -> "soVaoSo=" + f + ", ").orElse("") +
            optionalSoDi().map(f -> "soDi=" + f + ", ").orElse("") +
            optionalLoai().map(f -> "loai=" + f + ", ").orElse("") +
            optionalTrangThai().map(f -> "trangThai=" + f + ", ").orElse("") +
            optionalCoQuanGui().map(f -> "coQuanGui=" + f + ", ").orElse("") +
            optionalNoiNhan().map(f -> "noiNhan=" + f + ", ").orElse("") +
            optionalNgayDen().map(f -> "ngayDen=" + f + ", ").orElse("") +
            optionalNgayPhatHanh().map(f -> "ngayPhatHanh=" + f + ", ").orElse("") +
            optionalHanXuLy().map(f -> "hanXuLy=" + f + ", ").orElse("") +
            optionalNgayTao().map(f -> "ngayTao=" + f + ", ").orElse("") +
            optionalNguoiTaoId().map(f -> "nguoiTaoId=" + f + ", ").orElse("") +
            optionalNguoiPhuTrachId().map(f -> "nguoiPhuTrachId=" + f + ", ").orElse("") +
            optionalVanBanDenDuocTraLoiId().map(f -> "vanBanDenDuocTraLoiId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
