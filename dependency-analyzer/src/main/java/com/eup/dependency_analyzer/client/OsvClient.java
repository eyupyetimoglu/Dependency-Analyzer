package com.eup.dependency_analyzer.client;

import com.eup.dependency_analyzer.common.exception.OsvServiceException;
import com.eup.dependency_analyzer.dto.osv.OsvQueryRequest;
import com.eup.dependency_analyzer.dto.osv.OsvQueryResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.net.http.HttpClient;
import java.time.Duration;

@Component
public class OsvClient {

    private final RestClient restClient;

    public OsvClient (@Value("${osv.base-url}") String baseUrl, @Value("${osv.connect-timeout}") int connectTimeout, @Value("${osv.read-timeout}") int readTimeout){
        HttpClient httpClient = HttpClient.newBuilder().connectTimeout(Duration.ofMillis(connectTimeout)).build();
        JdkClientHttpRequestFactory requestFactory = new JdkClientHttpRequestFactory(httpClient);
        requestFactory.setReadTimeout(Duration.ofMillis(readTimeout));

        this.restClient= RestClient.builder().requestFactory(requestFactory).baseUrl(baseUrl).build();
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
