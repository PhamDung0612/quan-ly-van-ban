package vn.demo.quanlyvanban;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.boot.test.context.SpringBootTest;
import vn.demo.quanlyvanban.config.AsyncSyncConfiguration;
import vn.demo.quanlyvanban.config.DatabaseTestcontainer;

/**
 * Base composite annotation for integration tests.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@SpringBootTest(
    classes = {
        QuanLyVanBanApp.class,
        AsyncSyncConfiguration.class,
        vn.demo.quanlyvanban.config.JacksonHibernateConfiguration.class,
        DatabaseTestcontainer.class,
    }
)
public @interface IntegrationTest {}
