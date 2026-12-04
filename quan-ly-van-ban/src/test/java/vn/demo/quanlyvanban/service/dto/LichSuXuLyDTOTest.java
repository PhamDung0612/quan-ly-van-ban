package vn.demo.quanlyvanban.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import vn.demo.quanlyvanban.web.rest.TestUtil;

class LichSuXuLyDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(LichSuXuLyDTO.class);
        LichSuXuLyDTO lichSuXuLyDTO1 = new LichSuXuLyDTO();
        lichSuXuLyDTO1.setId(1L);
        LichSuXuLyDTO lichSuXuLyDTO2 = new LichSuXuLyDTO();
        assertThat(lichSuXuLyDTO1).isNotEqualTo(lichSuXuLyDTO2);
        lichSuXuLyDTO2.setId(lichSuXuLyDTO1.getId());
        assertThat(lichSuXuLyDTO1).isEqualTo(lichSuXuLyDTO2);
        lichSuXuLyDTO2.setId(2L);
        assertThat(lichSuXuLyDTO1).isNotEqualTo(lichSuXuLyDTO2);
        lichSuXuLyDTO1.setId(null);
        assertThat(lichSuXuLyDTO1).isNotEqualTo(lichSuXuLyDTO2);
    }
}
