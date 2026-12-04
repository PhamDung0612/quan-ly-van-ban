package vn.demo.quanlyvanban.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static vn.demo.quanlyvanban.domain.TepDinhKemAsserts.*;
import static vn.demo.quanlyvanban.web.rest.TestUtil.createUpdateProxyForBean;

import jakarta.persistence.EntityManager;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;
import vn.demo.quanlyvanban.IntegrationTest;
import vn.demo.quanlyvanban.domain.TepDinhKem;
import vn.demo.quanlyvanban.domain.VanBan;
import vn.demo.quanlyvanban.repository.TepDinhKemRepository;
import vn.demo.quanlyvanban.service.TepDinhKemService;
import vn.demo.quanlyvanban.service.dto.TepDinhKemDTO;
import vn.demo.quanlyvanban.service.mapper.TepDinhKemMapper;

/**
 * Integration tests for the {@link TepDinhKemResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class TepDinhKemResourceIT {

    private static final String DEFAULT_TEN_TEP = "AAAAAAAAAA";
    private static final String UPDATED_TEN_TEP = "BBBBBBBBBB";

    private static final String DEFAULT_DUONG_DAN = "AAAAAAAAAA";
    private static final String UPDATED_DUONG_DAN = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/tep-dinh-kems";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TepDinhKemRepository tepDinhKemRepository;

    @Mock
    private TepDinhKemRepository tepDinhKemRepositoryMock;

    @Autowired
    private TepDinhKemMapper tepDinhKemMapper;

    @Mock
    private TepDinhKemService tepDinhKemServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTepDinhKemMockMvc;

    private TepDinhKem tepDinhKem;

    private TepDinhKem insertedTepDinhKem;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TepDinhKem createEntity(EntityManager em) {
        TepDinhKem tepDinhKem = new TepDinhKem().tenTep(DEFAULT_TEN_TEP).duongDan(DEFAULT_DUONG_DAN);
        // Add required entity
        VanBan vanBan;
        if (TestUtil.findAll(em, VanBan.class).isEmpty()) {
            vanBan = VanBanResourceIT.createEntity(em);
            em.persist(vanBan);
            em.flush();
        } else {
            vanBan = TestUtil.findAll(em, VanBan.class).getFirst();
        }
        tepDinhKem.setVanBan(vanBan);
        return tepDinhKem;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TepDinhKem createUpdatedEntity(EntityManager em) {
        TepDinhKem updatedTepDinhKem = new TepDinhKem().tenTep(UPDATED_TEN_TEP).duongDan(UPDATED_DUONG_DAN);
        // Add required entity
        VanBan vanBan;
        if (TestUtil.findAll(em, VanBan.class).isEmpty()) {
            vanBan = VanBanResourceIT.createUpdatedEntity(em);
            em.persist(vanBan);
            em.flush();
        } else {
            vanBan = TestUtil.findAll(em, VanBan.class).getFirst();
        }
        updatedTepDinhKem.setVanBan(vanBan);
        return updatedTepDinhKem;
    }

    @BeforeEach
    void initTest() {
        tepDinhKem = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedTepDinhKem != null) {
            tepDinhKemRepository.delete(insertedTepDinhKem);
            insertedTepDinhKem = null;
        }
    }

    @Test
    @Transactional
    void createTepDinhKem() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TepDinhKem
        TepDinhKemDTO tepDinhKemDTO = tepDinhKemMapper.toDto(tepDinhKem);
        var returnedTepDinhKemDTO = om.readValue(
            restTepDinhKemMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tepDinhKemDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TepDinhKemDTO.class
        );

        // Validate the TepDinhKem in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedTepDinhKem = tepDinhKemMapper.toEntity(returnedTepDinhKemDTO);
        assertTepDinhKemUpdatableFieldsEquals(returnedTepDinhKem, getPersistedTepDinhKem(returnedTepDinhKem));

        insertedTepDinhKem = returnedTepDinhKem;
    }

    @Test
    @Transactional
    void createTepDinhKemWithExistingId() throws Exception {
        // Create the TepDinhKem with an existing ID
        tepDinhKem.setId(1L);
        TepDinhKemDTO tepDinhKemDTO = tepDinhKemMapper.toDto(tepDinhKem);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTepDinhKemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tepDinhKemDTO)))
            .andExpect(status().isBadRequest());

        // Validate the TepDinhKem in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkTenTepIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tepDinhKem.setTenTep(null);

        // Create the TepDinhKem, which fails.
        TepDinhKemDTO tepDinhKemDTO = tepDinhKemMapper.toDto(tepDinhKem);

        restTepDinhKemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tepDinhKemDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDuongDanIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tepDinhKem.setDuongDan(null);

        // Create the TepDinhKem, which fails.
        TepDinhKemDTO tepDinhKemDTO = tepDinhKemMapper.toDto(tepDinhKem);

        restTepDinhKemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tepDinhKemDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllTepDinhKems() throws Exception {
        // Initialize the database
        insertedTepDinhKem = tepDinhKemRepository.saveAndFlush(tepDinhKem);

        // Get all the tepDinhKemList
        restTepDinhKemMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(tepDinhKem.getId().intValue())))
            .andExpect(jsonPath("$.[*].tenTep").value(hasItem(DEFAULT_TEN_TEP)))
            .andExpect(jsonPath("$.[*].duongDan").value(hasItem(DEFAULT_DUONG_DAN)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTepDinhKemsWithEagerRelationshipsIsEnabled() throws Exception {
        when(tepDinhKemServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTepDinhKemMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(tepDinhKemServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTepDinhKemsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(tepDinhKemServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTepDinhKemMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(tepDinhKemRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getTepDinhKem() throws Exception {
        // Initialize the database
        insertedTepDinhKem = tepDinhKemRepository.saveAndFlush(tepDinhKem);

        // Get the tepDinhKem
        restTepDinhKemMockMvc
            .perform(get(ENTITY_API_URL_ID, tepDinhKem.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(tepDinhKem.getId().intValue()))
            .andExpect(jsonPath("$.tenTep").value(DEFAULT_TEN_TEP))
            .andExpect(jsonPath("$.duongDan").value(DEFAULT_DUONG_DAN));
    }

    @Test
    @Transactional
    void getNonExistingTepDinhKem() throws Exception {
        // Get the tepDinhKem
        restTepDinhKemMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTepDinhKem() throws Exception {
        // Initialize the database
        insertedTepDinhKem = tepDinhKemRepository.saveAndFlush(tepDinhKem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tepDinhKem
        TepDinhKem updatedTepDinhKem = tepDinhKemRepository.findById(tepDinhKem.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTepDinhKem are not directly saved in db
        em.detach(updatedTepDinhKem);
        updatedTepDinhKem.tenTep(UPDATED_TEN_TEP).duongDan(UPDATED_DUONG_DAN);
        TepDinhKemDTO tepDinhKemDTO = tepDinhKemMapper.toDto(updatedTepDinhKem);

        restTepDinhKemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, tepDinhKemDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tepDinhKemDTO))
            )
            .andExpect(status().isOk());

        // Validate the TepDinhKem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTepDinhKemToMatchAllProperties(updatedTepDinhKem);
    }

    @Test
    @Transactional
    void putNonExistingTepDinhKem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tepDinhKem.setId(longCount.incrementAndGet());

        // Create the TepDinhKem
        TepDinhKemDTO tepDinhKemDTO = tepDinhKemMapper.toDto(tepDinhKem);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTepDinhKemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, tepDinhKemDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tepDinhKemDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TepDinhKem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTepDinhKem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tepDinhKem.setId(longCount.incrementAndGet());

        // Create the TepDinhKem
        TepDinhKemDTO tepDinhKemDTO = tepDinhKemMapper.toDto(tepDinhKem);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTepDinhKemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tepDinhKemDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TepDinhKem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTepDinhKem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tepDinhKem.setId(longCount.incrementAndGet());

        // Create the TepDinhKem
        TepDinhKemDTO tepDinhKemDTO = tepDinhKemMapper.toDto(tepDinhKem);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTepDinhKemMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tepDinhKemDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TepDinhKem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTepDinhKemWithPatch() throws Exception {
        // Initialize the database
        insertedTepDinhKem = tepDinhKemRepository.saveAndFlush(tepDinhKem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tepDinhKem using partial update
        TepDinhKem partialUpdatedTepDinhKem = new TepDinhKem();
        partialUpdatedTepDinhKem.setId(tepDinhKem.getId());

        partialUpdatedTepDinhKem.tenTep(UPDATED_TEN_TEP).duongDan(UPDATED_DUONG_DAN);

        restTepDinhKemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTepDinhKem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTepDinhKem))
            )
            .andExpect(status().isOk());

        // Validate the TepDinhKem in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTepDinhKemUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTepDinhKem, tepDinhKem),
            getPersistedTepDinhKem(tepDinhKem)
        );
    }

    @Test
    @Transactional
    void fullUpdateTepDinhKemWithPatch() throws Exception {
        // Initialize the database
        insertedTepDinhKem = tepDinhKemRepository.saveAndFlush(tepDinhKem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tepDinhKem using partial update
        TepDinhKem partialUpdatedTepDinhKem = new TepDinhKem();
        partialUpdatedTepDinhKem.setId(tepDinhKem.getId());

        partialUpdatedTepDinhKem.tenTep(UPDATED_TEN_TEP).duongDan(UPDATED_DUONG_DAN);

        restTepDinhKemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTepDinhKem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTepDinhKem))
            )
            .andExpect(status().isOk());

        // Validate the TepDinhKem in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTepDinhKemUpdatableFieldsEquals(partialUpdatedTepDinhKem, getPersistedTepDinhKem(partialUpdatedTepDinhKem));
    }

    @Test
    @Transactional
    void patchNonExistingTepDinhKem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tepDinhKem.setId(longCount.incrementAndGet());

        // Create the TepDinhKem
        TepDinhKemDTO tepDinhKemDTO = tepDinhKemMapper.toDto(tepDinhKem);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTepDinhKemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, tepDinhKemDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tepDinhKemDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TepDinhKem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTepDinhKem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tepDinhKem.setId(longCount.incrementAndGet());

        // Create the TepDinhKem
        TepDinhKemDTO tepDinhKemDTO = tepDinhKemMapper.toDto(tepDinhKem);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTepDinhKemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tepDinhKemDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TepDinhKem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTepDinhKem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tepDinhKem.setId(longCount.incrementAndGet());

        // Create the TepDinhKem
        TepDinhKemDTO tepDinhKemDTO = tepDinhKemMapper.toDto(tepDinhKem);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTepDinhKemMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(tepDinhKemDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TepDinhKem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTepDinhKem() throws Exception {
        // Initialize the database
        insertedTepDinhKem = tepDinhKemRepository.saveAndFlush(tepDinhKem);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the tepDinhKem
        restTepDinhKemMockMvc
            .perform(delete(ENTITY_API_URL_ID, tepDinhKem.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return tepDinhKemRepository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected TepDinhKem getPersistedTepDinhKem(TepDinhKem tepDinhKem) {
        return tepDinhKemRepository.findById(tepDinhKem.getId()).orElseThrow();
    }

    protected void assertPersistedTepDinhKemToMatchAllProperties(TepDinhKem expectedTepDinhKem) {
        assertTepDinhKemAllPropertiesEquals(expectedTepDinhKem, getPersistedTepDinhKem(expectedTepDinhKem));
    }

    protected void assertPersistedTepDinhKemToMatchUpdatableProperties(TepDinhKem expectedTepDinhKem) {
        assertTepDinhKemAllUpdatablePropertiesEquals(expectedTepDinhKem, getPersistedTepDinhKem(expectedTepDinhKem));
    }
}
