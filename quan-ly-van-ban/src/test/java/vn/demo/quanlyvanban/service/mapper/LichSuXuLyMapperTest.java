package vn.demo.quanlyvanban.service.mapper;

import static vn.demo.quanlyvanban.domain.LichSuXuLyAsserts.*;
import static vn.demo.quanlyvanban.domain.LichSuXuLyTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LichSuXuLyMapperTest {

    private LichSuXuLyMapper lichSuXuLyMapper;

    @BeforeEach
    void setUp() {
        lichSuXuLyMapper = new LichSuXuLyMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getLichSuXuLySample1();
        var actual = lichSuXuLyMapper.toEntity(lichSuXuLyMapper.toDto(expected));
        assertLichSuXuLyAllPropertiesEquals(expected, actual);
    }
}
