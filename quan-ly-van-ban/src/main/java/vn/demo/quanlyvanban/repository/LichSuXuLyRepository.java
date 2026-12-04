package vn.demo.quanlyvanban.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.demo.quanlyvanban.domain.LichSuXuLy;

/**
 * Spring Data JPA repository for the LichSuXuLy entity.
 */
@Repository
public interface LichSuXuLyRepository extends JpaRepository<LichSuXuLy, Long> {
    @Query("select lichSuXuLy from LichSuXuLy lichSuXuLy where lichSuXuLy.nguoiThucHien.login = ?#{authentication.name}")
    List<LichSuXuLy> findByNguoiThucHienIsCurrentUser();

    default Optional<LichSuXuLy> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<LichSuXuLy> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<LichSuXuLy> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select lichSuXuLy from LichSuXuLy lichSuXuLy left join fetch lichSuXuLy.vanBan left join fetch lichSuXuLy.nguoiThucHien",
        countQuery = "select count(lichSuXuLy) from LichSuXuLy lichSuXuLy"
    )
    Page<LichSuXuLy> findAllWithToOneRelationships(Pageable pageable);

    @Query("select lichSuXuLy from LichSuXuLy lichSuXuLy left join fetch lichSuXuLy.vanBan left join fetch lichSuXuLy.nguoiThucHien")
    List<LichSuXuLy> findAllWithToOneRelationships();

    @Query(
        "select lichSuXuLy from LichSuXuLy lichSuXuLy left join fetch lichSuXuLy.vanBan left join fetch lichSuXuLy.nguoiThucHien where lichSuXuLy.id =:id"
    )
    Optional<LichSuXuLy> findOneWithToOneRelationships(@Param("id") Long id);
}
