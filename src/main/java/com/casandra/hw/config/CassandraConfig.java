package com.casandra.hw.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.cassandra.config.AbstractCassandraConfiguration;
import org.springframework.data.cassandra.config.SchemaAction;
import org.springframework.data.cassandra.config.SessionBuilderConfigurer;
import org.springframework.data.cassandra.core.cql.keyspace.CreateKeyspaceSpecification;
import org.springframework.data.cassandra.core.cql.keyspace.KeyspaceOption;
import org.springframework.data.cassandra.repository.config.EnableCassandraRepositories;

import java.util.*;

@Configuration
@EnableCassandraRepositories(basePackages = "com.casandra.hw.repository")
public class CassandraConfig extends AbstractCassandraConfiguration {

    @Autowired
    private CassandraProps cassandraProps;

    @Override
    protected String getKeyspaceName() {
        return cassandraProps.getKeyspaceName();
    }

    @Override
    protected String getContactPoints() {
        return cassandraProps.getContactPoints();
    }

    @Override
    protected int getPort() {
        return cassandraProps.getPort();
    }

    @Override
    protected String getLocalDataCenter() {
        return cassandraProps.getLocalDatacenter();
    }

    @Override
    public SchemaAction getSchemaAction() {
        return SchemaAction.CREATE_IF_NOT_EXISTS;
    }

    @Override
    public String[] getEntityBasePackages() {
        return new String[]{"com.casandra.hw.models"};
    }

    @Override
    protected List<CreateKeyspaceSpecification> getKeyspaceCreations() {
        return Collections.singletonList(
                CreateKeyspaceSpecification.createKeyspace(getKeyspaceName())
                        .ifNotExists()
                        .with(KeyspaceOption.DURABLE_WRITES, true)
                        .withSimpleReplication(1)
        );
    }

    @Override
    protected SessionBuilderConfigurer getSessionBuilderConfigurer() {
        return sessionBuilder -> sessionBuilder
                .withAuthCredentials(cassandraProps.getUsername(), cassandraProps.getPassword());
    }
}
