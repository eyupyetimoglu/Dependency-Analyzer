package com.eup.dependency_analyzer.dto.osv;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OsvPackage {
    private String name;
    private String ecosystem;
}
