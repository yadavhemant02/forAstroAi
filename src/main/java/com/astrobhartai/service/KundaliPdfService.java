package com.astrobhartai.service;

import com.astrobhartai.dto.HoroscopeResponse;
import com.astrobhartai.dto.PlanetDetails;
import com.itextpdf.kernel.colors.DeviceRgb;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.borders.Border;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;

@Service
public class KundaliPdfService {
    
    public byte[] generateKundaliPdf(HoroscopeResponse horoscopeResponse, 
                                    String date, String time, 
                                    String latitude, String longitude) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(baos);
        PdfDocument pdf = new PdfDocument(writer);
        Document document = new Document(pdf);
        
        // Set page margins
        document.setMargins(30, 30, 30, 30);
        
        // Title
        Paragraph title = new Paragraph("KUNDALI (HOROSCOPE)")
                .setFontSize(24)
                .setBold()
                .setTextAlignment(TextAlignment.CENTER)
                .setMarginBottom(20);
        document.add(title);
        
        // Birth Details Section
        addBirthDetails(document, date, time, latitude, longitude, horoscopeResponse);
        
        // House Chart Section
        addHouseChart(document, horoscopeResponse);
        
        // Planet Details Section
        addPlanetDetails(document, horoscopeResponse);
        
        // Additional Information Section
        addAdditionalInfo(document, horoscopeResponse);
        
        document.close();
        return baos.toByteArray();
    }
    
    private void addBirthDetails(Document document, String date, String time, 
                                 String latitude, String longitude, 
                                 HoroscopeResponse response) {
        Paragraph sectionTitle = new Paragraph("Birth Details")
                .setFontSize(16)
                .setBold()
                .setMarginTop(10)
                .setMarginBottom(10);
        document.add(sectionTitle);
        
        Table table = new Table(UnitValue.createPercentArray(new float[]{1, 2}))
                .useAllAvailableWidth()
                .setMarginBottom(15);
        
        addTableRow(table, "Date of Birth:", date);
        addTableRow(table, "Time of Birth:", time);
        addTableRow(table, "Latitude:", latitude);
        addTableRow(table, "Longitude:", longitude);
        addTableRow(table, "Rasi:", response.getResponse().getRasi());
        addTableRow(table, "Nakshatra:", response.getResponse().getNakshatra());
        addTableRow(table, "Nakshatra Pada:", String.valueOf(response.getResponse().getNakshatraPada()));
        
        if (response.getResponse().getPanchang() != null) {
            addTableRow(table, "Day of Birth:", response.getResponse().getPanchang().getDayOfBirth());
            addTableRow(table, "Tithi:", response.getResponse().getPanchang().getTithi());
            addTableRow(table, "Yoga:", response.getResponse().getPanchang().getYoga());
            addTableRow(table, "Karana:", response.getResponse().getPanchang().getKarana());
        }
        
        document.add(table);
    }
    
    private void addHouseChart(Document document, HoroscopeResponse response) {
        Paragraph sectionTitle = new Paragraph("House Chart (Planet Positions)")
                .setFontSize(16)
                .setBold()
                .setMarginTop(10)
                .setMarginBottom(10);
        document.add(sectionTitle);
        
        // Create a 4x4 grid for 12 houses (North Indian style)
        Table houseTable = new Table(UnitValue.createPercentArray(new float[]{1, 1, 1, 1}))
                .useAllAvailableWidth()
                .setMarginBottom(15);
        
        // Initialize houses array (12 houses)
        List<List<String>> houses = new ArrayList<>();
        for (int i = 0; i < 12; i++) {
            houses.add(new ArrayList<>());
        }
        
        // Place planets in their houses
        placePlanetInHouse(houses, response.getResponse().getAscendant(), "As");
        placePlanetInHouse(houses, response.getResponse().getSun(), "Su");
        placePlanetInHouse(houses, response.getResponse().getMoon(), "Mo");
        placePlanetInHouse(houses, response.getResponse().getMars(), "Ma");
        placePlanetInHouse(houses, response.getResponse().getMercury(), "Me");
        placePlanetInHouse(houses, response.getResponse().getJupiter(), "Ju");
        placePlanetInHouse(houses, response.getResponse().getVenus(), "Ve");
        placePlanetInHouse(houses, response.getResponse().getSaturn(), "Sa");
        placePlanetInHouse(houses, response.getResponse().getRahu(), "Ra");
        placePlanetInHouse(houses, response.getResponse().getKetu(), "Ke");
        
        // North Indian style layout:
        // Row 1: [Empty] [House 9] [House 10] [House 11]
        // Row 2: [House 8] [Empty] [Empty] [House 12]
        // Row 3: [House 7] [Empty] [Empty] [House 1]
        // Row 4: [House 6] [House 5] [House 4] [House 3]
        // Row 5: [Empty] [House 2] [Empty] [Empty]
        
        // Row 1: Empty, House 9, House 10, House 11
        houseTable.addCell(new Cell().add(new Paragraph("")).setBorder(Border.NO_BORDER));
        addHouseCell(houseTable, houses, 9);
        addHouseCell(houseTable, houses, 10);
        addHouseCell(houseTable, houses, 11);
        
        // Row 2: House 8, Empty, Empty, House 12
        addHouseCell(houseTable, houses, 8);
        houseTable.addCell(new Cell().add(new Paragraph("")).setBorder(Border.NO_BORDER));
        houseTable.addCell(new Cell().add(new Paragraph("")).setBorder(Border.NO_BORDER));
        addHouseCell(houseTable, houses, 12);
        
        // Row 3: House 7, Empty, Empty, House 1
        addHouseCell(houseTable, houses, 7);
        houseTable.addCell(new Cell().add(new Paragraph("")).setBorder(Border.NO_BORDER));
        houseTable.addCell(new Cell().add(new Paragraph("")).setBorder(Border.NO_BORDER));
        addHouseCell(houseTable, houses, 1);
        
        // Row 4: House 6, House 5, House 4, House 3
        addHouseCell(houseTable, houses, 6);
        addHouseCell(houseTable, houses, 5);
        addHouseCell(houseTable, houses, 4);
        addHouseCell(houseTable, houses, 3);
        
        // Row 5: Empty, House 2, Empty, Empty
        houseTable.addCell(new Cell().add(new Paragraph("")).setBorder(Border.NO_BORDER));
        addHouseCell(houseTable, houses, 2);
        houseTable.addCell(new Cell().add(new Paragraph("")).setBorder(Border.NO_BORDER));
        houseTable.addCell(new Cell().add(new Paragraph("")).setBorder(Border.NO_BORDER));
        
        document.add(houseTable);
    }
    
    private void addHouseCell(Table table, List<List<String>> houses, int houseNum) {
        int houseIndex = houseNum - 1;
        Cell cell = new Cell()
                .add(new Paragraph("House " + houseNum)
                        .setBold()
                        .setFontSize(9))
                .setBorder(Border.NO_BORDER)
                .setBackgroundColor(new DeviceRgb(240, 240, 240))
                .setPadding(5)
                .setTextAlignment(TextAlignment.CENTER);
        
        if (!houses.get(houseIndex).isEmpty()) {
            for (String planet : houses.get(houseIndex)) {
                cell.add(new Paragraph(planet).setFontSize(8).setTextAlignment(TextAlignment.CENTER));
            }
        } else {
            cell.add(new Paragraph("-").setFontSize(8).setTextAlignment(TextAlignment.CENTER));
        }
        
        table.addCell(cell);
    }
    
    private void placePlanetInHouse(List<List<String>> houses, PlanetDetails planet, String symbol) {
        if (planet != null && planet.getHouse() != null && planet.getHouse() >= 1 && planet.getHouse() <= 12) {
            int houseIndex = planet.getHouse() - 1;
            houses.get(houseIndex).add(symbol + "(" + planet.getZodiac() + ")");
        }
    }
    
    
    private void addPlanetDetails(Document document, HoroscopeResponse response) {
        Paragraph sectionTitle = new Paragraph("Planet Details")
                .setFontSize(16)
                .setBold()
                .setMarginTop(10)
                .setMarginBottom(10);
        document.add(sectionTitle);
        
        Table table = new Table(UnitValue.createPercentArray(new float[]{1, 1, 1, 1, 1, 1}))
                .useAllAvailableWidth()
                .setMarginBottom(15);
        
        // Header row
        addHeaderCell(table, "Planet");
        addHeaderCell(table, "House");
        addHeaderCell(table, "Zodiac");
        addHeaderCell(table, "Nakshatra");
        addHeaderCell(table, "Degree");
        addHeaderCell(table, "Lord Status");
        
        // Planet rows
        addPlanetRow(table, response.getResponse().getSun(), "Sun");
        addPlanetRow(table, response.getResponse().getMoon(), "Moon");
        addPlanetRow(table, response.getResponse().getMars(), "Mars");
        addPlanetRow(table, response.getResponse().getMercury(), "Mercury");
        addPlanetRow(table, response.getResponse().getJupiter(), "Jupiter");
        addPlanetRow(table, response.getResponse().getVenus(), "Venus");
        addPlanetRow(table, response.getResponse().getSaturn(), "Saturn");
        addPlanetRow(table, response.getResponse().getRahu(), "Rahu");
        addPlanetRow(table, response.getResponse().getKetu(), "Ketu");
        addPlanetRow(table, response.getResponse().getAscendant(), "Ascendant");
        
        document.add(table);
    }
    
    private void addPlanetRow(Table table, PlanetDetails planet, String name) {
        if (planet != null) {
            table.addCell(new Cell().add(new Paragraph(name).setFontSize(9)));
            table.addCell(new Cell().add(new Paragraph(
                    planet.getHouse() != null ? String.valueOf(planet.getHouse()) : "-").setFontSize(9)));
            table.addCell(new Cell().add(new Paragraph(
                    planet.getZodiac() != null ? planet.getZodiac() : "-").setFontSize(9)));
            table.addCell(new Cell().add(new Paragraph(
                    planet.getNakshatra() != null ? planet.getNakshatra() : "-").setFontSize(9)));
            table.addCell(new Cell().add(new Paragraph(
                    planet.getLocalDegree() != null ? 
                    String.format("%.2f°", planet.getLocalDegree()) : "-").setFontSize(9)));
            table.addCell(new Cell().add(new Paragraph(
                    planet.getLordStatus() != null ? planet.getLordStatus() : "-").setFontSize(9)));
        }
    }
    
    private void addHeaderCell(Table table, String text) {
        Cell cell = new Cell()
                .add(new Paragraph(text).setBold().setFontSize(10))
                .setBackgroundColor(new DeviceRgb(200, 200, 200))
                .setPadding(5);
        table.addCell(cell);
    }
    
    private void addAdditionalInfo(Document document, HoroscopeResponse response) {
        Paragraph sectionTitle = new Paragraph("Additional Information")
                .setFontSize(16)
                .setBold()
                .setMarginTop(10)
                .setMarginBottom(10);
        document.add(sectionTitle);
        
        Table table = new Table(UnitValue.createPercentArray(new float[]{1, 2}))
                .useAllAvailableWidth()
                .setMarginBottom(15);
        
        if (response.getResponse().getLuckyGem() != null && !response.getResponse().getLuckyGem().isEmpty()) {
            addTableRow(table, "Lucky Gem:", String.join(", ", response.getResponse().getLuckyGem()));
        }
        
        if (response.getResponse().getLuckyNum() != null && !response.getResponse().getLuckyNum().isEmpty()) {
            addTableRow(table, "Lucky Numbers:", 
                    response.getResponse().getLuckyNum().stream()
                            .map(String::valueOf)
                            .reduce((a, b) -> a + ", " + b)
                            .orElse("-"));
        }
        
        if (response.getResponse().getLuckyColors() != null && !response.getResponse().getLuckyColors().isEmpty()) {
            addTableRow(table, "Lucky Colors:", String.join(", ", response.getResponse().getLuckyColors()));
        }
        
        if (response.getResponse().getLuckyLetters() != null && !response.getResponse().getLuckyLetters().isEmpty()) {
            addTableRow(table, "Lucky Letters:", String.join(", ", response.getResponse().getLuckyLetters()));
        }
        
        if (response.getResponse().getBirthDasa() != null) {
            addTableRow(table, "Birth Dasa:", response.getResponse().getBirthDasa());
        }
        
        if (response.getResponse().getCurrentDasa() != null) {
            addTableRow(table, "Current Dasa:", response.getResponse().getCurrentDasa());
        }
        
        if (response.getResponse().getBirthDasaTime() != null) {
            addTableRow(table, "Birth Dasa Time:", response.getResponse().getBirthDasaTime());
        }
        
        if (response.getResponse().getCurrentDasaTime() != null) {
            addTableRow(table, "Current Dasa Time:", response.getResponse().getCurrentDasaTime());
        }
        
        document.add(table);
    }
    
    private void addTableRow(Table table, String label, String value) {
        Cell labelCell = new Cell()
                .add(new Paragraph(label).setBold().setFontSize(10))
                .setPadding(5)
                .setBackgroundColor(new DeviceRgb(245, 245, 245));
        Cell valueCell = new Cell()
                .add(new Paragraph(value != null ? value : "-").setFontSize(10))
                .setPadding(5);
        table.addCell(labelCell);
        table.addCell(valueCell);
    }
}
