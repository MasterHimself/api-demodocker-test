package org.example;

import com.github.tomakehurst.wiremock.WireMockServer;
import io.restassured.RestAssured;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.delete;
import static com.github.tomakehurst.wiremock.client.WireMock.equalTo;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.post;
import static com.github.tomakehurst.wiremock.client.WireMock.put;
import static com.github.tomakehurst.wiremock.client.WireMock.urlPathEqualTo;
import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.wireMockConfig;

public class BaseTest {
    private WireMockServer wireMockServer;

    @BeforeClass
    public void setup() {
        wireMockServer = new WireMockServer(wireMockConfig().dynamicPort());
        wireMockServer.start();

        wireMockServer.stubFor(get(urlPathEqualTo("/api/users"))
                .withQueryParam("page", equalTo("2"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"page\":2,\"data\":[]}")));

        wireMockServer.stubFor(post(urlPathEqualTo("/users"))
                .willReturn(aResponse()
                        .withStatus(201)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"name\":\"Vasil\",\"job\":\"QA Engineer\",\"id\":\"123\",\"createdAt\":\"2026-03-08T00:00:00.000Z\"}")));

        wireMockServer.stubFor(post(urlPathEqualTo("/api/users"))
                .willReturn(aResponse()
                        .withStatus(201)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"name\":\"Vasil\",\"job\":\"QA Engineer\",\"id\":\"123\",\"createdAt\":\"2026-03-08T00:00:00.000Z\"}")));

        wireMockServer.stubFor(put(urlPathEqualTo("/users/2"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"name\":\"Vasil\",\"job\":\"Senior QA\",\"updatedAt\":\"2026-03-08T00:00:00.000Z\"}")));

        wireMockServer.stubFor(put(urlPathEqualTo("/api/users/2"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"name\":\"Vasil\",\"job\":\"Senior QA\",\"updatedAt\":\"2026-03-08T00:00:00.000Z\"}")));

        wireMockServer.stubFor(delete(urlPathEqualTo("/users/2"))
                .willReturn(aResponse().withStatus(204)));

        wireMockServer.stubFor(delete(urlPathEqualTo("/api/users/2"))
                .willReturn(aResponse().withStatus(204)));

        RestAssured.baseURI = "http://localhost";
        RestAssured.port = wireMockServer.port();
    }

    @AfterClass
    public void tearDown() {
        if (wireMockServer != null) {
            wireMockServer.stop();
        }
    }
}

