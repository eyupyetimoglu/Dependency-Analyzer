package com.eup.dependency_analyzer.service;

import com.eup.dependency_analyzer.client.OsvClient;
import com.eup.dependency_analyzer.dto.*;
import com.eup.dependency_analyzer.dto.osv.OsvPackage;
import com.eup.dependency_analyzer.dto.osv.OsvQueryRequest;
import com.eup.dependency_analyzer.dto.osv.OsvQueryResponse;
import com.eup.dependency_analyzer.dto.osv.OsvVulnerability;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class DependencyService {

    private final OsvClient osvClient;

    private final String sourceUrlHead = "https://osv.dev/vulnerability/";

    public DependencyService(OsvClient osvClient) {
        this.osvClient = osvClient;
    }

    public AnalyzeDependencyResponse  analyze(AnalyzeDependencyRequest request){

        OsvPackage osvPackage = new OsvPackage(coordinates(request.getGroupId(),request.getArtifactId()),"Maven");
        OsvQueryRequest osvQueryRequest = new OsvQueryRequest(request.getVersion(),osvPackage);

        OsvQueryResponse osvQueryResponse = osvClient.query(osvQueryRequest);

        List<VulnerabilityResponse> vulnerabilityResponseList = new ArrayList<>();
        if(osvQueryResponse!=null){
            for(OsvVulnerability vulnerability : osvQueryResponse.getVulns()){
                vulnerabilityResponseList.add(toResponse(vulnerability));
            }
        }

        return new AnalyzeDependencyResponse(coordinates(request.getGroupId(),request.getArtifactId(),request.getVersion()),vulnerabilityResponseList) ;
    }

    public AnalyzeBatchResponse analyzeBatch(AnalyzeBatchRequest analyzeBatchRequest){
        AnalyzeBatchResponse analyzeBatchResponse= new AnalyzeBatchResponse();
        List<AnalyzeDependencyResponse> analyzeDependencyResponseList = new ArrayList<>();
        AnalyzeDependencyResponse analyzeDependencyResponse = new AnalyzeDependencyResponse();
        List<AnalyzeDependencyRequest> uniqueDependencies = removeDuplicates(analyzeBatchRequest.getDependencies());

        int dependenciesWithFinding = 0;
        int totalFindings=0;

        for(AnalyzeDependencyRequest analyzeDependencyRequest : uniqueDependencies){
            analyzeDependencyResponse = analyze(analyzeDependencyRequest);
            analyzeDependencyResponseList.add(analyzeDependencyResponse);

            if(!analyzeDependencyResponse.getVulnerabilities().isEmpty()){
                dependenciesWithFinding++;
            }

            totalFindings+=analyzeDependencyResponse.getVulnerabilities().size();

            analyzeBatchResponse.setDependenciesWithFinding(dependenciesWithFinding);
            analyzeBatchResponse.setTotalFindings(totalFindings);
            analyzeBatchResponse.setTotalDependencies(analyzeDependencyResponseList.size());
            analyzeBatchResponse.setResults(analyzeDependencyResponseList);
        }
        return analyzeBatchResponse;
    }

    private VulnerabilityResponse toResponse(OsvVulnerability osvVulnerability){
        VulnerabilityResponse response = new VulnerabilityResponse();

        response.setId(osvVulnerability.getId());
        response.setSummary(osvVulnerability.getSummary());
        response.setAliases(osvVulnerability.getAliases());
        response.setSourceUrl(sourceUrlHead + osvVulnerability.getId());

        return response;

    }

    private List<AnalyzeDependencyRequest> removeDuplicates(List<AnalyzeDependencyRequest> dependencies) {
        Set<String> processedCoordinates = new HashSet<>();
        List<AnalyzeDependencyRequest> uniqueDependencies = new ArrayList<>();

        for (AnalyzeDependencyRequest analyzeDependencyRequest : dependencies) {
            if (processedCoordinates.add((coordinates
                    (analyzeDependencyRequest.getGroupId()
                            , analyzeDependencyRequest.getArtifactId()
                            , analyzeDependencyRequest.getVersion())))) {

                uniqueDependencies.add(analyzeDependencyRequest);

            }
        }
        return uniqueDependencies;
    }

    private String coordinates(String groupId, String artifactId){
        return String.join(":",groupId,artifactId);
    }

    private String coordinates(String groupId, String artifactId, String version){
        return String.join(":", groupId,artifactId,version);
    }
}
