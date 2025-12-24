package com.astrobhartai.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Panchang {
    private Double ayanamsa;
    
    @JsonProperty("ayanamsa_name")
    private String ayanamsaName;
    
    @JsonProperty("day_of_birth")
    private String dayOfBirth;
    
    @JsonProperty("day_lord")
    private String dayLord;
    
    @JsonProperty("hora_lord")
    private String horaLord;
    
    @JsonProperty("sunrise_at_birth")
    private String sunriseAtBirth;
    
    @JsonProperty("sunset_at_birth")
    private String sunsetAtBirth;
    
    private String karana;
    
    private String yoga;
    
    private String tithi;
}
