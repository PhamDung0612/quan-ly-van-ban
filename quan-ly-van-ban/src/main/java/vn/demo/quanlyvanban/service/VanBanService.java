package vn.demo.quanlyvanban.service;

import java.util.Optional;
import java.time.Instant;
import org.springframework.security.access.AccessDeniedException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.demo.quanlyvanban.domain.VanBan;
import vn.demo.quanlyvanban.domain.LichSuXuLy;
import vn.demo.quanlyvanban.domain.User;
import vn.demo.quanlyvanban.domain.enumeration.HanhDongXuLy;
import vn.demo.quanlyvanban.domain.enumeration.TrangThaiVanBan;
import vn.demo.quanlyvanban.repository.LichSuXuLyRepository;
import vn.demo.quanlyvanban.repository.UserRepository;
import vn.demo.quanlyvanban.repository.VanBanRepository;
import vn.demo.quanlyvanban.security.AuthoritiesConstants;
import vn.demo.quanlyvanban.security.SecurityUtils;
import vn.demo.quanlyvanban.service.dto.VanBanDTO;
import vn.demo.quanlyvanban.service.dto.VanBanWorkflowDTO;
import vn.demo.quanlyvanban.service.mapper.VanBanMapper;

/**
 * Service Implementation for managing {@link vn.demo.quanlyvanban.domain.VanBan}.
 */
@Service
@Transactional
public class VanBanService {

    private static final Logger LOG = LoggerFactory.getLogger(VanBanService.class);

    private final VanBanRepository vanBanRepository;

    private final VanBanMapper vanBanMapper;

    private final UserRepository userRepository;

    private final LichSuXuLyRepository lichSuXuLyRepository;

    public VanBanService(
        VanBanRepository vanBanRepository,
        VanBanMapper vanBanMapper,
        UserRepository userRepository,
        LichSuXuLyRepository lichSuXuLyRepository
    ) {
        this.vanBanRepository = vanBanRepository;
        this.vanBanMapper = vanBanMapper;
        this.userRepository = userRepository;
        this.lichSuXuLyRepository = lichSuXuLyRepository;
    }

    /**
     * Save a vanBan.
     *
     * @param vanBanDTO the entity to save.
     * @return the persisted entity.
     */
    public VanBanDTO save(VanBanDTO vanBanDTO) {
        LOG.debug("Request to save VanBan : {}", vanBanDTO);
        VanBan vanBan = vanBanMapper.toEntity(vanBanDTO);
        vanBan.setTrangThai(TrangThaiVanBan.CHO_VAO_SO);
        vanBan = vanBanRepository.save(vanBan);
        User actor = SecurityUtils.getCurrentUserLogin()
            .flatMap(userRepository::findOneByLogin)
            .orElseThrow(() -> new AccessDeniedException("Không xác định được tài khoản tạo văn bản."));
        lichSuXuLyRepository.save(
            new LichSuXuLy()
                .hanhDong(HanhDongXuLy.TAO)
                .trangThaiSau(TrangThaiVanBan.CHO_VAO_SO)
                .ghiChu("Tạo văn bản mới")
                .thoiDiem(Instant.now())
                .vanBan(vanBan)
                .nguoiThucHien(actor)
        );
        return vanBanMapper.toDto(vanBan);
    }

    /**
     * Update a vanBan.
     *
     * @param vanBanDTO the entity to save.
     * @return the persisted entity.
     */
    public VanBanDTO update(VanBanDTO vanBanDTO) {
        LOG.debug("Request to update VanBan : {}", vanBanDTO);
        VanBan vanBan = vanBanMapper.toEntity(vanBanDTO);
        vanBan = vanBanRepository.save(vanBan);
        return vanBanMapper.toDto(vanBan);
    }

    /**
     * Partially update a vanBan.
     *
     * @param vanBanDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<VanBanDTO> partialUpdate(VanBanDTO vanBanDTO) {
        LOG.debug("Request to partially update VanBan : {}", vanBanDTO);

        return vanBanRepository
            .findById(vanBanDTO.getId())
            .map(existingVanBan -> {
                vanBanMapper.partialUpdate(existingVanBan, vanBanDTO);

                return existingVanBan;
            })
            .map(vanBanRepository::save)
            .map(vanBanMapper::toDto);
    }

    public VanBanDTO applyWorkflowAction(Long id, VanBanWorkflowDTO request) {
        VanBan vanBan = vanBanRepository.findOneWithEagerRelationships(id).orElseThrow(() -> new IllegalArgumentException("Không tìm thấy văn bản."));
        User actor = SecurityUtils.getCurrentUserLogin()
            .flatMap(userRepository::findOneByLogin)
            .orElseThrow(() -> new AccessDeniedException("Không xác định được tài khoản hiện tại."));
        HanhDongXuLy action = request.getHanhDong();
        TrangThaiVanBan before = vanBan.getTrangThai();
        TrangThaiVanBan after;

        switch (action) {
            case VAO_SO, PHAN_CONG -> {
                requireRole(actor, AuthoritiesConstants.VAN_THU);
                if (before != TrangThaiVanBan.CHO_VAO_SO) throw new IllegalStateException("Văn bản không ở trạng thái chờ vào sổ.");
                User assignee = request.getNguoiPhuTrachId() == null
                    ? null
                    : userRepository.findById(request.getNguoiPhuTrachId()).orElseThrow(() -> new IllegalArgumentException("Không tìm thấy chuyên viên được giao."));
                if (assignee == null || !hasRole(assignee, AuthoritiesConstants.CHUYEN_VIEN)) {
                    throw new IllegalArgumentException("Cần chọn tài khoản có vai trò chuyên viên.");
                }
                vanBan.setNguoiPhuTrach(assignee);
                after = TrangThaiVanBan.CHO_XU_LY;
            }
            case TRINH_DUYET -> {
                requireRole(actor, AuthoritiesConstants.CHUYEN_VIEN);
                if (vanBan.getNguoiPhuTrach() == null || !actor.getLogin().equals(vanBan.getNguoiPhuTrach().getLogin())) {
                    throw new AccessDeniedException("Chỉ chuyên viên được giao mới được trình duyệt văn bản này.");
                }
                if (before != TrangThaiVanBan.CHO_XU_LY && before != TrangThaiVanBan.DU_THAO) {
                    throw new IllegalStateException("Văn bản chưa sẵn sàng trình lãnh đạo duyệt.");
                }
                after = TrangThaiVanBan.CHO_LANH_DAO_PHE_DUYET;
            }
            case PHE_DUYET -> {
                requireRole(actor, AuthoritiesConstants.LANH_DAO);
                if (before != TrangThaiVanBan.CHO_LANH_DAO_PHE_DUYET) throw new IllegalStateException("Văn bản chưa được trình phê duyệt.");
                after = TrangThaiVanBan.CHO_CAP_SO;
            }
            case TRA_LAI -> {
                requireRole(actor, AuthoritiesConstants.LANH_DAO);
                if (before != TrangThaiVanBan.CHO_LANH_DAO_PHE_DUYET) throw new IllegalStateException("Văn bản chưa được trình phê duyệt.");
                after = TrangThaiVanBan.DU_THAO;
            }
            case CAP_SO, PHAT_HANH -> {
                requireRole(actor, AuthoritiesConstants.VAN_THU);
                if (before != TrangThaiVanBan.CHO_CAP_SO) throw new IllegalStateException("Văn bản chưa được lãnh đạo phê duyệt.");
                after = TrangThaiVanBan.DA_PHAT_HANH;
            }
            default -> throw new IllegalArgumentException("Thao tác này không thuộc quy trình xử lý văn bản.");
        }

        vanBan.setTrangThai(after);
        vanBanRepository.save(vanBan);
        LichSuXuLy history = new LichSuXuLy()
            .hanhDong(action)
            .trangThaiTruoc(before)
            .trangThaiSau(after)
            .ghiChu(request.getGhiChu())
            .thoiDiem(Instant.now())
            .vanBan(vanBan)
            .nguoiThucHien(actor);
        lichSuXuLyRepository.save(history);
        return vanBanMapper.toDto(vanBan);
    }

    private void requireRole(User user, String requiredRole) {
        if (!hasRole(user, AuthoritiesConstants.ADMIN) && !hasRole(user, requiredRole)) {
            throw new AccessDeniedException("Tài khoản không có quyền thực hiện nghiệp vụ này.");
        }
    }

    private boolean hasRole(User user, String role) {
        return user.getAuthorities().stream().anyMatch(authority -> authority.getName().equals(role));
    }

    /**
     * Get all the vanBans with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<VanBanDTO> findAllWithEagerRelationships(Pageable pageable) {
        return vanBanRepository.findAllWithEagerRelationships(pageable).map(vanBanMapper::toDto);
    }

    /**
     * Get one vanBan by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<VanBanDTO> findOne(Long id) {
        LOG.debug("Request to get VanBan : {}", id);
        return vanBanRepository.findOneWithEagerRelationships(id).map(vanBanMapper::toDto);
    }

    /**
     * Delete the vanBan by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete VanBan : {}", id);
        vanBanRepository.deleteById(id);
    }
}
