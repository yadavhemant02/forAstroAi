package com.astrobhartai.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.util.List;
import java.util.Map;

@Data
public class HoroscopeResponse {
    private Integer status;
    
    private ResponseData response;
    
    @JsonProperty("callsRemaining")
    private Integer callsRemaining;
    
    @Data
    public static class ResponseData {
        @JsonProperty("0")
        private PlanetDetails ascendant;
        
        @JsonProperty("1")
        private PlanetDetails sun;
        
        @JsonProperty("2")
        private PlanetDetails moon;
        
        @JsonProperty("3")
        private PlanetDetails mars;
        
        @JsonProperty("4")
        private PlanetDetails mercury;
        
        @JsonProperty("5")
        private PlanetDetails jupiter;
        
        @JsonProperty("6")
        private PlanetDetails venus;
        
        @JsonProperty("7")
        private PlanetDetails saturn;
        
        @JsonProperty("8")
        private PlanetDetails rahu;
        
        @JsonProperty("9")
        private PlanetDetails ketu;
        
        @JsonProperty("lucky_gem")
        private List<String> luckyGem;
        
        @JsonProperty("lucky_num")
        private List<Integer> luckyNum;
        
        @JsonProperty("lucky_colors")
        private List<String> luckyColors;
        
        @JsonProperty("lucky_letters")
        private List<String> luckyLetters;
        
        @JsonProperty("lucky_name_start")
        private List<String> luckyNameStart;
        
        private String rasi;
        
        private String nakshatra;
        
        @JsonProperty("nakshatra_pada")
        private Integer nakshatraPada;
        
        private Panchang panchang;
        
        @JsonProperty("ghatka_chakra")
        private GhatkaChakra ghatkaChakra;
        
        @JsonProperty("birth_dasa")
        private String birthDasa;
        
        @JsonProperty("current_dasa")
        private String currentDasa;
        
        @JsonProperty("birth_dasa_time")
        private String birthDasaTime;
        
        @JsonProperty("current_dasa_time")
        private String currentDasaTime;
    }
}
