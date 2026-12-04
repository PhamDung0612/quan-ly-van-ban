package vn.demo.quanlyvanban.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static vn.demo.quanlyvanban.domain.TepDinhKemTestSamples.*;
import static vn.demo.quanlyvanban.domain.VanBanTestSamples.*;

import org.junit.jupiter.api.Test;
import vn.demo.quanlyvanban.web.rest.TestUtil;

class TepDinhKemTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TepDinhKem.class);
        TepDinhKem tepDinhKem1 = getTepDinhKemSample1();
        TepDinhKem tepDinhKem2 = new TepDinhKem();
        assertThat(tepDinhKem1).isNotEqualTo(tepDinhKem2);

        tepDinhKem2.setId(tepDinhKem1.getId());
        assertThat(tepDinhKem1).isEqualTo(tepDinhKem2);

        tepDinhKem2 = getTepDinhKemSample2();
        assertThat(tepDinhKem1).isNotEqualTo(tepDinhKem2);
    }

    @Test
    void vanBanTest() {
        TepDinhKem tepDinhKem = getTepDinhKemRandomSampleGenerator();
        VanBan vanBanBack = getVanBanRandomSampleGenerator();

        tepDinhKem.setVanBan(vanBanBack);
        assertThat(tepDinhKem.getVanBan()).isEqualTo(vanBanBack);

        tepDinhKem.vanBan(null);
        assertThat(tepDinhKem.getVanBan()).isNull();
    }
}
