package com.astrobhartai.controller;

import com.astrobhartai.dto.HoroscopeResponse;
import com.astrobhartai.service.HoroscopeApiService;
import com.astrobhartai.service.KundaliPdfService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GenerateDocController {

	private final HoroscopeApiService horoscopeApiService;
	private final KundaliPdfService kundaliPdfService;
	
	public GenerateDocController(HoroscopeApiService horoscopeApiService, 
	                            KundaliPdfService kundaliPdfService) {
		this.horoscopeApiService = horoscopeApiService;
		this.kundaliPdfService = kundaliPdfService;
	}

	@GetMapping("/getData")
	public ResponseEntity<Object> getData() {
		return new ResponseEntity<>("hi", HttpStatus.OK);
	}
	
	@GetMapping("/generate-kundali-pdf")
	public ResponseEntity<byte[]> generateKundaliPdf(
			@RequestParam String date,
			@RequestParam String time,
			@RequestParam String latitude,
			@RequestParam String longitude,
			@RequestParam(defaultValue = "5.5") String tz,
			@RequestParam(defaultValue = "en") String lang) {
		
		try {
			// Call the horoscope API
			HoroscopeResponse response = horoscopeApiService.getPlanetDetails(
					date, time, latitude, longitude, tz, lang);
			
			// Generate PDF
			byte[] pdfBytes = kundaliPdfService.generateKundaliPdf(
					response, date, time, latitude, longitude);
			
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_PDF);
			headers.setContentDispositionFormData("attachment", "kundali.pdf");
			headers.setContentLength(pdfBytes.length);
			
			return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}
