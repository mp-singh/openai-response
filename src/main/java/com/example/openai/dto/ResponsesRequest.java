package com.example.openai.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.*;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponsesRequest {
    // Core fields
    private String model;

    // `input` can be a plain string, an array of structured inputs, or richer objects
    private JsonNode input;

    // Convenience top-level fields used by the Responses API
    private Boolean stream;

    @JsonProperty("max_output_tokens")
    private Integer maxOutputTokens;

    private Double temperature;

    @JsonProperty("top_p")
    private Double topP;

    private List<String> stop;

    // Optional instructions / system guidance
    private String instructions;

    // Tools / functions / external-tool descriptors. Kept flexible as JSON.
    private List<Tool> tools;

    // For file references or uploaded files metadata
    private java.util.List<FileInput> files;

    // For specifying tool choice behavior (eg. "auto", "manual")
    @JsonProperty("tool_choice")
    private String toolChoice;

    // Reasoning configuration (e.g. effort level)
    private Reasoning reasoning;

    // Miscellaneous metadata and extension fields
    private Map<String, String> metadata;
    private Map<String, Object> additional;
}
