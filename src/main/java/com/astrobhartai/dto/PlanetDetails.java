package com.astrobhartai.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class PlanetDetails {
    private String name;
    
    @JsonProperty("full_name")
    private String fullName;
    
    @JsonProperty("local_degree")
    private Double localDegree;
    
    @JsonProperty("global_degree")
    private Double globalDegree;
    
    @JsonProperty("progress_in_percentage")
    private Double progressInPercentage;
    
    @JsonProperty("rasi_no")
    private Integer rasiNo;
    
    private String zodiac;
    
    private Integer house;
    
    private String nakshatra;
    
    @JsonProperty("nakshatra_lord")
    private String nakshatraLord;
    
    @JsonProperty("nakshatra_pada")
    private Integer nakshatraPada;
    
    @JsonProperty("nakshatra_no")
    private Integer nakshatraNo;
    
    @JsonProperty("zodiac_lord")
    private String zodiacLord;
    
    @JsonProperty("is_planet_set")
    private Boolean isPlanetSet;
    
    @JsonProperty("basic_avastha")
    private String basicAvastha;
    
    @JsonProperty("lord_status")
    private String lordStatus;
    
    @JsonProperty("is_combust")
    private Object isCombust;
}
