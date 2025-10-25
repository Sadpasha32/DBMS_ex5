package com.casandra.hw.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties("spring.cassandra")
public class CassandraProps {
    private String contactPoints;
    private Integer port;
    private String keyspaceName;
    private String localDatacenter;
    private String username;
    private String password;
}
