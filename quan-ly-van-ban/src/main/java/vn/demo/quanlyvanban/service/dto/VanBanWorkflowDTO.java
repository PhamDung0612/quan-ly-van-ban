package vn.demo.quanlyvanban.service.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import vn.demo.quanlyvanban.domain.enumeration.HanhDongXuLy;

/** Request for a role-checked document workflow action. */
public class VanBanWorkflowDTO {

    @NotNull
    private HanhDongXuLy hanhDong;

    private Long nguoiPhuTrachId;

    @Size(max = 1000)
    private String ghiChu;

    public HanhDongXuLy getHanhDong() {
        return hanhDong;
    }

    public void setHanhDong(HanhDongXuLy hanhDong) {
        this.hanhDong = hanhDong;
    }

    public Long getNguoiPhuTrachId() {
        return nguoiPhuTrachId;
    }

    public void setNguoiPhuTrachId(Long nguoiPhuTrachId) {
        this.nguoiPhuTrachId = nguoiPhuTrachId;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }
}
