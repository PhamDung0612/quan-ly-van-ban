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
import vn.demo.quanlyvanban.repository.TepDinhKemRepository;
import vn.demo.quanlyvanban.service.TepDinhKemService;
import vn.demo.quanlyvanban.service.dto.TepDinhKemDTO;
import vn.demo.quanlyvanban.web.rest.errors.BadRequestAlertException;

/**
 * REST controller for managing {@link vn.demo.quanlyvanban.domain.TepDinhKem}.
 */
@RestController
@RequestMapping("/api/tep-dinh-kems")
public class TepDinhKemResource {

    private static final Logger LOG = LoggerFactory.getLogger(TepDinhKemResource.class);

    private static final String ENTITY_NAME = "tepDinhKem";

    @Value("${jhipster.clientApp.name:quanLyVanBan}")
    private String applicationName;

    private final TepDinhKemService tepDinhKemService;

    private final TepDinhKemRepository tepDinhKemRepository;

    public TepDinhKemResource(TepDinhKemService tepDinhKemService, TepDinhKemRepository tepDinhKemRepository) {
        this.tepDinhKemService = tepDinhKemService;
        this.tepDinhKemRepository = tepDinhKemRepository;
    }

    /**
     * {@code POST  /tep-dinh-kems} : Create a new tepDinhKem.
     *
     * @param tepDinhKemDTO the tepDinhKemDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new tepDinhKemDTO, or with status {@code 400 (Bad Request)} if the tepDinhKem already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TepDinhKemDTO> createTepDinhKem(@Valid @RequestBody TepDinhKemDTO tepDinhKemDTO) throws URISyntaxException {
        LOG.debug("REST request to save TepDinhKem : {}", tepDinhKemDTO);
        if (tepDinhKemDTO.getId() != null) {
            throw new BadRequestAlertException("A new tepDinhKem cannot already have an ID", ENTITY_NAME, "idexists");
        }
        tepDinhKemDTO = tepDinhKemService.save(tepDinhKemDTO);
        return ResponseEntity.created(new URI("/api/tep-dinh-kems/" + tepDinhKemDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, tepDinhKemDTO.getId().toString()))
            .body(tepDinhKemDTO);
    }

    /**
     * {@code PUT  /tep-dinh-kems/:id} : Updates an existing tepDinhKem.
     *
     * @param id the id of the tepDinhKemDTO to save.
     * @param tepDinhKemDTO the tepDinhKemDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated tepDinhKemDTO,
     * or with status {@code 400 (Bad Request)} if the tepDinhKemDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the tepDinhKemDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TepDinhKemDTO> updateTepDinhKem(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody TepDinhKemDTO tepDinhKemDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update TepDinhKem : {}, {}", id, tepDinhKemDTO);
        if (tepDinhKemDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, tepDinhKemDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!tepDinhKemRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        tepDinhKemDTO = tepDinhKemService.update(tepDinhKemDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, tepDinhKemDTO.getId().toString()))
            .body(tepDinhKemDTO);
    }

    /**
     * {@code PATCH  /tep-dinh-kems/:id} : Partial updates given fields of an existing tepDinhKem, field will ignore if it is null
     *
     * @param id the id of the tepDinhKemDTO to save.
     * @param tepDinhKemDTO the tepDinhKemDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated tepDinhKemDTO,
     * or with status {@code 400 (Bad Request)} if the tepDinhKemDTO is not valid,
     * or with status {@code 404 (Not Found)} if the tepDinhKemDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the tepDinhKemDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TepDinhKemDTO> partialUpdateTepDinhKem(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody TepDinhKemDTO tepDinhKemDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update TepDinhKem : {}, {}", id, tepDinhKemDTO);
        if (tepDinhKemDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, tepDinhKemDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!tepDinhKemRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TepDinhKemDTO> result = tepDinhKemService.partialUpdate(tepDinhKemDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, tepDinhKemDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /tep-dinh-kems} : get all the Tep Dinh Kems.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Tep Dinh Kems in body.
     */
    @GetMapping("")
    public ResponseEntity<List<TepDinhKemDTO>> getAllTepDinhKems(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload,
        @RequestParam(name = "vanBanId", required = false) Long vanBanId
    ) {
        LOG.debug("REST request to get a page of TepDinhKems");
        Page<TepDinhKemDTO> page;
        if (vanBanId != null) {
            page = tepDinhKemService.findByVanBanId(vanBanId, pageable);
        } else if (eagerload) {
            page = tepDinhKemService.findAllWithEagerRelationships(pageable);
        } else {
            page = tepDinhKemService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /tep-dinh-kems/:id} : get the "id" tepDinhKem.
     *
     * @param id the id of the tepDinhKemDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the tepDinhKemDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TepDinhKemDTO> getTepDinhKem(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TepDinhKem : {}", id);
        Optional<TepDinhKemDTO> tepDinhKemDTO = tepDinhKemService.findOne(id);
        return ResponseUtil.wrapOrNotFound(tepDinhKemDTO);
    }

    /**
     * {@code DELETE  /tep-dinh-kems/:id} : delete the "id" tepDinhKem.
     *
     * @param id the id of the tepDinhKemDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTepDinhKem(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TepDinhKem : {}", id);
        tepDinhKemService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
