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
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;
import vn.demo.quanlyvanban.repository.LichSuXuLyRepository;
import vn.demo.quanlyvanban.service.LichSuXuLyService;
import vn.demo.quanlyvanban.service.dto.LichSuXuLyDTO;
import vn.demo.quanlyvanban.web.rest.errors.BadRequestAlertException;

/**
 * REST controller for managing {@link vn.demo.quanlyvanban.domain.LichSuXuLy}.
 */
@RestController
@RequestMapping("/api/lich-su-xu-lies")
public class LichSuXuLyResource {

    private static final Logger LOG = LoggerFactory.getLogger(LichSuXuLyResource.class);

    private static final String ENTITY_NAME = "lichSuXuLy";

    @Value("${jhipster.clientApp.name:quanLyVanBan}")
    private String applicationName;

    private final LichSuXuLyService lichSuXuLyService;

    private final LichSuXuLyRepository lichSuXuLyRepository;

    public LichSuXuLyResource(LichSuXuLyService lichSuXuLyService, LichSuXuLyRepository lichSuXuLyRepository) {
        this.lichSuXuLyService = lichSuXuLyService;
        this.lichSuXuLyRepository = lichSuXuLyRepository;
    }

    /**
     * {@code POST  /lich-su-xu-lies} : Create a new lichSuXuLy.
     *
     * @param lichSuXuLyDTO the lichSuXuLyDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new lichSuXuLyDTO, or with status {@code 400 (Bad Request)} if the lichSuXuLy already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<LichSuXuLyDTO> createLichSuXuLy(@Valid @RequestBody LichSuXuLyDTO lichSuXuLyDTO) throws URISyntaxException {
        LOG.debug("REST request to save LichSuXuLy : {}", lichSuXuLyDTO);
        if (lichSuXuLyDTO.getId() != null) {
            throw new BadRequestAlertException("A new lichSuXuLy cannot already have an ID", ENTITY_NAME, "idexists");
        }
        lichSuXuLyDTO = lichSuXuLyService.save(lichSuXuLyDTO);
        return ResponseEntity.created(new URI("/api/lich-su-xu-lies/" + lichSuXuLyDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, lichSuXuLyDTO.getId().toString()))
            .body(lichSuXuLyDTO);
    }

    /**
     * {@code PUT  /lich-su-xu-lies/:id} : Updates an existing lichSuXuLy.
     *
     * @param id the id of the lichSuXuLyDTO to save.
     * @param lichSuXuLyDTO the lichSuXuLyDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated lichSuXuLyDTO,
     * or with status {@code 400 (Bad Request)} if the lichSuXuLyDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the lichSuXuLyDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<LichSuXuLyDTO> updateLichSuXuLy(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody LichSuXuLyDTO lichSuXuLyDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update LichSuXuLy : {}, {}", id, lichSuXuLyDTO);
        if (lichSuXuLyDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, lichSuXuLyDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!lichSuXuLyRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        lichSuXuLyDTO = lichSuXuLyService.update(lichSuXuLyDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, lichSuXuLyDTO.getId().toString()))
            .body(lichSuXuLyDTO);
    }

    /**
     * {@code PATCH  /lich-su-xu-lies/:id} : Partial updates given fields of an existing lichSuXuLy, field will ignore if it is null
     *
     * @param id the id of the lichSuXuLyDTO to save.
     * @param lichSuXuLyDTO the lichSuXuLyDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated lichSuXuLyDTO,
     * or with status {@code 400 (Bad Request)} if the lichSuXuLyDTO is not valid,
     * or with status {@code 404 (Not Found)} if the lichSuXuLyDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the lichSuXuLyDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<LichSuXuLyDTO> partialUpdateLichSuXuLy(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody LichSuXuLyDTO lichSuXuLyDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update LichSuXuLy : {}, {}", id, lichSuXuLyDTO);
        if (lichSuXuLyDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, lichSuXuLyDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!lichSuXuLyRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<LichSuXuLyDTO> result = lichSuXuLyService.partialUpdate(lichSuXuLyDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, lichSuXuLyDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /lich-su-xu-lies} : get all the Lich Su Xu Lies.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Lich Su Xu Lies in body.
     */
    @GetMapping("")
    public ResponseEntity<List<LichSuXuLyDTO>> getAllLichSuXuLies(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of LichSuXuLies");
        Page<LichSuXuLyDTO> page;
        if (eagerload) {
            page = lichSuXuLyService.findAllWithEagerRelationships(pageable);
        } else {
            page = lichSuXuLyService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /lich-su-xu-lies/:id} : get the "id" lichSuXuLy.
     *
     * @param id the id of the lichSuXuLyDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the lichSuXuLyDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<LichSuXuLyDTO> getLichSuXuLy(@PathVariable("id") Long id) {
        LOG.debug("REST request to get LichSuXuLy : {}", id);
        Optional<LichSuXuLyDTO> lichSuXuLyDTO = lichSuXuLyService.findOne(id);
        return ResponseUtil.wrapOrNotFound(lichSuXuLyDTO);
    }

    /**
     * {@code DELETE  /lich-su-xu-lies/:id} : delete the "id" lichSuXuLy.
     *
     * @param id the id of the lichSuXuLyDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLichSuXuLy(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete LichSuXuLy : {}", id);
        lichSuXuLyService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
