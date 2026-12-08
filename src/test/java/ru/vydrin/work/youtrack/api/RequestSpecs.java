package ru.vydrin.work.youtrack.api;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import ru.vydrin.work.youtrack.util.PropertiesManager;

import java.util.Properties;

public final class RequestSpecs {

    private RequestSpecs() {}

    public static RequestSpecification authorized() {
        Properties props = PropertiesManager.getTestProperties();

        String token = props.getProperty("youtrack.token");
        String url = props.getProperty("youtrack.url");

        if (token == null || token.isBlank())
            throw new IllegalArgumentException("Отсутствует youtrack.token");

        if (url == null || url.isBlank())
            throw new IllegalArgumentException("Отсутствует youtrack.url");

        return new RequestSpecBuilder()
                .setBaseUri(url)
                .addHeader("Authorization", "Bearer " + token)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .build();
    }
}
