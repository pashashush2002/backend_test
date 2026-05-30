package com.example.backend;

import org.junit.jupiter.api.Test;
import io.qameta.allure.Description;

import java.util.ArrayList;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class ApiTests {
    private static final String BASE_URL = "http://localhost:8080/api";
    String constellationName = "testConstellation";
    String satelliteName = "testSatellite";
    ArrayList<SatelliteParam> satellites = new ArrayList<>();
    {satellites.add(new ImagingSatelliteParam(satelliteName, 0.5, 1));}
    private final AddSatelliteRequest addSatelliteRequest = new AddSatelliteRequest(
        constellationName,
            satellites
    );
    private final MissionRequest missionRequest = new MissionRequest(constellationName, null, true);

    @Test
    @Description("Тестирование GET эндпоинта /override")
    public void testGetEndpoint() {
        given()
                .baseUri(BASE_URL)
                .contentType("plain/text")
                .when()
                .get("/overview")
                .then()
                .statusCode(200)
                .extract().response();
    }

    @Test
    @Description("Тестирование POST эндпоинта /add-satellites, POST эндпоинта /mission и DELETE эндпоита /constellations/{constellation_name}/satellites/{satellite_name}")
    public void testOthersEndpoints() {
        given()
                .baseUri(BASE_URL)
                .contentType("application/json")
                .body(addSatelliteRequest)
                .when()
                .post("/add-satellites")
                .then()
                .statusCode(201)
                .extract().response();
        given()
                .baseUri(BASE_URL)
                .contentType("application/json")
                .body(missionRequest)
                .when()
                .post("/missions")
                .then()
                .statusCode(200)
                .extract().response();
        given()
                .baseUri(BASE_URL)
                .when()
                .delete("/constellations/{constellationName}/satellites/{satelliteName}", constellationName, satelliteName)
                .then()
                .statusCode(204)
                .extract().response();
    }
}
