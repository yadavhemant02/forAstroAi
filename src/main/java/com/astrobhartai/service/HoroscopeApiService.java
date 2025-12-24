package com.astrobhartai.service;

import com.astrobhartai.dto.HoroscopeResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class HoroscopeApiService {
    
    private final WebClient webClient;
    
    @Value("${horoscope.api.base-url:http://3.109.91.254:8010}")
    private String baseUrl;
    
    @Value("${horoscope.api.token:eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpZCI6IjY4ZjcxNTAxYmMyYTU4MzViYTc5YjU4OSIsInVzZXJJZCI6IlVTUl8xNzYxMDIzMjMzMTU3X2F0dm9jM2oiLCJlbWFpbCI6InVzZXJAZ21haWwuY29tIiwidXNlcm5hbWUiOiJ1c2VyMSIsInVzZXJUeXBlIjoiVVNFUiIsInJvbGUiOiJ1c2VyIiwicGhvbmUiOiI5ODc2NTQzMjEwIiwic2Vzc2lvbklkIjoiMzNlZTYyMTMtMjI4MC00YWJiLTgxMWEtNTQ5MWM0MGJmYjMyIiwiaWF0IjoxNzY2NTA3OTc3LCJleHAiOjE3NjY1NDYzNzd9.QodAaVp1P1X-OpwQPj35nW_7u_BaWSCXV5CfumTdAaQ}")
    private String apiToken;
    
    public HoroscopeApiService() {
        this.webClient = WebClient.builder()
                .baseUrl("http://3.109.91.254:8010")
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .defaultHeader(HttpHeaders.ACCEPT, "*/*")
                .build();
    }
    
    public HoroscopeResponse getPlanetDetails(String date, String time, String latitude, 
                                             String longitude, String tz, String lang) {
        Mono<HoroscopeResponse> response = webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/horoscope/planet-details")
                        .queryParam("date", date)
                        .queryParam("time", time)
                        .queryParam("latitude", latitude)
                        .queryParam("longitude", longitude)
                        .queryParam("tz", tz)
                        .queryParam("lang", lang)
                        .build())
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + apiToken)
                .retrieve()
                .bodyToMono(HoroscopeResponse.class);
        
        return response.block();
    }
}
