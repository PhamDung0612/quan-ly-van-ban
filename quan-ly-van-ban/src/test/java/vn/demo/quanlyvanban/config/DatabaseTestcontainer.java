package vn.demo.quanlyvanban.config;

import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.containers.MSSQLServerContainer;
import org.testcontainers.containers.output.Slf4jLogConsumer;

@TestConfiguration(proxyBeanMethods = false)
public class DatabaseTestcontainer {

    private static final MSSQLServerContainer<?> DATABASE_CONTAINER = (MSSQLServerContainer) new MSSQLServerContainer<>(
        "mcr.microsoft.com/mssql/server:2019-CU16-GDR1-ubuntu-20.04"
    )
        .withDatabaseName("quanLyVanBan")
        // You are required to accept EULA license for SQL server containers
        // Refer to https://java.testcontainers.org/modules/databases/mssqlserver/
        //.acceptLicense()
        .withLogConsumer(new Slf4jLogConsumer(LoggerFactory.getLogger(DatabaseTestcontainer.class)))
        .withReuse(true);

    @Bean
    @ServiceConnection
    MSSQLServerContainer<?> databaseContainer() {
        return DATABASE_CONTAINER;
    }
}
