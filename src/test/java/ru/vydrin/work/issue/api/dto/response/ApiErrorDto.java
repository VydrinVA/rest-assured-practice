package ru.vydrin.work.issue.api.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ApiErrorDto(String error,
                          @JsonProperty("error_description")
                       String errorDescription) {
}
