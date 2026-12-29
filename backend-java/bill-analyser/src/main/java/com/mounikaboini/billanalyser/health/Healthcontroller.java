package com.mounikaboini.billanalyser.health;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/bill/health")
public class Healthcontroller {
    @Value("${bill.analyser.git.url}")
    private String gitUrl;

    @Value("${app.version}")
    private String version;

    @Value("${app.name}")
    private String appName;

    private final DataSource datasource;

    public Healthcontroller(DataSource datasource) {
        this.datasource = datasource;
    }

    @GetMapping
    public HealthResponseDto chechHealth() {
        String dbStatus = checkDBHealth();
        Map<HealthAPIEnum,String> depndencyMap =Map.of(HealthAPIEnum.DB,dbStatus);
        HealthAPIEnum status = dbStatus.equalsIgnoreCase(HealthAPIEnum.UP.toString())?HealthAPIEnum.HEALTHY:HealthAPIEnum.UNHEALTHY;
        return new HealthResponseDto(gitUrl,appName,status,version, depndencyMap);
    }

    private String checkDBHealth() {
        try (Connection con = datasource.getConnection()) {
            return "UP";
        } catch (SQLException e) {
            return "DOWN";
        }
    }
}
