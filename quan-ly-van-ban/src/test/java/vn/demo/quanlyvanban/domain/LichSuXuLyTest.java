package vn.demo.quanlyvanban.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static vn.demo.quanlyvanban.domain.LichSuXuLyTestSamples.*;
import static vn.demo.quanlyvanban.domain.VanBanTestSamples.*;

import org.junit.jupiter.api.Test;
import vn.demo.quanlyvanban.web.rest.TestUtil;

class LichSuXuLyTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(LichSuXuLy.class);
        LichSuXuLy lichSuXuLy1 = getLichSuXuLySample1();
        LichSuXuLy lichSuXuLy2 = new LichSuXuLy();
        assertThat(lichSuXuLy1).isNotEqualTo(lichSuXuLy2);

        lichSuXuLy2.setId(lichSuXuLy1.getId());
        assertThat(lichSuXuLy1).isEqualTo(lichSuXuLy2);

        lichSuXuLy2 = getLichSuXuLySample2();
        assertThat(lichSuXuLy1).isNotEqualTo(lichSuXuLy2);
    }

    @Test
    void vanBanTest() {
        LichSuXuLy lichSuXuLy = getLichSuXuLyRandomSampleGenerator();
        VanBan vanBanBack = getVanBanRandomSampleGenerator();

        lichSuXuLy.setVanBan(vanBanBack);
        assertThat(lichSuXuLy.getVanBan()).isEqualTo(vanBanBack);

        lichSuXuLy.vanBan(null);
        assertThat(lichSuXuLy.getVanBan()).isNull();
    }
}
