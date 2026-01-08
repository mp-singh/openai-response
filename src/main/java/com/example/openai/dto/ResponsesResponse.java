package com.example.openai.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponsesResponse {
	private String id;
    @JsonProperty("object")
	private String object_field;
    @JsonProperty("created_at")
	private Long createdAt;
	private String status;
    @JsonProperty("completed_at")
	private Long completedAt;
	private Boolean background;
	private Error error;
    @JsonProperty("incomplete_details")
	private IncompleteDetails incompleteDetails;
	private String instructions;
    @JsonProperty("max_output_tokens")
	private Long maxOutputTokens;
    @JsonProperty("max_tool_calls")
	private Long maxToolCalls;
	private String model;
	private List<Output> output;
    @JsonProperty("parallel_tool_calls")
	private Boolean parallelToolCalls;
    @JsonProperty("previous_response_id")
	private String previousResponseId;
	private Reasoning reasoning;
    @JsonProperty("service_tier")
	private String serviceTier;
	private Boolean store;
	private Double temperature;
	private Text text;
    @JsonProperty("tool_choice")
	private String toolChoice;
	private List<Tool> tools;
    @JsonProperty("top_logprobs")
	private Long topLogprobs;
    @JsonProperty("top_p")
	private Double topP;
	private String truncation;
	private Usage usage;
	private Map<String, String> metadata;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Tool {
	private String type;
	private String description;
	private String name;
	private Parameters parameters;
	private Boolean strict;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Properties {
	private Location location;
	private Unit unit;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Location {
	private String type;
	private String description;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Unit {
	private String type;
	private List<String> enum;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Parameters {
	private String type;
	private Properties properties;
	private List<String> required;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Error {
    private String code;
    private String message;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class IncompleteDetails {
    private String reason;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Output {
	private String id;
	private String type;
	private String status;
	private List<Content> content;
	private String role;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Content {
	private String type;
	private String text;
	private List<Annotation> annotations;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Annotation {
	private String type;
	private Long index;
    @JsonProperty("file_id")
	private String fileId;
	private String filename;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Text {
	private Format format;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Format {
	private String type;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Usage {
    @JsonProperty("input_tokens")
	private Long inputTokens;
    @JsonProperty("input_tokens_details")
	private InputTokensDetails inputTokensDetails;
    @JsonProperty("output_tokens")
	private Long outputTokens;
    @JsonProperty("output_tokens_details")
	private OutputTokensDetails outputTokensDetails;
    @JsonProperty("total_tokens")
	private Long totalTokens;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class InputTokensDetails {
    @JsonProperty("cached_tokens")
	private Long cachedTokens;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OutputTokensDetails {
    @JsonProperty("reasoning_tokens")
	private Long reasoningTokens;

	public OutputTokensDetails(Long reasoningTokens) {
		this.reasoningTokens = reasoningTokens;
	}
}

