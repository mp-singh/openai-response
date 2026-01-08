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
public class Tool {
    /** e.g. "function", "file_search", "web_search" */
    private String type;

    /** Name for the tool (functions will use this as the function name) */
    private String name;

    private String description;

    /** Arbitrary parameters or JSON schema for the tool (functions use JSON Schema) */
    private JsonNode parameters;

    @JsonProperty("vector_store_ids")
    private List<String> vectorStoreIds;

    @JsonProperty("max_num_results")
    private Integer maxNumResults;

    private Map<String, Object> additional;
}
