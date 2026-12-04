package vn.demo.quanlyvanban.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link vn.demo.quanlyvanban.domain.TepDinhKem} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TepDinhKemDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 255)
    private String tenTep;

    @NotNull
    @Size(max = 1000)
    private String duongDan;

    @NotNull
    private VanBanDTO vanBan;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTenTep() {
        return tenTep;
    }

    public void setTenTep(String tenTep) {
        this.tenTep = tenTep;
    }

    public String getDuongDan() {
        return duongDan;
    }

    public void setDuongDan(String duongDan) {
        this.duongDan = duongDan;
    }

    public VanBanDTO getVanBan() {
        return vanBan;
    }

    public void setVanBan(VanBanDTO vanBan) {
        this.vanBan = vanBan;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TepDinhKemDTO)) {
            return false;
        }

        TepDinhKemDTO tepDinhKemDTO = (TepDinhKemDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, tepDinhKemDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TepDinhKemDTO{" +
            "id=" + getId() +
            ", tenTep='" + getTenTep() + "'" +
            ", duongDan='" + getDuongDan() + "'" +
            ", vanBan=" + getVanBan() +
            "}";
    }
}
