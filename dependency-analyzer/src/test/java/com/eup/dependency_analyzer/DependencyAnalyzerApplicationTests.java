package com.eup.dependency_analyzer;

import com.eup.dependency_analyzer.client.OsvClient;
import com.eup.dependency_analyzer.dto.AnalyzeDependencyRequest;
import com.eup.dependency_analyzer.dto.AnalyzeDependencyResponse;
import com.eup.dependency_analyzer.dto.VulnerabilityResponse;
import com.eup.dependency_analyzer.dto.osv.OsvQueryRequest;
import com.eup.dependency_analyzer.dto.osv.OsvQueryResponse;
import com.eup.dependency_analyzer.dto.osv.OsvVulnerability;
import com.eup.dependency_analyzer.service.DependencyService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockPageContext;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
class DependencyAnalyzerApplicationTests{

	@Mock
	private OsvClient osvClient;
	@InjectMocks
	private DependencyService dependencyService;

	@Test
	void contextLoads() {
	}

	@Test
	public void analyzeDependencyRequest(OsvQueryRequest osvQueryRequest){
		AnalyzeDependencyRequest analyzeDependencyRequest = new AnalyzeDependencyRequest("1","2","3.0");
		OsvVulnerability osvVulnerability = new OsvVulnerability("1","Summary", Collections.singletonList("Aliases"));
		

	}

}
