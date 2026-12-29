package com.eup.dependency_analyzer.dto.osv;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OsvQueryRequest {
    private String version;
    @JsonProperty("package")
    private OsvPackage packageInfo;
}
