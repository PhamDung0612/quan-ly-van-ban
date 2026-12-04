package vn.demo.quanlyvanban.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A TepDinhKem.
 */
@Entity
@Table(name = "tep_dinh_kem")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TepDinhKem implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 255)
    @Column(name = "ten_tep", length = 255, nullable = false)
    private String tenTep;

    @NotNull
    @Size(max = 1000)
    @Column(name = "duong_dan", length = 1000, nullable = false)
    private String duongDan;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "nguoiTao", "nguoiPhuTrach", "vanBanDenDuocTraLoi" }, allowSetters = true)
    private VanBan vanBan;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public TepDinhKem id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTenTep() {
        return this.tenTep;
    }

    public TepDinhKem tenTep(String tenTep) {
        this.setTenTep(tenTep);
        return this;
    }

    public void setTenTep(String tenTep) {
        this.tenTep = tenTep;
    }

    public String getDuongDan() {
        return this.duongDan;
    }

    public TepDinhKem duongDan(String duongDan) {
        this.setDuongDan(duongDan);
        return this;
    }

    public void setDuongDan(String duongDan) {
        this.duongDan = duongDan;
    }

    public VanBan getVanBan() {
        return this.vanBan;
    }

    public void setVanBan(VanBan vanBan) {
        this.vanBan = vanBan;
    }

    public TepDinhKem vanBan(VanBan vanBan) {
        this.setVanBan(vanBan);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TepDinhKem)) {
            return false;
        }
        return getId() != null && getId().equals(((TepDinhKem) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TepDinhKem{" +
            "id=" + getId() +
            ", tenTep='" + getTenTep() + "'" +
            ", duongDan='" + getDuongDan() + "'" +
            "}";
    }
}
