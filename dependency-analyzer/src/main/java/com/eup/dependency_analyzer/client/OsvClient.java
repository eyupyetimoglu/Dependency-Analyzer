package com.eup.dependency_analyzer.client;

import com.eup.dependency_analyzer.common.exception.OsvServiceException;
import com.eup.dependency_analyzer.dto.osv.OsvQueryRequest;
import com.eup.dependency_analyzer.dto.osv.OsvQueryResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Component
public class OsvClient {

    private final RestClient restClient;

    public OsvClient (@Value("${osv.base-url}") String baseUrl){
        this.restClient= RestClient.builder().baseUrl(baseUrl).build();
    }

    public OsvQueryResponse query(OsvQueryRequest request){
        try {
            return restClient.post()
                    .uri("/v1/query")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(request)
                    .retrieve().body(OsvQueryResponse.class);
        }catch (RestClientException ex){
            throw new OsvServiceException("Vulnerability service request failed",ex);
        }
    }
}
