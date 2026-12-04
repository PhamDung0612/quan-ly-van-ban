package vn.demo.quanlyvanban.service;

import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.demo.quanlyvanban.domain.TepDinhKem;
import vn.demo.quanlyvanban.repository.TepDinhKemRepository;
import vn.demo.quanlyvanban.service.dto.TepDinhKemDTO;
import vn.demo.quanlyvanban.service.mapper.TepDinhKemMapper;

/**
 * Service Implementation for managing {@link vn.demo.quanlyvanban.domain.TepDinhKem}.
 */
@Service
@Transactional
public class TepDinhKemService {

    private static final Logger LOG = LoggerFactory.getLogger(TepDinhKemService.class);

    private final TepDinhKemRepository tepDinhKemRepository;

    private final TepDinhKemMapper tepDinhKemMapper;

    public TepDinhKemService(TepDinhKemRepository tepDinhKemRepository, TepDinhKemMapper tepDinhKemMapper) {
        this.tepDinhKemRepository = tepDinhKemRepository;
        this.tepDinhKemMapper = tepDinhKemMapper;
    }

    /**
     * Save a tepDinhKem.
     *
     * @param tepDinhKemDTO the entity to save.
     * @return the persisted entity.
     */
    public TepDinhKemDTO save(TepDinhKemDTO tepDinhKemDTO) {
        LOG.debug("Request to save TepDinhKem : {}", tepDinhKemDTO);
        TepDinhKem tepDinhKem = tepDinhKemMapper.toEntity(tepDinhKemDTO);
        tepDinhKem = tepDinhKemRepository.save(tepDinhKem);
        return tepDinhKemMapper.toDto(tepDinhKem);
    }

    /**
     * Update a tepDinhKem.
     *
     * @param tepDinhKemDTO the entity to save.
     * @return the persisted entity.
     */
    public TepDinhKemDTO update(TepDinhKemDTO tepDinhKemDTO) {
        LOG.debug("Request to update TepDinhKem : {}", tepDinhKemDTO);
        TepDinhKem tepDinhKem = tepDinhKemMapper.toEntity(tepDinhKemDTO);
        tepDinhKem = tepDinhKemRepository.save(tepDinhKem);
        return tepDinhKemMapper.toDto(tepDinhKem);
    }

    /**
     * Partially update a tepDinhKem.
     *
     * @param tepDinhKemDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<TepDinhKemDTO> partialUpdate(TepDinhKemDTO tepDinhKemDTO) {
        LOG.debug("Request to partially update TepDinhKem : {}", tepDinhKemDTO);

        return tepDinhKemRepository
            .findById(tepDinhKemDTO.getId())
            .map(existingTepDinhKem -> {
                tepDinhKemMapper.partialUpdate(existingTepDinhKem, tepDinhKemDTO);

                return existingTepDinhKem;
            })
            .map(tepDinhKemRepository::save)
            .map(tepDinhKemMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<TepDinhKemDTO> findByVanBanId(Long vanBanId, Pageable pageable) {
        return tepDinhKemRepository.findByVanBanId(vanBanId, pageable).map(tepDinhKemMapper::toDto);
    }

    /**
     * Get all the tepDinhKems.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<TepDinhKemDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all TepDinhKems");
        return tepDinhKemRepository.findAll(pageable).map(tepDinhKemMapper::toDto);
    }

    /**
     * Get all the tepDinhKems with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<TepDinhKemDTO> findAllWithEagerRelationships(Pageable pageable) {
        return tepDinhKemRepository.findAllWithEagerRelationships(pageable).map(tepDinhKemMapper::toDto);
    }

    /**
     * Get one tepDinhKem by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<TepDinhKemDTO> findOne(Long id) {
        LOG.debug("Request to get TepDinhKem : {}", id);
        return tepDinhKemRepository.findOneWithEagerRelationships(id).map(tepDinhKemMapper::toDto);
    }

    /**
     * Delete the tepDinhKem by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete TepDinhKem : {}", id);
        tepDinhKemRepository.deleteById(id);
    }
}
