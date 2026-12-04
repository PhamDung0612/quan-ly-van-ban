package vn.demo.quanlyvanban.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static vn.demo.quanlyvanban.domain.LichSuXuLyAsserts.*;
import static vn.demo.quanlyvanban.web.rest.TestUtil.createUpdateProxyForBean;

import jakarta.persistence.EntityManager;
import java.time.Instant;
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
import vn.demo.quanlyvanban.domain.LichSuXuLy;
import vn.demo.quanlyvanban.domain.User;
import vn.demo.quanlyvanban.domain.VanBan;
import vn.demo.quanlyvanban.domain.enumeration.HanhDongXuLy;
import vn.demo.quanlyvanban.domain.enumeration.TrangThaiVanBan;
import vn.demo.quanlyvanban.domain.enumeration.TrangThaiVanBan;
import vn.demo.quanlyvanban.repository.LichSuXuLyRepository;
import vn.demo.quanlyvanban.repository.UserRepository;
import vn.demo.quanlyvanban.service.LichSuXuLyService;
import vn.demo.quanlyvanban.service.dto.LichSuXuLyDTO;
import vn.demo.quanlyvanban.service.mapper.LichSuXuLyMapper;

/**
 * Integration tests for the {@link LichSuXuLyResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class LichSuXuLyResourceIT {

    private static final HanhDongXuLy DEFAULT_HANH_DONG = HanhDongXuLy.TAO;
    private static final HanhDongXuLy UPDATED_HANH_DONG = HanhDongXuLy.VAO_SO;

    private static final TrangThaiVanBan DEFAULT_TRANG_THAI_TRUOC = TrangThaiVanBan.CHO_VAO_SO;
    private static final TrangThaiVanBan UPDATED_TRANG_THAI_TRUOC = TrangThaiVanBan.CHO_XU_LY;

    private static final TrangThaiVanBan DEFAULT_TRANG_THAI_SAU = TrangThaiVanBan.CHO_VAO_SO;
    private static final TrangThaiVanBan UPDATED_TRANG_THAI_SAU = TrangThaiVanBan.CHO_XU_LY;

    private static final String DEFAULT_GHI_CHU = "AAAAAAAAAA";
    private static final String UPDATED_GHI_CHU = "BBBBBBBBBB";

    private static final Instant DEFAULT_THOI_DIEM = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_THOI_DIEM = Instant.ofEpochMilli(1701994617587L);

    private static final String ENTITY_API_URL = "/api/lich-su-xu-lies";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private LichSuXuLyRepository lichSuXuLyRepository;

    @Autowired
    private UserRepository userRepository;

    @Mock
    private LichSuXuLyRepository lichSuXuLyRepositoryMock;

    @Autowired
    private LichSuXuLyMapper lichSuXuLyMapper;

    @Mock
    private LichSuXuLyService lichSuXuLyServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restLichSuXuLyMockMvc;

    private LichSuXuLy lichSuXuLy;

    private LichSuXuLy insertedLichSuXuLy;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static LichSuXuLy createEntity(EntityManager em) {
        LichSuXuLy lichSuXuLy = new LichSuXuLy()
            .hanhDong(DEFAULT_HANH_DONG)
            .trangThaiTruoc(DEFAULT_TRANG_THAI_TRUOC)
            .trangThaiSau(DEFAULT_TRANG_THAI_SAU)
            .ghiChu(DEFAULT_GHI_CHU)
            .thoiDiem(DEFAULT_THOI_DIEM);
        // Add required entity
        VanBan vanBan;
        if (TestUtil.findAll(em, VanBan.class).isEmpty()) {
            vanBan = VanBanResourceIT.createEntity(em);
            em.persist(vanBan);
            em.flush();
        } else {
            vanBan = TestUtil.findAll(em, VanBan.class).getFirst();
        }
        lichSuXuLy.setVanBan(vanBan);
        // Add required entity
        User user = UserResourceIT.createEntity();
        em.persist(user);
        em.flush();
        lichSuXuLy.setNguoiThucHien(user);
        return lichSuXuLy;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static LichSuXuLy createUpdatedEntity(EntityManager em) {
        LichSuXuLy updatedLichSuXuLy = new LichSuXuLy()
            .hanhDong(UPDATED_HANH_DONG)
            .trangThaiTruoc(UPDATED_TRANG_THAI_TRUOC)
            .trangThaiSau(UPDATED_TRANG_THAI_SAU)
            .ghiChu(UPDATED_GHI_CHU)
            .thoiDiem(UPDATED_THOI_DIEM);
        // Add required entity
        VanBan vanBan;
        if (TestUtil.findAll(em, VanBan.class).isEmpty()) {
            vanBan = VanBanResourceIT.createUpdatedEntity(em);
            em.persist(vanBan);
            em.flush();
        } else {
            vanBan = TestUtil.findAll(em, VanBan.class).getFirst();
        }
        updatedLichSuXuLy.setVanBan(vanBan);
        // Add required entity
        User user = UserResourceIT.createEntity();
        em.persist(user);
        em.flush();
        updatedLichSuXuLy.setNguoiThucHien(user);
        return updatedLichSuXuLy;
    }

    @BeforeEach
    void initTest() {
        lichSuXuLy = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedLichSuXuLy != null) {
            lichSuXuLyRepository.delete(insertedLichSuXuLy);
            insertedLichSuXuLy = null;
        }
    }

    @Test
    @Transactional
    void createLichSuXuLy() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the LichSuXuLy
        LichSuXuLyDTO lichSuXuLyDTO = lichSuXuLyMapper.toDto(lichSuXuLy);
        var returnedLichSuXuLyDTO = om.readValue(
            restLichSuXuLyMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lichSuXuLyDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            LichSuXuLyDTO.class
        );

        // Validate the LichSuXuLy in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedLichSuXuLy = lichSuXuLyMapper.toEntity(returnedLichSuXuLyDTO);
        assertLichSuXuLyUpdatableFieldsEquals(returnedLichSuXuLy, getPersistedLichSuXuLy(returnedLichSuXuLy));

        insertedLichSuXuLy = returnedLichSuXuLy;
    }

    @Test
    @Transactional
    void createLichSuXuLyWithExistingId() throws Exception {
        // Create the LichSuXuLy with an existing ID
        lichSuXuLy.setId(1L);
        LichSuXuLyDTO lichSuXuLyDTO = lichSuXuLyMapper.toDto(lichSuXuLy);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restLichSuXuLyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lichSuXuLyDTO)))
            .andExpect(status().isBadRequest());

        // Validate the LichSuXuLy in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkHanhDongIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        lichSuXuLy.setHanhDong(null);

        // Create the LichSuXuLy, which fails.
        LichSuXuLyDTO lichSuXuLyDTO = lichSuXuLyMapper.toDto(lichSuXuLy);

        restLichSuXuLyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lichSuXuLyDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTrangThaiSauIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        lichSuXuLy.setTrangThaiSau(null);

        // Create the LichSuXuLy, which fails.
        LichSuXuLyDTO lichSuXuLyDTO = lichSuXuLyMapper.toDto(lichSuXuLy);

        restLichSuXuLyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lichSuXuLyDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkThoiDiemIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        lichSuXuLy.setThoiDiem(null);

        // Create the LichSuXuLy, which fails.
        LichSuXuLyDTO lichSuXuLyDTO = lichSuXuLyMapper.toDto(lichSuXuLy);

        restLichSuXuLyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lichSuXuLyDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllLichSuXuLies() throws Exception {
        // Initialize the database
        insertedLichSuXuLy = lichSuXuLyRepository.saveAndFlush(lichSuXuLy);

        // Get all the lichSuXuLyList
        restLichSuXuLyMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(lichSuXuLy.getId().intValue())))
            .andExpect(jsonPath("$.[*].hanhDong").value(hasItem(DEFAULT_HANH_DONG.toString())))
            .andExpect(jsonPath("$.[*].trangThaiTruoc").value(hasItem(DEFAULT_TRANG_THAI_TRUOC.toString())))
            .andExpect(jsonPath("$.[*].trangThaiSau").value(hasItem(DEFAULT_TRANG_THAI_SAU.toString())))
            .andExpect(jsonPath("$.[*].ghiChu").value(hasItem(DEFAULT_GHI_CHU)))
            .andExpect(jsonPath("$.[*].thoiDiem").value(hasItem(DEFAULT_THOI_DIEM.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllLichSuXuLiesWithEagerRelationshipsIsEnabled() throws Exception {
        when(lichSuXuLyServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restLichSuXuLyMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(lichSuXuLyServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllLichSuXuLiesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(lichSuXuLyServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restLichSuXuLyMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(lichSuXuLyRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getLichSuXuLy() throws Exception {
        // Initialize the database
        insertedLichSuXuLy = lichSuXuLyRepository.saveAndFlush(lichSuXuLy);

        // Get the lichSuXuLy
        restLichSuXuLyMockMvc
            .perform(get(ENTITY_API_URL_ID, lichSuXuLy.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(lichSuXuLy.getId().intValue()))
            .andExpect(jsonPath("$.hanhDong").value(DEFAULT_HANH_DONG.toString()))
            .andExpect(jsonPath("$.trangThaiTruoc").value(DEFAULT_TRANG_THAI_TRUOC.toString()))
            .andExpect(jsonPath("$.trangThaiSau").value(DEFAULT_TRANG_THAI_SAU.toString()))
            .andExpect(jsonPath("$.ghiChu").value(DEFAULT_GHI_CHU))
            .andExpect(jsonPath("$.thoiDiem").value(DEFAULT_THOI_DIEM.toString()));
    }

    @Test
    @Transactional
    void getNonExistingLichSuXuLy() throws Exception {
        // Get the lichSuXuLy
        restLichSuXuLyMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingLichSuXuLy() throws Exception {
        // Initialize the database
        insertedLichSuXuLy = lichSuXuLyRepository.saveAndFlush(lichSuXuLy);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the lichSuXuLy
        LichSuXuLy updatedLichSuXuLy = lichSuXuLyRepository.findById(lichSuXuLy.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedLichSuXuLy are not directly saved in db
        em.detach(updatedLichSuXuLy);
        updatedLichSuXuLy
            .hanhDong(UPDATED_HANH_DONG)
            .trangThaiTruoc(UPDATED_TRANG_THAI_TRUOC)
            .trangThaiSau(UPDATED_TRANG_THAI_SAU)
            .ghiChu(UPDATED_GHI_CHU)
            .thoiDiem(UPDATED_THOI_DIEM);
        LichSuXuLyDTO lichSuXuLyDTO = lichSuXuLyMapper.toDto(updatedLichSuXuLy);

        restLichSuXuLyMockMvc
            .perform(
                put(ENTITY_API_URL_ID, lichSuXuLyDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(lichSuXuLyDTO))
            )
            .andExpect(status().isOk());

        // Validate the LichSuXuLy in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedLichSuXuLyToMatchAllProperties(updatedLichSuXuLy);
    }

    @Test
    @Transactional
    void putNonExistingLichSuXuLy() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lichSuXuLy.setId(longCount.incrementAndGet());

        // Create the LichSuXuLy
        LichSuXuLyDTO lichSuXuLyDTO = lichSuXuLyMapper.toDto(lichSuXuLy);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restLichSuXuLyMockMvc
            .perform(
                put(ENTITY_API_URL_ID, lichSuXuLyDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(lichSuXuLyDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LichSuXuLy in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchLichSuXuLy() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lichSuXuLy.setId(longCount.incrementAndGet());

        // Create the LichSuXuLy
        LichSuXuLyDTO lichSuXuLyDTO = lichSuXuLyMapper.toDto(lichSuXuLy);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLichSuXuLyMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(lichSuXuLyDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LichSuXuLy in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamLichSuXuLy() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lichSuXuLy.setId(longCount.incrementAndGet());

        // Create the LichSuXuLy
        LichSuXuLyDTO lichSuXuLyDTO = lichSuXuLyMapper.toDto(lichSuXuLy);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLichSuXuLyMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lichSuXuLyDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the LichSuXuLy in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateLichSuXuLyWithPatch() throws Exception {
        // Initialize the database
        insertedLichSuXuLy = lichSuXuLyRepository.saveAndFlush(lichSuXuLy);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the lichSuXuLy using partial update
        LichSuXuLy partialUpdatedLichSuXuLy = new LichSuXuLy();
        partialUpdatedLichSuXuLy.setId(lichSuXuLy.getId());

        partialUpdatedLichSuXuLy.trangThaiTruoc(UPDATED_TRANG_THAI_TRUOC).ghiChu(UPDATED_GHI_CHU).thoiDiem(UPDATED_THOI_DIEM);

        restLichSuXuLyMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedLichSuXuLy.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedLichSuXuLy))
            )
            .andExpect(status().isOk());

        // Validate the LichSuXuLy in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertLichSuXuLyUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedLichSuXuLy, lichSuXuLy),
            getPersistedLichSuXuLy(lichSuXuLy)
        );
    }

    @Test
    @Transactional
    void fullUpdateLichSuXuLyWithPatch() throws Exception {
        // Initialize the database
        insertedLichSuXuLy = lichSuXuLyRepository.saveAndFlush(lichSuXuLy);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the lichSuXuLy using partial update
        LichSuXuLy partialUpdatedLichSuXuLy = new LichSuXuLy();
        partialUpdatedLichSuXuLy.setId(lichSuXuLy.getId());

        partialUpdatedLichSuXuLy
            .hanhDong(UPDATED_HANH_DONG)
            .trangThaiTruoc(UPDATED_TRANG_THAI_TRUOC)
            .trangThaiSau(UPDATED_TRANG_THAI_SAU)
            .ghiChu(UPDATED_GHI_CHU)
            .thoiDiem(UPDATED_THOI_DIEM);

        restLichSuXuLyMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedLichSuXuLy.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedLichSuXuLy))
            )
            .andExpect(status().isOk());

        // Validate the LichSuXuLy in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertLichSuXuLyUpdatableFieldsEquals(partialUpdatedLichSuXuLy, getPersistedLichSuXuLy(partialUpdatedLichSuXuLy));
    }

    @Test
    @Transactional
    void patchNonExistingLichSuXuLy() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lichSuXuLy.setId(longCount.incrementAndGet());

        // Create the LichSuXuLy
        LichSuXuLyDTO lichSuXuLyDTO = lichSuXuLyMapper.toDto(lichSuXuLy);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restLichSuXuLyMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, lichSuXuLyDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(lichSuXuLyDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LichSuXuLy in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchLichSuXuLy() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lichSuXuLy.setId(longCount.incrementAndGet());

        // Create the LichSuXuLy
        LichSuXuLyDTO lichSuXuLyDTO = lichSuXuLyMapper.toDto(lichSuXuLy);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLichSuXuLyMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(lichSuXuLyDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LichSuXuLy in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamLichSuXuLy() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lichSuXuLy.setId(longCount.incrementAndGet());

        // Create the LichSuXuLy
        LichSuXuLyDTO lichSuXuLyDTO = lichSuXuLyMapper.toDto(lichSuXuLy);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLichSuXuLyMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(lichSuXuLyDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the LichSuXuLy in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteLichSuXuLy() throws Exception {
        // Initialize the database
        insertedLichSuXuLy = lichSuXuLyRepository.saveAndFlush(lichSuXuLy);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the lichSuXuLy
        restLichSuXuLyMockMvc
            .perform(delete(ENTITY_API_URL_ID, lichSuXuLy.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return lichSuXuLyRepository.count();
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

    protected LichSuXuLy getPersistedLichSuXuLy(LichSuXuLy lichSuXuLy) {
        return lichSuXuLyRepository.findById(lichSuXuLy.getId()).orElseThrow();
    }

    protected void assertPersistedLichSuXuLyToMatchAllProperties(LichSuXuLy expectedLichSuXuLy) {
        assertLichSuXuLyAllPropertiesEquals(expectedLichSuXuLy, getPersistedLichSuXuLy(expectedLichSuXuLy));
    }

    protected void assertPersistedLichSuXuLyToMatchUpdatableProperties(LichSuXuLy expectedLichSuXuLy) {
        assertLichSuXuLyAllUpdatablePropertiesEquals(expectedLichSuXuLy, getPersistedLichSuXuLy(expectedLichSuXuLy));
    }
}
