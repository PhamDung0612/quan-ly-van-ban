package vn.demo.quanlyvanban.service.mapper;

import static vn.demo.quanlyvanban.domain.TepDinhKemAsserts.*;
import static vn.demo.quanlyvanban.domain.TepDinhKemTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TepDinhKemMapperTest {

    private TepDinhKemMapper tepDinhKemMapper;

    @BeforeEach
    void setUp() {
        tepDinhKemMapper = new TepDinhKemMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getTepDinhKemSample1();
        var actual = tepDinhKemMapper.toEntity(tepDinhKemMapper.toDto(expected));
        assertTepDinhKemAllPropertiesEquals(expected, actual);
    }
}
