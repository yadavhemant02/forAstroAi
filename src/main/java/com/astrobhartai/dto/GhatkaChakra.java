package com.astrobhartai.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.util.List;

@Data
public class GhatkaChakra {
    private String rasi;
    
    private List<String> tithi;
    
    private String day;
    
    private String nakshatra;
    
    private String tatva;
    
    private String lord;
    
    @JsonProperty("same_sex_lagna")
    private String sameSexLagna;
    
    @JsonProperty("opposite_sex_lagna")
    private String oppositeSexLagna;
}
