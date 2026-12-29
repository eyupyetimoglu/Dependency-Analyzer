package com.eup.dependency_analyzer.service;

import com.eup.dependency_analyzer.client.OsvClient;
import com.eup.dependency_analyzer.dto.AnalyzeBatchRequest;
import com.eup.dependency_analyzer.dto.AnalyzeDependencyRequest;
import com.eup.dependency_analyzer.dto.AnalyzeDependencyResponse;
import com.eup.dependency_analyzer.dto.VulnerabilityResponse;
import com.eup.dependency_analyzer.dto.osv.OsvPackage;
import com.eup.dependency_analyzer.dto.osv.OsvQueryRequest;
import com.eup.dependency_analyzer.dto.osv.OsvQueryResponse;
import com.eup.dependency_analyzer.dto.osv.OsvVulnerability;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DependencyService {

    private final OsvClient osvClient;

    private final String sourceUrlHead = "https://osv.dev/vulnerability/";

    public DependencyService(OsvClient osvClient) {
        this.osvClient = osvClient;
    }

    public AnalyzeDependencyResponse  analyze(AnalyzeDependencyRequest request){

        String coordinates = String.join(":", request.getGroupId(),request.getArtifactId(),request.getVersion());
        String osvPackageCoordinates = String.join(":", request.getGroupId(),request.getArtifactId());
        OsvPackage osvPackage = new OsvPackage(osvPackageCoordinates,"Maven");
        OsvQueryRequest osvQueryRequest = new OsvQueryRequest(request.getVersion(),osvPackage);

        OsvQueryResponse osvQueryResponse = osvClient.query(osvQueryRequest);

        List<VulnerabilityResponse> vulnerabilityResponseList = new ArrayList<>();
        if(osvQueryResponse!=null){
            for(OsvVulnerability vulnerability : osvQueryResponse.getVulns()){
                vulnerabilityResponseList.add(toResponse(vulnerability));
            }
        }

        return new AnalyzeDependencyResponse(coordinates,vulnerabilityResponseList) ;
    }

    public List<AnalyzeDependencyResponse> analyzeBatch(AnalyzeBatchRequest analyzeBatchRequest){
        List<AnalyzeDependencyResponse> analyzeDependencyResponses = new ArrayList<>();
        for(AnalyzeDependencyRequest analyzeDependencyRequest : analyzeBatchRequest.getDependencies()){
            analyzeDependencyResponses.add(analyze(analyzeDependencyRequest));
        }
        return analyzeDependencyResponses;
    }

    private VulnerabilityResponse toResponse(OsvVulnerability osvVulnerability){
        VulnerabilityResponse response = new VulnerabilityResponse();

        response.setId(osvVulnerability.getId());
        response.setSummary(osvVulnerability.getSummary());
        response.setAliases(osvVulnerability.getAliases());
        response.setSourceUrl(sourceUrlHead + osvVulnerability.getId());

        return response;

    }
}
