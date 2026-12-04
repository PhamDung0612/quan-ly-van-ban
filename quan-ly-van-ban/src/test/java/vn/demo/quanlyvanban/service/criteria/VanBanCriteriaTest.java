package vn.demo.quanlyvanban.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class VanBanCriteriaTest {

    @Test
    void newVanBanCriteriaHasAllFiltersNullTest() {
        var vanBanCriteria = new VanBanCriteria();
        assertThat(vanBanCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void vanBanCriteriaFluentMethodsCreatesFiltersTest() {
        var vanBanCriteria = new VanBanCriteria();

        setAllFilters(vanBanCriteria);

        assertThat(vanBanCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void vanBanCriteriaCopyCreatesNullFilterTest() {
        var vanBanCriteria = new VanBanCriteria();
        var copy = vanBanCriteria.copy();

        assertThat(vanBanCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(vanBanCriteria)
        );
    }

    @Test
    void vanBanCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var vanBanCriteria = new VanBanCriteria();
        setAllFilters(vanBanCriteria);

        var copy = vanBanCriteria.copy();

        assertThat(vanBanCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(vanBanCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var vanBanCriteria = new VanBanCriteria();

        assertThat(vanBanCriteria).hasToString("VanBanCriteria{}");
    }

    private static void setAllFilters(VanBanCriteria vanBanCriteria) {
        vanBanCriteria.id();
        vanBanCriteria.trichYeu();
        vanBanCriteria.soKyHieu();
        vanBanCriteria.soVaoSo();
        vanBanCriteria.soDi();
        vanBanCriteria.loai();
        vanBanCriteria.trangThai();
        vanBanCriteria.coQuanGui();
        vanBanCriteria.noiNhan();
        vanBanCriteria.ngayDen();
        vanBanCriteria.ngayPhatHanh();
        vanBanCriteria.hanXuLy();
        vanBanCriteria.ngayTao();
        vanBanCriteria.nguoiTaoId();
        vanBanCriteria.nguoiPhuTrachId();
        vanBanCriteria.vanBanDenDuocTraLoiId();
        vanBanCriteria.distinct();
    }

    private static Condition<VanBanCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getTrichYeu()) &&
                condition.apply(criteria.getSoKyHieu()) &&
                condition.apply(criteria.getSoVaoSo()) &&
                condition.apply(criteria.getSoDi()) &&
                condition.apply(criteria.getLoai()) &&
                condition.apply(criteria.getTrangThai()) &&
                condition.apply(criteria.getCoQuanGui()) &&
                condition.apply(criteria.getNoiNhan()) &&
                condition.apply(criteria.getNgayDen()) &&
                condition.apply(criteria.getNgayPhatHanh()) &&
                condition.apply(criteria.getHanXuLy()) &&
                condition.apply(criteria.getNgayTao()) &&
                condition.apply(criteria.getNguoiTaoId()) &&
                condition.apply(criteria.getNguoiPhuTrachId()) &&
                condition.apply(criteria.getVanBanDenDuocTraLoiId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<VanBanCriteria> copyFiltersAre(VanBanCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getTrichYeu(), copy.getTrichYeu()) &&
                condition.apply(criteria.getSoKyHieu(), copy.getSoKyHieu()) &&
                condition.apply(criteria.getSoVaoSo(), copy.getSoVaoSo()) &&
                condition.apply(criteria.getSoDi(), copy.getSoDi()) &&
                condition.apply(criteria.getLoai(), copy.getLoai()) &&
                condition.apply(criteria.getTrangThai(), copy.getTrangThai()) &&
                condition.apply(criteria.getCoQuanGui(), copy.getCoQuanGui()) &&
                condition.apply(criteria.getNoiNhan(), copy.getNoiNhan()) &&
                condition.apply(criteria.getNgayDen(), copy.getNgayDen()) &&
                condition.apply(criteria.getNgayPhatHanh(), copy.getNgayPhatHanh()) &&
                condition.apply(criteria.getHanXuLy(), copy.getHanXuLy()) &&
                condition.apply(criteria.getNgayTao(), copy.getNgayTao()) &&
                condition.apply(criteria.getNguoiTaoId(), copy.getNguoiTaoId()) &&
                condition.apply(criteria.getNguoiPhuTrachId(), copy.getNguoiPhuTrachId()) &&
                condition.apply(criteria.getVanBanDenDuocTraLoiId(), copy.getVanBanDenDuocTraLoiId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
