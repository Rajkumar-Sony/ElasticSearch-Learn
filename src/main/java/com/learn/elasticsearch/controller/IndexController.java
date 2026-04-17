package com.learn.elasticsearch.controller;

import com.learn.elasticsearch.service.IndexService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/index")
public class IndexController {

    private final IndexService indexService;

    public IndexController(IndexService indexService) {
        this.indexService = indexService;
    }

    @RequestMapping
    public void createIndices() {
        indexService.createIndices();
    }
}
