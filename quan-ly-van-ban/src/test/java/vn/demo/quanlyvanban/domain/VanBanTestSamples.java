package vn.demo.quanlyvanban.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class VanBanTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static VanBan getVanBanSample1() {
        return new VanBan()
            .id(1L)
            .trichYeu("trichYeu1")
            .soKyHieu("soKyHieu1")
            .soVaoSo(1)
            .soDi(1)
            .coQuanGui("coQuanGui1")
            .noiNhan("noiNhan1");
    }

    public static VanBan getVanBanSample2() {
        return new VanBan()
            .id(2L)
            .trichYeu("trichYeu2")
            .soKyHieu("soKyHieu2")
            .soVaoSo(2)
            .soDi(2)
            .coQuanGui("coQuanGui2")
            .noiNhan("noiNhan2");
    }

    public static VanBan getVanBanRandomSampleGenerator() {
        return new VanBan()
            .id(longCount.incrementAndGet())
            .trichYeu(UUID.randomUUID().toString())
            .soKyHieu(UUID.randomUUID().toString())
            .soVaoSo(intCount.incrementAndGet())
            .soDi(intCount.incrementAndGet())
            .coQuanGui(UUID.randomUUID().toString())
            .noiNhan(UUID.randomUUID().toString());
    }
}
