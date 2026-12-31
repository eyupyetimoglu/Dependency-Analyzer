package com.eup.dependency_analyzer.service;

import com.eup.dependency_analyzer.dto.AnalyzeBatchRequest;
import org.springframework.stereotype.Service;
import tools.jackson.databind.json.JsonMapper;

@Service
public class ImportDependencyService {

    private final JsonMapper jsonMapper;

    public ImportDependencyService(JsonMapper jsonMapper) {
        this.jsonMapper = jsonMapper;
    }

    public AnalyzeBatchRequest parseDependencies(String json){
        return jsonMapper.readValue(json, AnalyzeBatchRequest.class);
    }
}
