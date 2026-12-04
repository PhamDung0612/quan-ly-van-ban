package vn.demo.quanlyvanban.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.demo.quanlyvanban.domain.VanBan;

/**
 * Spring Data JPA repository for the VanBan entity.
 */
@Repository
public interface VanBanRepository extends JpaRepository<VanBan, Long>, JpaSpecificationExecutor<VanBan> {
    @Query("select vanBan from VanBan vanBan where vanBan.nguoiTao.login = ?#{authentication.name}")
    List<VanBan> findByNguoiTaoIsCurrentUser();

    @Query("select vanBan from VanBan vanBan where vanBan.nguoiPhuTrach.login = ?#{authentication.name}")
    List<VanBan> findByNguoiPhuTrachIsCurrentUser();

    default Optional<VanBan> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<VanBan> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<VanBan> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select vanBan from VanBan vanBan left join fetch vanBan.nguoiTao left join fetch vanBan.nguoiPhuTrach left join fetch vanBan.vanBanDenDuocTraLoi",
        countQuery = "select count(vanBan) from VanBan vanBan"
    )
    Page<VanBan> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select vanBan from VanBan vanBan left join fetch vanBan.nguoiTao left join fetch vanBan.nguoiPhuTrach left join fetch vanBan.vanBanDenDuocTraLoi"
    )
    List<VanBan> findAllWithToOneRelationships();

    @Query(
        "select vanBan from VanBan vanBan left join fetch vanBan.nguoiTao left join fetch vanBan.nguoiPhuTrach left join fetch vanBan.vanBanDenDuocTraLoi where vanBan.id =:id"
    )
    Optional<VanBan> findOneWithToOneRelationships(@Param("id") Long id);
}
