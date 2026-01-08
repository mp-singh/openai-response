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
public class OutputItem {
    private String id;
    private List<OutputContent> content;
    private Map<String, Object> metadata;
    @JsonProperty("tool_call")
    private JsonNode toolCall;
    private FunctionCall functionCall;
    private JsonNode raw;
}
