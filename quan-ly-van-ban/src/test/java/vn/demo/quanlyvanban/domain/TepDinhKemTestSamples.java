package vn.demo.quanlyvanban.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class TepDinhKemTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static TepDinhKem getTepDinhKemSample1() {
        return new TepDinhKem().id(1L).tenTep("tenTep1").duongDan("duongDan1");
    }

    public static TepDinhKem getTepDinhKemSample2() {
        return new TepDinhKem().id(2L).tenTep("tenTep2").duongDan("duongDan2");
    }

    public static TepDinhKem getTepDinhKemRandomSampleGenerator() {
        return new TepDinhKem().id(longCount.incrementAndGet()).tenTep(UUID.randomUUID().toString()).duongDan(UUID.randomUUID().toString());
    }
}
