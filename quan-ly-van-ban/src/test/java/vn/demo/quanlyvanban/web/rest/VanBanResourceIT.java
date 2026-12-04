package vn.demo.quanlyvanban.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static vn.demo.quanlyvanban.domain.VanBanAsserts.*;
import static vn.demo.quanlyvanban.web.rest.TestUtil.createUpdateProxyForBean;

import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.LocalDate;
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
import vn.demo.quanlyvanban.domain.User;
import vn.demo.quanlyvanban.domain.VanBan;
import vn.demo.quanlyvanban.domain.VanBan;
import vn.demo.quanlyvanban.domain.enumeration.LoaiVanBan;
import vn.demo.quanlyvanban.domain.enumeration.TrangThaiVanBan;
import vn.demo.quanlyvanban.repository.UserRepository;
import vn.demo.quanlyvanban.repository.VanBanRepository;
import vn.demo.quanlyvanban.service.VanBanService;
import vn.demo.quanlyvanban.service.dto.VanBanDTO;
import vn.demo.quanlyvanban.service.mapper.VanBanMapper;

/**
 * Integration tests for the {@link VanBanResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class VanBanResourceIT {

    private static final String DEFAULT_TRICH_YEU = "AAAAAAAAAA";
    private static final String UPDATED_TRICH_YEU = "BBBBBBBBBB";

    private static final String DEFAULT_SO_KY_HIEU = "AAAAAAAAAA";
    private static final String UPDATED_SO_KY_HIEU = "BBBBBBBBBB";

    private static final Integer DEFAULT_SO_VAO_SO = 1;
    private static final Integer UPDATED_SO_VAO_SO = 2;
    private static final Integer SMALLER_SO_VAO_SO = 1 - 1;

    private static final Integer DEFAULT_SO_DI = 1;
    private static final Integer UPDATED_SO_DI = 2;
    private static final Integer SMALLER_SO_DI = 1 - 1;

    private static final LoaiVanBan DEFAULT_LOAI = LoaiVanBan.DEN;
    private static final LoaiVanBan UPDATED_LOAI = LoaiVanBan.DI;

    private static final TrangThaiVanBan DEFAULT_TRANG_THAI = TrangThaiVanBan.CHO_VAO_SO;
    private static final TrangThaiVanBan UPDATED_TRANG_THAI = TrangThaiVanBan.CHO_XU_LY;

    private static final String DEFAULT_CO_QUAN_GUI = "AAAAAAAAAA";
    private static final String UPDATED_CO_QUAN_GUI = "BBBBBBBBBB";

    private static final String DEFAULT_NOI_NHAN = "AAAAAAAAAA";
    private static final String UPDATED_NOI_NHAN = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_NGAY_DEN = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_NGAY_DEN = LocalDate.parse("2023-12-08");
    private static final LocalDate SMALLER_NGAY_DEN = LocalDate.ofEpochDay(-1L);

    private static final LocalDate DEFAULT_NGAY_PHAT_HANH = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_NGAY_PHAT_HANH = LocalDate.parse("2023-12-08");
    private static final LocalDate SMALLER_NGAY_PHAT_HANH = LocalDate.ofEpochDay(-1L);

    private static final LocalDate DEFAULT_HAN_XU_LY = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_HAN_XU_LY = LocalDate.parse("2023-12-08");
    private static final LocalDate SMALLER_HAN_XU_LY = LocalDate.ofEpochDay(-1L);

    private static final Instant DEFAULT_NGAY_TAO = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_NGAY_TAO = Instant.ofEpochMilli(1701994617587L);

    private static final String ENTITY_API_URL = "/api/van-bans";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private VanBanRepository vanBanRepository;

    @Autowired
    private UserRepository userRepository;

    @Mock
    private VanBanRepository vanBanRepositoryMock;

    @Autowired
    private VanBanMapper vanBanMapper;

    @Mock
    private VanBanService vanBanServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restVanBanMockMvc;

    private VanBan vanBan;

    private VanBan insertedVanBan;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static VanBan createEntity(EntityManager em) {
        VanBan vanBan = new VanBan()
            .trichYeu(DEFAULT_TRICH_YEU)
            .soKyHieu(DEFAULT_SO_KY_HIEU)
            .soVaoSo(DEFAULT_SO_VAO_SO)
            .soDi(DEFAULT_SO_DI)
            .loai(DEFAULT_LOAI)
            .trangThai(DEFAULT_TRANG_THAI)
            .coQuanGui(DEFAULT_CO_QUAN_GUI)
            .noiNhan(DEFAULT_NOI_NHAN)
            .ngayDen(DEFAULT_NGAY_DEN)
            .ngayPhatHanh(DEFAULT_NGAY_PHAT_HANH)
            .hanXuLy(DEFAULT_HAN_XU_LY)
            .ngayTao(DEFAULT_NGAY_TAO);
        // Add required entity
        User user = UserResourceIT.createEntity();
        em.persist(user);
        em.flush();
        vanBan.setNguoiTao(user);
        return vanBan;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static VanBan createUpdatedEntity(EntityManager em) {
        VanBan updatedVanBan = new VanBan()
            .trichYeu(UPDATED_TRICH_YEU)
            .soKyHieu(UPDATED_SO_KY_HIEU)
            .soVaoSo(UPDATED_SO_VAO_SO)
            .soDi(UPDATED_SO_DI)
            .loai(UPDATED_LOAI)
            .trangThai(UPDATED_TRANG_THAI)
            .coQuanGui(UPDATED_CO_QUAN_GUI)
            .noiNhan(UPDATED_NOI_NHAN)
            .ngayDen(UPDATED_NGAY_DEN)
            .ngayPhatHanh(UPDATED_NGAY_PHAT_HANH)
            .hanXuLy(UPDATED_HAN_XU_LY)
            .ngayTao(UPDATED_NGAY_TAO);
        // Add required entity
        User user = UserResourceIT.createEntity();
        em.persist(user);
        em.flush();
        updatedVanBan.setNguoiTao(user);
        return updatedVanBan;
    }

    @BeforeEach
    void initTest() {
        vanBan = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedVanBan != null) {
            vanBanRepository.delete(insertedVanBan);
            insertedVanBan = null;
        }
    }

    @Test
    @Transactional
    void createVanBan() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the VanBan
        VanBanDTO vanBanDTO = vanBanMapper.toDto(vanBan);
        var returnedVanBanDTO = om.readValue(
            restVanBanMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(vanBanDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            VanBanDTO.class
        );

        // Validate the VanBan in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedVanBan = vanBanMapper.toEntity(returnedVanBanDTO);
        assertVanBanUpdatableFieldsEquals(returnedVanBan, getPersistedVanBan(returnedVanBan));

        insertedVanBan = returnedVanBan;
    }

    @Test
    @Transactional
    void createVanBanWithExistingId() throws Exception {
        // Create the VanBan with an existing ID
        vanBan.setId(1L);
        VanBanDTO vanBanDTO = vanBanMapper.toDto(vanBan);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restVanBanMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(vanBanDTO)))
            .andExpect(status().isBadRequest());

        // Validate the VanBan in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkTrichYeuIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        vanBan.setTrichYeu(null);

        // Create the VanBan, which fails.
        VanBanDTO vanBanDTO = vanBanMapper.toDto(vanBan);

        restVanBanMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(vanBanDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLoaiIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        vanBan.setLoai(null);

        // Create the VanBan, which fails.
        VanBanDTO vanBanDTO = vanBanMapper.toDto(vanBan);

        restVanBanMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(vanBanDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTrangThaiIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        vanBan.setTrangThai(null);

        // Create the VanBan, which fails.
        VanBanDTO vanBanDTO = vanBanMapper.toDto(vanBan);

        restVanBanMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(vanBanDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNgayTaoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        vanBan.setNgayTao(null);

        // Create the VanBan, which fails.
        VanBanDTO vanBanDTO = vanBanMapper.toDto(vanBan);

        restVanBanMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(vanBanDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllVanBans() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList
        restVanBanMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(vanBan.getId().intValue())))
            .andExpect(jsonPath("$.[*].trichYeu").value(hasItem(DEFAULT_TRICH_YEU)))
            .andExpect(jsonPath("$.[*].soKyHieu").value(hasItem(DEFAULT_SO_KY_HIEU)))
            .andExpect(jsonPath("$.[*].soVaoSo").value(hasItem(DEFAULT_SO_VAO_SO)))
            .andExpect(jsonPath("$.[*].soDi").value(hasItem(DEFAULT_SO_DI)))
            .andExpect(jsonPath("$.[*].loai").value(hasItem(DEFAULT_LOAI.toString())))
            .andExpect(jsonPath("$.[*].trangThai").value(hasItem(DEFAULT_TRANG_THAI.toString())))
            .andExpect(jsonPath("$.[*].coQuanGui").value(hasItem(DEFAULT_CO_QUAN_GUI)))
            .andExpect(jsonPath("$.[*].noiNhan").value(hasItem(DEFAULT_NOI_NHAN)))
            .andExpect(jsonPath("$.[*].ngayDen").value(hasItem(DEFAULT_NGAY_DEN.toString())))
            .andExpect(jsonPath("$.[*].ngayPhatHanh").value(hasItem(DEFAULT_NGAY_PHAT_HANH.toString())))
            .andExpect(jsonPath("$.[*].hanXuLy").value(hasItem(DEFAULT_HAN_XU_LY.toString())))
            .andExpect(jsonPath("$.[*].ngayTao").value(hasItem(DEFAULT_NGAY_TAO.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllVanBansWithEagerRelationshipsIsEnabled() throws Exception {
        when(vanBanServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restVanBanMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(vanBanServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllVanBansWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(vanBanServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restVanBanMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(vanBanRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getVanBan() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get the vanBan
        restVanBanMockMvc
            .perform(get(ENTITY_API_URL_ID, vanBan.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(vanBan.getId().intValue()))
            .andExpect(jsonPath("$.trichYeu").value(DEFAULT_TRICH_YEU))
            .andExpect(jsonPath("$.soKyHieu").value(DEFAULT_SO_KY_HIEU))
            .andExpect(jsonPath("$.soVaoSo").value(DEFAULT_SO_VAO_SO))
            .andExpect(jsonPath("$.soDi").value(DEFAULT_SO_DI))
            .andExpect(jsonPath("$.loai").value(DEFAULT_LOAI.toString()))
            .andExpect(jsonPath("$.trangThai").value(DEFAULT_TRANG_THAI.toString()))
            .andExpect(jsonPath("$.coQuanGui").value(DEFAULT_CO_QUAN_GUI))
            .andExpect(jsonPath("$.noiNhan").value(DEFAULT_NOI_NHAN))
            .andExpect(jsonPath("$.ngayDen").value(DEFAULT_NGAY_DEN.toString()))
            .andExpect(jsonPath("$.ngayPhatHanh").value(DEFAULT_NGAY_PHAT_HANH.toString()))
            .andExpect(jsonPath("$.hanXuLy").value(DEFAULT_HAN_XU_LY.toString()))
            .andExpect(jsonPath("$.ngayTao").value(DEFAULT_NGAY_TAO.toString()));
    }

    @Test
    @Transactional
    void getVanBansByIdFiltering() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        Long id = vanBan.getId();

        defaultVanBanFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultVanBanFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultVanBanFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllVanBansByTrichYeuIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where trichYeu equals to
        defaultVanBanFiltering("trichYeu.equals=" + DEFAULT_TRICH_YEU, "trichYeu.equals=" + UPDATED_TRICH_YEU);
    }

    @Test
    @Transactional
    void getAllVanBansByTrichYeuIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where trichYeu in
        defaultVanBanFiltering("trichYeu.in=" + DEFAULT_TRICH_YEU + "," + UPDATED_TRICH_YEU, "trichYeu.in=" + UPDATED_TRICH_YEU);
    }

    @Test
    @Transactional
    void getAllVanBansByTrichYeuIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where trichYeu is not null
        defaultVanBanFiltering("trichYeu.specified=true", "trichYeu.specified=false");
    }

    @Test
    @Transactional
    void getAllVanBansByTrichYeuContainsSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where trichYeu contains
        defaultVanBanFiltering("trichYeu.contains=" + DEFAULT_TRICH_YEU, "trichYeu.contains=" + UPDATED_TRICH_YEU);
    }

    @Test
    @Transactional
    void getAllVanBansByTrichYeuNotContainsSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where trichYeu does not contain
        defaultVanBanFiltering("trichYeu.doesNotContain=" + UPDATED_TRICH_YEU, "trichYeu.doesNotContain=" + DEFAULT_TRICH_YEU);
    }

    @Test
    @Transactional
    void getAllVanBansBySoKyHieuIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where soKyHieu equals to
        defaultVanBanFiltering("soKyHieu.equals=" + DEFAULT_SO_KY_HIEU, "soKyHieu.equals=" + UPDATED_SO_KY_HIEU);
    }

    @Test
    @Transactional
    void getAllVanBansBySoKyHieuIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where soKyHieu in
        defaultVanBanFiltering("soKyHieu.in=" + DEFAULT_SO_KY_HIEU + "," + UPDATED_SO_KY_HIEU, "soKyHieu.in=" + UPDATED_SO_KY_HIEU);
    }

    @Test
    @Transactional
    void getAllVanBansBySoKyHieuIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where soKyHieu is not null
        defaultVanBanFiltering("soKyHieu.specified=true", "soKyHieu.specified=false");
    }

    @Test
    @Transactional
    void getAllVanBansBySoKyHieuContainsSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where soKyHieu contains
        defaultVanBanFiltering("soKyHieu.contains=" + DEFAULT_SO_KY_HIEU, "soKyHieu.contains=" + UPDATED_SO_KY_HIEU);
    }

    @Test
    @Transactional
    void getAllVanBansBySoKyHieuNotContainsSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where soKyHieu does not contain
        defaultVanBanFiltering("soKyHieu.doesNotContain=" + UPDATED_SO_KY_HIEU, "soKyHieu.doesNotContain=" + DEFAULT_SO_KY_HIEU);
    }

    @Test
    @Transactional
    void getAllVanBansBySoVaoSoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where soVaoSo equals to
        defaultVanBanFiltering("soVaoSo.equals=" + DEFAULT_SO_VAO_SO, "soVaoSo.equals=" + UPDATED_SO_VAO_SO);
    }

    @Test
    @Transactional
    void getAllVanBansBySoVaoSoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where soVaoSo in
        defaultVanBanFiltering("soVaoSo.in=" + DEFAULT_SO_VAO_SO + "," + UPDATED_SO_VAO_SO, "soVaoSo.in=" + UPDATED_SO_VAO_SO);
    }

    @Test
    @Transactional
    void getAllVanBansBySoVaoSoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where soVaoSo is not null
        defaultVanBanFiltering("soVaoSo.specified=true", "soVaoSo.specified=false");
    }

    @Test
    @Transactional
    void getAllVanBansBySoVaoSoIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where soVaoSo is greater than or equal to
        defaultVanBanFiltering("soVaoSo.greaterThanOrEqual=" + DEFAULT_SO_VAO_SO, "soVaoSo.greaterThanOrEqual=" + UPDATED_SO_VAO_SO);
    }

    @Test
    @Transactional
    void getAllVanBansBySoVaoSoIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where soVaoSo is less than or equal to
        defaultVanBanFiltering("soVaoSo.lessThanOrEqual=" + DEFAULT_SO_VAO_SO, "soVaoSo.lessThanOrEqual=" + SMALLER_SO_VAO_SO);
    }

    @Test
    @Transactional
    void getAllVanBansBySoVaoSoIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where soVaoSo is less than
        defaultVanBanFiltering("soVaoSo.lessThan=" + UPDATED_SO_VAO_SO, "soVaoSo.lessThan=" + DEFAULT_SO_VAO_SO);
    }

    @Test
    @Transactional
    void getAllVanBansBySoVaoSoIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where soVaoSo is greater than
        defaultVanBanFiltering("soVaoSo.greaterThan=" + SMALLER_SO_VAO_SO, "soVaoSo.greaterThan=" + DEFAULT_SO_VAO_SO);
    }

    @Test
    @Transactional
    void getAllVanBansBySoDiIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where soDi equals to
        defaultVanBanFiltering("soDi.equals=" + DEFAULT_SO_DI, "soDi.equals=" + UPDATED_SO_DI);
    }

    @Test
    @Transactional
    void getAllVanBansBySoDiIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where soDi in
        defaultVanBanFiltering("soDi.in=" + DEFAULT_SO_DI + "," + UPDATED_SO_DI, "soDi.in=" + UPDATED_SO_DI);
    }

    @Test
    @Transactional
    void getAllVanBansBySoDiIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where soDi is not null
        defaultVanBanFiltering("soDi.specified=true", "soDi.specified=false");
    }

    @Test
    @Transactional
    void getAllVanBansBySoDiIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where soDi is greater than or equal to
        defaultVanBanFiltering("soDi.greaterThanOrEqual=" + DEFAULT_SO_DI, "soDi.greaterThanOrEqual=" + UPDATED_SO_DI);
    }

    @Test
    @Transactional
    void getAllVanBansBySoDiIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where soDi is less than or equal to
        defaultVanBanFiltering("soDi.lessThanOrEqual=" + DEFAULT_SO_DI, "soDi.lessThanOrEqual=" + SMALLER_SO_DI);
    }

    @Test
    @Transactional
    void getAllVanBansBySoDiIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where soDi is less than
        defaultVanBanFiltering("soDi.lessThan=" + UPDATED_SO_DI, "soDi.lessThan=" + DEFAULT_SO_DI);
    }

    @Test
    @Transactional
    void getAllVanBansBySoDiIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where soDi is greater than
        defaultVanBanFiltering("soDi.greaterThan=" + SMALLER_SO_DI, "soDi.greaterThan=" + DEFAULT_SO_DI);
    }

    @Test
    @Transactional
    void getAllVanBansByLoaiIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where loai equals to
        defaultVanBanFiltering("loai.equals=" + DEFAULT_LOAI, "loai.equals=" + UPDATED_LOAI);
    }

    @Test
    @Transactional
    void getAllVanBansByLoaiIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where loai in
        defaultVanBanFiltering("loai.in=" + DEFAULT_LOAI + "," + UPDATED_LOAI, "loai.in=" + UPDATED_LOAI);
    }

    @Test
    @Transactional
    void getAllVanBansByLoaiIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where loai is not null
        defaultVanBanFiltering("loai.specified=true", "loai.specified=false");
    }

    @Test
    @Transactional
    void getAllVanBansByTrangThaiIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where trangThai equals to
        defaultVanBanFiltering("trangThai.equals=" + DEFAULT_TRANG_THAI, "trangThai.equals=" + UPDATED_TRANG_THAI);
    }

    @Test
    @Transactional
    void getAllVanBansByTrangThaiIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where trangThai in
        defaultVanBanFiltering("trangThai.in=" + DEFAULT_TRANG_THAI + "," + UPDATED_TRANG_THAI, "trangThai.in=" + UPDATED_TRANG_THAI);
    }

    @Test
    @Transactional
    void getAllVanBansByTrangThaiIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where trangThai is not null
        defaultVanBanFiltering("trangThai.specified=true", "trangThai.specified=false");
    }

    @Test
    @Transactional
    void getAllVanBansByCoQuanGuiIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where coQuanGui equals to
        defaultVanBanFiltering("coQuanGui.equals=" + DEFAULT_CO_QUAN_GUI, "coQuanGui.equals=" + UPDATED_CO_QUAN_GUI);
    }

    @Test
    @Transactional
    void getAllVanBansByCoQuanGuiIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where coQuanGui in
        defaultVanBanFiltering("coQuanGui.in=" + DEFAULT_CO_QUAN_GUI + "," + UPDATED_CO_QUAN_GUI, "coQuanGui.in=" + UPDATED_CO_QUAN_GUI);
    }

    @Test
    @Transactional
    void getAllVanBansByCoQuanGuiIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where coQuanGui is not null
        defaultVanBanFiltering("coQuanGui.specified=true", "coQuanGui.specified=false");
    }

    @Test
    @Transactional
    void getAllVanBansByCoQuanGuiContainsSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where coQuanGui contains
        defaultVanBanFiltering("coQuanGui.contains=" + DEFAULT_CO_QUAN_GUI, "coQuanGui.contains=" + UPDATED_CO_QUAN_GUI);
    }

    @Test
    @Transactional
    void getAllVanBansByCoQuanGuiNotContainsSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where coQuanGui does not contain
        defaultVanBanFiltering("coQuanGui.doesNotContain=" + UPDATED_CO_QUAN_GUI, "coQuanGui.doesNotContain=" + DEFAULT_CO_QUAN_GUI);
    }

    @Test
    @Transactional
    void getAllVanBansByNoiNhanIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where noiNhan equals to
        defaultVanBanFiltering("noiNhan.equals=" + DEFAULT_NOI_NHAN, "noiNhan.equals=" + UPDATED_NOI_NHAN);
    }

    @Test
    @Transactional
    void getAllVanBansByNoiNhanIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where noiNhan in
        defaultVanBanFiltering("noiNhan.in=" + DEFAULT_NOI_NHAN + "," + UPDATED_NOI_NHAN, "noiNhan.in=" + UPDATED_NOI_NHAN);
    }

    @Test
    @Transactional
    void getAllVanBansByNoiNhanIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where noiNhan is not null
        defaultVanBanFiltering("noiNhan.specified=true", "noiNhan.specified=false");
    }

    @Test
    @Transactional
    void getAllVanBansByNoiNhanContainsSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where noiNhan contains
        defaultVanBanFiltering("noiNhan.contains=" + DEFAULT_NOI_NHAN, "noiNhan.contains=" + UPDATED_NOI_NHAN);
    }

    @Test
    @Transactional
    void getAllVanBansByNoiNhanNotContainsSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where noiNhan does not contain
        defaultVanBanFiltering("noiNhan.doesNotContain=" + UPDATED_NOI_NHAN, "noiNhan.doesNotContain=" + DEFAULT_NOI_NHAN);
    }

    @Test
    @Transactional
    void getAllVanBansByNgayDenIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where ngayDen equals to
        defaultVanBanFiltering("ngayDen.equals=" + DEFAULT_NGAY_DEN, "ngayDen.equals=" + UPDATED_NGAY_DEN);
    }

    @Test
    @Transactional
    void getAllVanBansByNgayDenIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where ngayDen in
        defaultVanBanFiltering("ngayDen.in=" + DEFAULT_NGAY_DEN + "," + UPDATED_NGAY_DEN, "ngayDen.in=" + UPDATED_NGAY_DEN);
    }

    @Test
    @Transactional
    void getAllVanBansByNgayDenIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where ngayDen is not null
        defaultVanBanFiltering("ngayDen.specified=true", "ngayDen.specified=false");
    }

    @Test
    @Transactional
    void getAllVanBansByNgayDenIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where ngayDen is greater than or equal to
        defaultVanBanFiltering("ngayDen.greaterThanOrEqual=" + DEFAULT_NGAY_DEN, "ngayDen.greaterThanOrEqual=" + UPDATED_NGAY_DEN);
    }

    @Test
    @Transactional
    void getAllVanBansByNgayDenIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where ngayDen is less than or equal to
        defaultVanBanFiltering("ngayDen.lessThanOrEqual=" + DEFAULT_NGAY_DEN, "ngayDen.lessThanOrEqual=" + SMALLER_NGAY_DEN);
    }

    @Test
    @Transactional
    void getAllVanBansByNgayDenIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where ngayDen is less than
        defaultVanBanFiltering("ngayDen.lessThan=" + UPDATED_NGAY_DEN, "ngayDen.lessThan=" + DEFAULT_NGAY_DEN);
    }

    @Test
    @Transactional
    void getAllVanBansByNgayDenIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where ngayDen is greater than
        defaultVanBanFiltering("ngayDen.greaterThan=" + SMALLER_NGAY_DEN, "ngayDen.greaterThan=" + DEFAULT_NGAY_DEN);
    }

    @Test
    @Transactional
    void getAllVanBansByNgayPhatHanhIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where ngayPhatHanh equals to
        defaultVanBanFiltering("ngayPhatHanh.equals=" + DEFAULT_NGAY_PHAT_HANH, "ngayPhatHanh.equals=" + UPDATED_NGAY_PHAT_HANH);
    }

    @Test
    @Transactional
    void getAllVanBansByNgayPhatHanhIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where ngayPhatHanh in
        defaultVanBanFiltering(
            "ngayPhatHanh.in=" + DEFAULT_NGAY_PHAT_HANH + "," + UPDATED_NGAY_PHAT_HANH,
            "ngayPhatHanh.in=" + UPDATED_NGAY_PHAT_HANH
        );
    }

    @Test
    @Transactional
    void getAllVanBansByNgayPhatHanhIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where ngayPhatHanh is not null
        defaultVanBanFiltering("ngayPhatHanh.specified=true", "ngayPhatHanh.specified=false");
    }

    @Test
    @Transactional
    void getAllVanBansByNgayPhatHanhIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where ngayPhatHanh is greater than or equal to
        defaultVanBanFiltering(
            "ngayPhatHanh.greaterThanOrEqual=" + DEFAULT_NGAY_PHAT_HANH,
            "ngayPhatHanh.greaterThanOrEqual=" + UPDATED_NGAY_PHAT_HANH
        );
    }

    @Test
    @Transactional
    void getAllVanBansByNgayPhatHanhIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where ngayPhatHanh is less than or equal to
        defaultVanBanFiltering(
            "ngayPhatHanh.lessThanOrEqual=" + DEFAULT_NGAY_PHAT_HANH,
            "ngayPhatHanh.lessThanOrEqual=" + SMALLER_NGAY_PHAT_HANH
        );
    }

    @Test
    @Transactional
    void getAllVanBansByNgayPhatHanhIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where ngayPhatHanh is less than
        defaultVanBanFiltering("ngayPhatHanh.lessThan=" + UPDATED_NGAY_PHAT_HANH, "ngayPhatHanh.lessThan=" + DEFAULT_NGAY_PHAT_HANH);
    }

    @Test
    @Transactional
    void getAllVanBansByNgayPhatHanhIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where ngayPhatHanh is greater than
        defaultVanBanFiltering("ngayPhatHanh.greaterThan=" + SMALLER_NGAY_PHAT_HANH, "ngayPhatHanh.greaterThan=" + DEFAULT_NGAY_PHAT_HANH);
    }

    @Test
    @Transactional
    void getAllVanBansByHanXuLyIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where hanXuLy equals to
        defaultVanBanFiltering("hanXuLy.equals=" + DEFAULT_HAN_XU_LY, "hanXuLy.equals=" + UPDATED_HAN_XU_LY);
    }

    @Test
    @Transactional
    void getAllVanBansByHanXuLyIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where hanXuLy in
        defaultVanBanFiltering("hanXuLy.in=" + DEFAULT_HAN_XU_LY + "," + UPDATED_HAN_XU_LY, "hanXuLy.in=" + UPDATED_HAN_XU_LY);
    }

    @Test
    @Transactional
    void getAllVanBansByHanXuLyIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where hanXuLy is not null
        defaultVanBanFiltering("hanXuLy.specified=true", "hanXuLy.specified=false");
    }

    @Test
    @Transactional
    void getAllVanBansByHanXuLyIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where hanXuLy is greater than or equal to
        defaultVanBanFiltering("hanXuLy.greaterThanOrEqual=" + DEFAULT_HAN_XU_LY, "hanXuLy.greaterThanOrEqual=" + UPDATED_HAN_XU_LY);
    }

    @Test
    @Transactional
    void getAllVanBansByHanXuLyIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where hanXuLy is less than or equal to
        defaultVanBanFiltering("hanXuLy.lessThanOrEqual=" + DEFAULT_HAN_XU_LY, "hanXuLy.lessThanOrEqual=" + SMALLER_HAN_XU_LY);
    }

    @Test
    @Transactional
    void getAllVanBansByHanXuLyIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where hanXuLy is less than
        defaultVanBanFiltering("hanXuLy.lessThan=" + UPDATED_HAN_XU_LY, "hanXuLy.lessThan=" + DEFAULT_HAN_XU_LY);
    }

    @Test
    @Transactional
    void getAllVanBansByHanXuLyIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where hanXuLy is greater than
        defaultVanBanFiltering("hanXuLy.greaterThan=" + SMALLER_HAN_XU_LY, "hanXuLy.greaterThan=" + DEFAULT_HAN_XU_LY);
    }

    @Test
    @Transactional
    void getAllVanBansByNgayTaoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where ngayTao equals to
        defaultVanBanFiltering("ngayTao.equals=" + DEFAULT_NGAY_TAO, "ngayTao.equals=" + UPDATED_NGAY_TAO);
    }

    @Test
    @Transactional
    void getAllVanBansByNgayTaoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where ngayTao in
        defaultVanBanFiltering("ngayTao.in=" + DEFAULT_NGAY_TAO + "," + UPDATED_NGAY_TAO, "ngayTao.in=" + UPDATED_NGAY_TAO);
    }

    @Test
    @Transactional
    void getAllVanBansByNgayTaoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        // Get all the vanBanList where ngayTao is not null
        defaultVanBanFiltering("ngayTao.specified=true", "ngayTao.specified=false");
    }

    @Test
    @Transactional
    void getAllVanBansByNguoiTaoIsEqualToSomething() throws Exception {
        User nguoiTao;
        if (TestUtil.findAll(em, User.class).isEmpty()) {
            vanBanRepository.saveAndFlush(vanBan);
            nguoiTao = UserResourceIT.createEntity();
        } else {
            nguoiTao = TestUtil.findAll(em, User.class).getFirst();
        }
        em.persist(nguoiTao);
        em.flush();
        vanBan.setNguoiTao(nguoiTao);
        vanBanRepository.saveAndFlush(vanBan);
        Long nguoiTaoId = nguoiTao.getId();
        // Get all the vanBanList where nguoiTao equals to nguoiTaoId
        defaultVanBanShouldBeFound("nguoiTaoId.equals=" + nguoiTaoId);

        // Get all the vanBanList where nguoiTao equals to (nguoiTaoId + 1)
        defaultVanBanShouldNotBeFound("nguoiTaoId.equals=" + (nguoiTaoId + 1));
    }

    @Test
    @Transactional
    void getAllVanBansByNguoiPhuTrachIsEqualToSomething() throws Exception {
        User nguoiPhuTrach;
        if (TestUtil.findAll(em, User.class).isEmpty()) {
            vanBanRepository.saveAndFlush(vanBan);
            nguoiPhuTrach = UserResourceIT.createEntity();
        } else {
            nguoiPhuTrach = TestUtil.findAll(em, User.class).getFirst();
        }
        em.persist(nguoiPhuTrach);
        em.flush();
        vanBan.setNguoiPhuTrach(nguoiPhuTrach);
        vanBanRepository.saveAndFlush(vanBan);
        Long nguoiPhuTrachId = nguoiPhuTrach.getId();
        // Get all the vanBanList where nguoiPhuTrach equals to nguoiPhuTrachId
        defaultVanBanShouldBeFound("nguoiPhuTrachId.equals=" + nguoiPhuTrachId);

        // Get all the vanBanList where nguoiPhuTrach equals to (nguoiPhuTrachId + 1)
        defaultVanBanShouldNotBeFound("nguoiPhuTrachId.equals=" + (nguoiPhuTrachId + 1));
    }

    @Test
    @Transactional
    void getAllVanBansByVanBanDenDuocTraLoiIsEqualToSomething() throws Exception {
        VanBan vanBanDenDuocTraLoi;
        if (TestUtil.findAll(em, VanBan.class).isEmpty()) {
            vanBanRepository.saveAndFlush(vanBan);
            vanBanDenDuocTraLoi = VanBanResourceIT.createEntity(em);
        } else {
            vanBanDenDuocTraLoi = TestUtil.findAll(em, VanBan.class).getFirst();
        }
        em.persist(vanBanDenDuocTraLoi);
        em.flush();
        vanBan.setVanBanDenDuocTraLoi(vanBanDenDuocTraLoi);
        vanBanRepository.saveAndFlush(vanBan);
        Long vanBanDenDuocTraLoiId = vanBanDenDuocTraLoi.getId();
        // Get all the vanBanList where vanBanDenDuocTraLoi equals to vanBanDenDuocTraLoiId
        defaultVanBanShouldBeFound("vanBanDenDuocTraLoiId.equals=" + vanBanDenDuocTraLoiId);

        // Get all the vanBanList where vanBanDenDuocTraLoi equals to (vanBanDenDuocTraLoiId + 1)
        defaultVanBanShouldNotBeFound("vanBanDenDuocTraLoiId.equals=" + (vanBanDenDuocTraLoiId + 1));
    }

    private void defaultVanBanFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultVanBanShouldBeFound(shouldBeFound);
        defaultVanBanShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultVanBanShouldBeFound(String filter) throws Exception {
        restVanBanMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(vanBan.getId().intValue())))
            .andExpect(jsonPath("$.[*].trichYeu").value(hasItem(DEFAULT_TRICH_YEU)))
            .andExpect(jsonPath("$.[*].soKyHieu").value(hasItem(DEFAULT_SO_KY_HIEU)))
            .andExpect(jsonPath("$.[*].soVaoSo").value(hasItem(DEFAULT_SO_VAO_SO)))
            .andExpect(jsonPath("$.[*].soDi").value(hasItem(DEFAULT_SO_DI)))
            .andExpect(jsonPath("$.[*].loai").value(hasItem(DEFAULT_LOAI.toString())))
            .andExpect(jsonPath("$.[*].trangThai").value(hasItem(DEFAULT_TRANG_THAI.toString())))
            .andExpect(jsonPath("$.[*].coQuanGui").value(hasItem(DEFAULT_CO_QUAN_GUI)))
            .andExpect(jsonPath("$.[*].noiNhan").value(hasItem(DEFAULT_NOI_NHAN)))
            .andExpect(jsonPath("$.[*].ngayDen").value(hasItem(DEFAULT_NGAY_DEN.toString())))
            .andExpect(jsonPath("$.[*].ngayPhatHanh").value(hasItem(DEFAULT_NGAY_PHAT_HANH.toString())))
            .andExpect(jsonPath("$.[*].hanXuLy").value(hasItem(DEFAULT_HAN_XU_LY.toString())))
            .andExpect(jsonPath("$.[*].ngayTao").value(hasItem(DEFAULT_NGAY_TAO.toString())));

        // Check, that the count call also returns 1
        restVanBanMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultVanBanShouldNotBeFound(String filter) throws Exception {
        restVanBanMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restVanBanMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingVanBan() throws Exception {
        // Get the vanBan
        restVanBanMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingVanBan() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the vanBan
        VanBan updatedVanBan = vanBanRepository.findById(vanBan.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedVanBan are not directly saved in db
        em.detach(updatedVanBan);
        updatedVanBan
            .trichYeu(UPDATED_TRICH_YEU)
            .soKyHieu(UPDATED_SO_KY_HIEU)
            .soVaoSo(UPDATED_SO_VAO_SO)
            .soDi(UPDATED_SO_DI)
            .loai(UPDATED_LOAI)
            .trangThai(UPDATED_TRANG_THAI)
            .coQuanGui(UPDATED_CO_QUAN_GUI)
            .noiNhan(UPDATED_NOI_NHAN)
            .ngayDen(UPDATED_NGAY_DEN)
            .ngayPhatHanh(UPDATED_NGAY_PHAT_HANH)
            .hanXuLy(UPDATED_HAN_XU_LY)
            .ngayTao(UPDATED_NGAY_TAO);
        VanBanDTO vanBanDTO = vanBanMapper.toDto(updatedVanBan);

        restVanBanMockMvc
            .perform(
                put(ENTITY_API_URL_ID, vanBanDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(vanBanDTO))
            )
            .andExpect(status().isOk());

        // Validate the VanBan in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedVanBanToMatchAllProperties(updatedVanBan);
    }

    @Test
    @Transactional
    void putNonExistingVanBan() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        vanBan.setId(longCount.incrementAndGet());

        // Create the VanBan
        VanBanDTO vanBanDTO = vanBanMapper.toDto(vanBan);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restVanBanMockMvc
            .perform(
                put(ENTITY_API_URL_ID, vanBanDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(vanBanDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the VanBan in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchVanBan() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        vanBan.setId(longCount.incrementAndGet());

        // Create the VanBan
        VanBanDTO vanBanDTO = vanBanMapper.toDto(vanBan);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restVanBanMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(vanBanDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the VanBan in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamVanBan() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        vanBan.setId(longCount.incrementAndGet());

        // Create the VanBan
        VanBanDTO vanBanDTO = vanBanMapper.toDto(vanBan);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restVanBanMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(vanBanDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the VanBan in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateVanBanWithPatch() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the vanBan using partial update
        VanBan partialUpdatedVanBan = new VanBan();
        partialUpdatedVanBan.setId(vanBan.getId());

        partialUpdatedVanBan
            .soKyHieu(UPDATED_SO_KY_HIEU)
            .soVaoSo(UPDATED_SO_VAO_SO)
            .coQuanGui(UPDATED_CO_QUAN_GUI)
            .ngayDen(UPDATED_NGAY_DEN)
            .ngayTao(UPDATED_NGAY_TAO);

        restVanBanMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedVanBan.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedVanBan))
            )
            .andExpect(status().isOk());

        // Validate the VanBan in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertVanBanUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedVanBan, vanBan), getPersistedVanBan(vanBan));
    }

    @Test
    @Transactional
    void fullUpdateVanBanWithPatch() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the vanBan using partial update
        VanBan partialUpdatedVanBan = new VanBan();
        partialUpdatedVanBan.setId(vanBan.getId());

        partialUpdatedVanBan
            .trichYeu(UPDATED_TRICH_YEU)
            .soKyHieu(UPDATED_SO_KY_HIEU)
            .soVaoSo(UPDATED_SO_VAO_SO)
            .soDi(UPDATED_SO_DI)
            .loai(UPDATED_LOAI)
            .trangThai(UPDATED_TRANG_THAI)
            .coQuanGui(UPDATED_CO_QUAN_GUI)
            .noiNhan(UPDATED_NOI_NHAN)
            .ngayDen(UPDATED_NGAY_DEN)
            .ngayPhatHanh(UPDATED_NGAY_PHAT_HANH)
            .hanXuLy(UPDATED_HAN_XU_LY)
            .ngayTao(UPDATED_NGAY_TAO);

        restVanBanMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedVanBan.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedVanBan))
            )
            .andExpect(status().isOk());

        // Validate the VanBan in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertVanBanUpdatableFieldsEquals(partialUpdatedVanBan, getPersistedVanBan(partialUpdatedVanBan));
    }

    @Test
    @Transactional
    void patchNonExistingVanBan() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        vanBan.setId(longCount.incrementAndGet());

        // Create the VanBan
        VanBanDTO vanBanDTO = vanBanMapper.toDto(vanBan);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restVanBanMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, vanBanDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(vanBanDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the VanBan in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchVanBan() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        vanBan.setId(longCount.incrementAndGet());

        // Create the VanBan
        VanBanDTO vanBanDTO = vanBanMapper.toDto(vanBan);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restVanBanMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(vanBanDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the VanBan in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamVanBan() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        vanBan.setId(longCount.incrementAndGet());

        // Create the VanBan
        VanBanDTO vanBanDTO = vanBanMapper.toDto(vanBan);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restVanBanMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(vanBanDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the VanBan in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteVanBan() throws Exception {
        // Initialize the database
        insertedVanBan = vanBanRepository.saveAndFlush(vanBan);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the vanBan
        restVanBanMockMvc
            .perform(delete(ENTITY_API_URL_ID, vanBan.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return vanBanRepository.count();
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

    protected VanBan getPersistedVanBan(VanBan vanBan) {
        return vanBanRepository.findById(vanBan.getId()).orElseThrow();
    }

    protected void assertPersistedVanBanToMatchAllProperties(VanBan expectedVanBan) {
        assertVanBanAllPropertiesEquals(expectedVanBan, getPersistedVanBan(expectedVanBan));
    }

    protected void assertPersistedVanBanToMatchUpdatableProperties(VanBan expectedVanBan) {
        assertVanBanAllUpdatablePropertiesEquals(expectedVanBan, getPersistedVanBan(expectedVanBan));
    }
}
