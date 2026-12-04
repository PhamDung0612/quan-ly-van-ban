package vn.demo.quanlyvanban.service;

import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.demo.quanlyvanban.domain.LichSuXuLy;
import vn.demo.quanlyvanban.repository.LichSuXuLyRepository;
import vn.demo.quanlyvanban.service.dto.LichSuXuLyDTO;
import vn.demo.quanlyvanban.service.mapper.LichSuXuLyMapper;

/**
 * Service Implementation for managing {@link vn.demo.quanlyvanban.domain.LichSuXuLy}.
 */
@Service
@Transactional
public class LichSuXuLyService {

    private static final Logger LOG = LoggerFactory.getLogger(LichSuXuLyService.class);

    private final LichSuXuLyRepository lichSuXuLyRepository;

    private final LichSuXuLyMapper lichSuXuLyMapper;

    public LichSuXuLyService(LichSuXuLyRepository lichSuXuLyRepository, LichSuXuLyMapper lichSuXuLyMapper) {
        this.lichSuXuLyRepository = lichSuXuLyRepository;
        this.lichSuXuLyMapper = lichSuXuLyMapper;
    }

    /**
     * Save a lichSuXuLy.
     *
     * @param lichSuXuLyDTO the entity to save.
     * @return the persisted entity.
     */
    public LichSuXuLyDTO save(LichSuXuLyDTO lichSuXuLyDTO) {
        LOG.debug("Request to save LichSuXuLy : {}", lichSuXuLyDTO);
        LichSuXuLy lichSuXuLy = lichSuXuLyMapper.toEntity(lichSuXuLyDTO);
        lichSuXuLy = lichSuXuLyRepository.save(lichSuXuLy);
        return lichSuXuLyMapper.toDto(lichSuXuLy);
    }

    /**
     * Update a lichSuXuLy.
     *
     * @param lichSuXuLyDTO the entity to save.
     * @return the persisted entity.
     */
    public LichSuXuLyDTO update(LichSuXuLyDTO lichSuXuLyDTO) {
        LOG.debug("Request to update LichSuXuLy : {}", lichSuXuLyDTO);
        LichSuXuLy lichSuXuLy = lichSuXuLyMapper.toEntity(lichSuXuLyDTO);
        lichSuXuLy = lichSuXuLyRepository.save(lichSuXuLy);
        return lichSuXuLyMapper.toDto(lichSuXuLy);
    }

    /**
     * Partially update a lichSuXuLy.
     *
     * @param lichSuXuLyDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<LichSuXuLyDTO> partialUpdate(LichSuXuLyDTO lichSuXuLyDTO) {
        LOG.debug("Request to partially update LichSuXuLy : {}", lichSuXuLyDTO);

        return lichSuXuLyRepository
            .findById(lichSuXuLyDTO.getId())
            .map(existingLichSuXuLy -> {
                lichSuXuLyMapper.partialUpdate(existingLichSuXuLy, lichSuXuLyDTO);

                return existingLichSuXuLy;
            })
            .map(lichSuXuLyRepository::save)
            .map(lichSuXuLyMapper::toDto);
    }

    /**
     * Get all the lichSuXuLies.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<LichSuXuLyDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all LichSuXuLies");
        return lichSuXuLyRepository.findAll(pageable).map(lichSuXuLyMapper::toDto);
    }

    /**
     * Get all the lichSuXuLies with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<LichSuXuLyDTO> findAllWithEagerRelationships(Pageable pageable) {
        return lichSuXuLyRepository.findAllWithEagerRelationships(pageable).map(lichSuXuLyMapper::toDto);
    }

    /**
     * Get one lichSuXuLy by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<LichSuXuLyDTO> findOne(Long id) {
        LOG.debug("Request to get LichSuXuLy : {}", id);
        return lichSuXuLyRepository.findOneWithEagerRelationships(id).map(lichSuXuLyMapper::toDto);
    }

    /**
     * Delete the lichSuXuLy by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete LichSuXuLy : {}", id);
        lichSuXuLyRepository.deleteById(id);
    }
}
