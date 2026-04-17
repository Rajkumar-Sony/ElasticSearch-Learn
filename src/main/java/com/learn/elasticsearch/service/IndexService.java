package com.learn.elasticsearch.service;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.transport.endpoints.BooleanResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider;
import org.springframework.core.type.filter.AnnotationTypeFilter;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Objects;
import java.util.Set;

@Service
public class IndexService {

    private static final Logger LOG = LoggerFactory.getLogger(IndexService.class);

    private final ElasticsearchClient elasticsearchClient;

    public IndexService(ElasticsearchClient elasticsearchClient) {
        this.elasticsearchClient = elasticsearchClient;
    }

    public void createIndices() {
        final List<IndexInfo> indexInfos = getIndexInfomation();
        if (CollectionUtils.isEmpty(indexInfos)) {
            LOG.warn("No index information found.");
        }

        for (IndexInfo indexInfo : indexInfos) {
            delete(indexInfo);
            create(indexInfo);
        }
    }

    private void delete(IndexInfo indexInfo) {
        try {
            final BooleanResponse existsResponse = elasticsearchClient.indices().exists(e -> e.index(indexInfo.indexName()));
            if (!existsResponse.value()) {
                LOG.info("Index does not exist: {}", indexInfo.indexName());
                return;
            }

            elasticsearchClient.indices().delete(d -> d.index(indexInfo.indexName()));
            LOG.info("Deleted index: {}", indexInfo.indexName());
        } catch (Exception e) {
            LOG.error("Failed to delete index: {}", indexInfo.indexName(), e);
        }
    }

    private void create(IndexInfo indexInfo) {
        try {
            elasticsearchClient.indices().create(c -> c.index(indexInfo.indexName()));
            LOG.info("Created index: {}", indexInfo.indexName());
        } catch (Exception e) {
            LOG.error("Failed to create index: {}", indexInfo.indexName(), e);
        }
    }

    private List<IndexInfo> getIndexInfomation() {
        final var scanner = new ClassPathScanningCandidateComponentProvider(false);
        scanner.addExcludeFilter(new AnnotationTypeFilter(Document.class));

        final Set<BeanDefinition> beanDefinitions = scanner.findCandidateComponents("com.learn.elasticsearch");


        return beanDefinitions.stream()
                .map(IndexService::getIndexName)
                .filter(Objects::nonNull)
                .map(IndexInfo::new)
                .toList();
    }

    private static String getIndexName(BeanDefinition beanDefinition) {
        try {
            final Class<?> documentClass = Class.forName(beanDefinition.getBeanClassName());

            final Document annotation = documentClass.getAnnotation(Document.class);
            return annotation.indexName();
        } catch (ClassNotFoundException e) {
            LOG.error("Class not found: {}", e.getException(), e);
            return null;
        }
    }

    public record IndexInfo(String indexName) {}

}
