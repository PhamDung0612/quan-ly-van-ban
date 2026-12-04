package vn.demo.quanlyvanban.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static vn.demo.quanlyvanban.domain.VanBanTestSamples.*;
import static vn.demo.quanlyvanban.domain.VanBanTestSamples.*;

import org.junit.jupiter.api.Test;
import vn.demo.quanlyvanban.web.rest.TestUtil;

class VanBanTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(VanBan.class);
        VanBan vanBan1 = getVanBanSample1();
        VanBan vanBan2 = new VanBan();
        assertThat(vanBan1).isNotEqualTo(vanBan2);

        vanBan2.setId(vanBan1.getId());
        assertThat(vanBan1).isEqualTo(vanBan2);

        vanBan2 = getVanBanSample2();
        assertThat(vanBan1).isNotEqualTo(vanBan2);
    }

    @Test
    void vanBanDenDuocTraLoiTest() {
        VanBan vanBan = getVanBanRandomSampleGenerator();
        VanBan vanBanBack = getVanBanRandomSampleGenerator();

        vanBan.setVanBanDenDuocTraLoi(vanBanBack);
        assertThat(vanBan.getVanBanDenDuocTraLoi()).isEqualTo(vanBanBack);

        vanBan.vanBanDenDuocTraLoi(null);
        assertThat(vanBan.getVanBanDenDuocTraLoi()).isNull();
    }
}
