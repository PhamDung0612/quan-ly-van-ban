package vn.demo.quanlyvanban.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import vn.demo.quanlyvanban.web.rest.TestUtil;

class TepDinhKemDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(TepDinhKemDTO.class);
        TepDinhKemDTO tepDinhKemDTO1 = new TepDinhKemDTO();
        tepDinhKemDTO1.setId(1L);
        TepDinhKemDTO tepDinhKemDTO2 = new TepDinhKemDTO();
        assertThat(tepDinhKemDTO1).isNotEqualTo(tepDinhKemDTO2);
        tepDinhKemDTO2.setId(tepDinhKemDTO1.getId());
        assertThat(tepDinhKemDTO1).isEqualTo(tepDinhKemDTO2);
        tepDinhKemDTO2.setId(2L);
        assertThat(tepDinhKemDTO1).isNotEqualTo(tepDinhKemDTO2);
        tepDinhKemDTO1.setId(null);
        assertThat(tepDinhKemDTO1).isNotEqualTo(tepDinhKemDTO2);
    }
}
