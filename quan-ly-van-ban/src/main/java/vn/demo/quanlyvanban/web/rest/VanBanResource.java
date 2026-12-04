package vn.demo.quanlyvanban.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;
import vn.demo.quanlyvanban.repository.VanBanRepository;
import vn.demo.quanlyvanban.service.VanBanQueryService;
import vn.demo.quanlyvanban.service.VanBanService;
import vn.demo.quanlyvanban.service.criteria.VanBanCriteria;
import vn.demo.quanlyvanban.service.dto.VanBanDTO;
import vn.demo.quanlyvanban.service.dto.VanBanWorkflowDTO;
import vn.demo.quanlyvanban.web.rest.errors.BadRequestAlertException;

/**
 * REST controller for managing {@link vn.demo.quanlyvanban.domain.VanBan}.
 */
@RestController
@RequestMapping("/api/van-bans")
public class VanBanResource {

    private static final Logger LOG = LoggerFactory.getLogger(VanBanResource.class);

    private static final String ENTITY_NAME = "vanBan";

    @Value("${jhipster.clientApp.name:quanLyVanBan}")
    private String applicationName;

    private final VanBanService vanBanService;

    private final VanBanRepository vanBanRepository;

    private final VanBanQueryService vanBanQueryService;

    public VanBanResource(VanBanService vanBanService, VanBanRepository vanBanRepository, VanBanQueryService vanBanQueryService) {
        this.vanBanService = vanBanService;
        this.vanBanRepository = vanBanRepository;
        this.vanBanQueryService = vanBanQueryService;
    }

    /**
     * {@code POST  /van-bans} : Create a new vanBan.
     *
     * @param vanBanDTO the vanBanDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new vanBanDTO, or with status {@code 400 (Bad Request)} if the vanBan already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_VAN_THU')")
    public ResponseEntity<VanBanDTO> createVanBan(@Valid @RequestBody VanBanDTO vanBanDTO) throws URISyntaxException {
        LOG.debug("REST request to save VanBan : {}", vanBanDTO);
        if (vanBanDTO.getId() != null) {
            throw new BadRequestAlertException("A new vanBan cannot already have an ID", ENTITY_NAME, "idexists");
        }
        vanBanDTO = vanBanService.save(vanBanDTO);
        return ResponseEntity.created(new URI("/api/van-bans/" + vanBanDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, vanBanDTO.getId().toString()))
            .body(vanBanDTO);
    }

    /**
     * {@code PUT  /van-bans/:id} : Updates an existing vanBan.
     *
     * @param id the id of the vanBanDTO to save.
     * @param vanBanDTO the vanBanDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated vanBanDTO,
     * or with status {@code 400 (Bad Request)} if the vanBanDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the vanBanDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<VanBanDTO> updateVanBan(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody VanBanDTO vanBanDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update VanBan : {}, {}", id, vanBanDTO);
        if (vanBanDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, vanBanDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!vanBanRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        vanBanDTO = vanBanService.update(vanBanDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, vanBanDTO.getId().toString()))
            .body(vanBanDTO);
    }

    /**
     * {@code PATCH  /van-bans/:id} : Partial updates given fields of an existing vanBan, field will ignore if it is null
     *
     * @param id the id of the vanBanDTO to save.
     * @param vanBanDTO the vanBanDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated vanBanDTO,
     * or with status {@code 400 (Bad Request)} if the vanBanDTO is not valid,
     * or with status {@code 404 (Not Found)} if the vanBanDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the vanBanDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<VanBanDTO> partialUpdateVanBan(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody VanBanDTO vanBanDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update VanBan : {}, {}", id, vanBanDTO);
        if (vanBanDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, vanBanDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!vanBanRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<VanBanDTO> result = vanBanService.partialUpdate(vanBanDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, vanBanDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /van-bans} : get all the Van Bans.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Van Bans in body.
     */
    @GetMapping("")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_VAN_THU', 'ROLE_CHUYEN_VIEN', 'ROLE_LANH_DAO')")
    public ResponseEntity<List<VanBanDTO>> getAllVanBans(
        VanBanCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get VanBans by criteria: {}", criteria);

        Page<VanBanDTO> page = vanBanQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /van-bans/count} : count all the vanBans.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_VAN_THU', 'ROLE_CHUYEN_VIEN', 'ROLE_LANH_DAO')")
    public ResponseEntity<Long> countVanBans(VanBanCriteria criteria) {
        LOG.debug("REST request to count VanBans by criteria: {}", criteria);
        return ResponseEntity.ok().body(vanBanQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /van-bans/:id} : get the "id" vanBan.
     *
     * @param id the id of the vanBanDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the vanBanDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_VAN_THU', 'ROLE_CHUYEN_VIEN', 'ROLE_LANH_DAO')")
    public ResponseEntity<VanBanDTO> getVanBan(@PathVariable("id") Long id) {
        LOG.debug("REST request to get VanBan : {}", id);
        Optional<VanBanDTO> vanBanDTO = vanBanService.findOne(id);
        return ResponseUtil.wrapOrNotFound(vanBanDTO);
    }

    /**
     * {@code DELETE  /van-bans/:id} : delete the "id" vanBan.
     *
     * @param id the id of the vanBanDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteVanBan(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete VanBan : {}", id);
        vanBanService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }

    @PostMapping("/{id}/workflow")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_VAN_THU', 'ROLE_CHUYEN_VIEN', 'ROLE_LANH_DAO')")
    public ResponseEntity<VanBanDTO> applyWorkflowAction(@PathVariable Long id, @Valid @RequestBody VanBanWorkflowDTO request) {
        LOG.info("Workflow action {} requested for document {}", request.getHanhDong(), id);
        return ResponseEntity.ok(vanBanService.applyWorkflowAction(id, request));
    }
}
