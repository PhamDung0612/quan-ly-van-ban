package vn.demo.quanlyvanban.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.demo.quanlyvanban.domain.TepDinhKem;

/**
 * Spring Data JPA repository for the TepDinhKem entity.
 */
@Repository
public interface TepDinhKemRepository extends JpaRepository<TepDinhKem, Long> {
    @EntityGraph(attributePaths = "vanBan")
    Page<TepDinhKem> findByVanBanId(Long vanBanId, Pageable pageable);

    default Optional<TepDinhKem> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<TepDinhKem> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<TepDinhKem> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select tepDinhKem from TepDinhKem tepDinhKem left join fetch tepDinhKem.vanBan",
        countQuery = "select count(tepDinhKem) from TepDinhKem tepDinhKem"
    )
    Page<TepDinhKem> findAllWithToOneRelationships(Pageable pageable);

    @Query("select tepDinhKem from TepDinhKem tepDinhKem left join fetch tepDinhKem.vanBan")
    List<TepDinhKem> findAllWithToOneRelationships();

    @Query("select tepDinhKem from TepDinhKem tepDinhKem left join fetch tepDinhKem.vanBan where tepDinhKem.id =:id")
    Optional<TepDinhKem> findOneWithToOneRelationships(@Param("id") Long id);
}
