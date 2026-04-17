package com.learn.elasticsearch.config;

import org.jspecify.annotations.NullMarked;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.elasticsearch.client.ClientConfiguration;
import org.springframework.data.elasticsearch.client.elc.ElasticsearchConfiguration;
import org.springframework.data.elasticsearch.repository.config.EnableElasticsearchRepositories;

@NullMarked
@Configuration
@EnableElasticsearchRepositories(basePackages = "com.learn.elasticsearch.repository")
public class RegisterConfig extends ElasticsearchConfiguration {

    @Value("${register.elasticsearch.user}")
    private String username;

    @Value("${register.elasticsearch.password}")
    private String password;

    @Override
    public ClientConfiguration clientConfiguration() {
        return ClientConfiguration.builder()
                .connectedToLocalhost()
                .withBasicAuth(username, password)
                .build();
    }
}
