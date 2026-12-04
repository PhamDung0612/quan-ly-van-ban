package vn.demo.quanlyvanban.service;

import jakarta.persistence.criteria.JoinType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;
import vn.demo.quanlyvanban.domain.*; // for static metamodels
import vn.demo.quanlyvanban.domain.VanBan;
import vn.demo.quanlyvanban.repository.VanBanRepository;
import vn.demo.quanlyvanban.service.criteria.VanBanCriteria;
import vn.demo.quanlyvanban.service.dto.VanBanDTO;
import vn.demo.quanlyvanban.service.mapper.VanBanMapper;

/**
 * Service for executing complex queries for {@link VanBan} entities in the database.
 * The main input is a {@link VanBanCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link VanBanDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class VanBanQueryService extends QueryService<VanBan> {

    private static final Logger LOG = LoggerFactory.getLogger(VanBanQueryService.class);

    private final VanBanRepository vanBanRepository;

    private final VanBanMapper vanBanMapper;

    public VanBanQueryService(VanBanRepository vanBanRepository, VanBanMapper vanBanMapper) {
        this.vanBanRepository = vanBanRepository;
        this.vanBanMapper = vanBanMapper;
    }

    /**
     * Return a {@link Page} of {@link VanBanDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<VanBanDTO> findByCriteria(VanBanCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<VanBan> specification = createSpecification(criteria);
        return vanBanRepository.findAll(specification, page).map(vanBanMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(VanBanCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<VanBan> specification = createSpecification(criteria);
        return vanBanRepository.count(specification);
    }

    /**
     * Function to convert {@link VanBanCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<VanBan> createSpecification(VanBanCriteria criteria) {
        Specification<VanBan> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(VanBan_.nguoiTao, JoinType.LEFT);
                root.fetch(VanBan_.nguoiPhuTrach, JoinType.LEFT);
                root.fetch(VanBan_.vanBanDenDuocTraLoi, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            if (criteria.getKeyword() != null) {
                specification = specification.and(Specification.anyOf(
                    buildStringSpecification(criteria.getKeyword(), VanBan_.trichYeu),
                    buildStringSpecification(criteria.getKeyword(), VanBan_.soKyHieu),
                    buildStringSpecification(criteria.getKeyword(), VanBan_.coQuanGui),
                    buildStringSpecification(criteria.getKeyword(), VanBan_.noiNhan)
                ));
            }
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), VanBan_.id),
                    buildStringSpecification(criteria.getTrichYeu(), VanBan_.trichYeu),
                    buildStringSpecification(criteria.getSoKyHieu(), VanBan_.soKyHieu),
                    buildRangeSpecification(criteria.getSoVaoSo(), VanBan_.soVaoSo),
                    buildRangeSpecification(criteria.getSoDi(), VanBan_.soDi),
                    buildSpecification(criteria.getLoai(), VanBan_.loai),
                    buildSpecification(criteria.getTrangThai(), VanBan_.trangThai),
                    buildStringSpecification(criteria.getCoQuanGui(), VanBan_.coQuanGui),
                    buildStringSpecification(criteria.getNoiNhan(), VanBan_.noiNhan),
                    buildRangeSpecification(criteria.getNgayDen(), VanBan_.ngayDen),
                    buildRangeSpecification(criteria.getNgayPhatHanh(), VanBan_.ngayPhatHanh),
                    buildRangeSpecification(criteria.getHanXuLy(), VanBan_.hanXuLy),
                    buildRangeSpecification(criteria.getNgayTao(), VanBan_.ngayTao),
                    buildSpecification(criteria.getNguoiTaoId(), root -> root.join(VanBan_.nguoiTao, JoinType.LEFT).get(User_.id)),
                    buildSpecification(criteria.getNguoiPhuTrachId(), root ->
                        root.join(VanBan_.nguoiPhuTrach, JoinType.LEFT).get(User_.id)
                    ),
                    buildSpecification(criteria.getVanBanDenDuocTraLoiId(), root ->
                        root.join(VanBan_.vanBanDenDuocTraLoi, JoinType.LEFT).get(VanBan_.id)
                    )
                )
            );
        }
        return specification;
    }
}
