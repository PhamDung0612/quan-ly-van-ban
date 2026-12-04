package vn.demo.quanlyvanban.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class LichSuXuLyTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static LichSuXuLy getLichSuXuLySample1() {
        return new LichSuXuLy().id(1L).ghiChu("ghiChu1");
    }

    public static LichSuXuLy getLichSuXuLySample2() {
        return new LichSuXuLy().id(2L).ghiChu("ghiChu2");
    }

    public static LichSuXuLy getLichSuXuLyRandomSampleGenerator() {
        return new LichSuXuLy().id(longCount.incrementAndGet()).ghiChu(UUID.randomUUID().toString());
    }
}
