OpenAI Responses Quarkus/Mutiny examples

Files added:
- DTOs: `com.example.openai.dto` (Lombok-based)
- `WebClientProducer` to produce a Mutiny `WebClient` bean
- `ReactiveOpenAIClient` (uses `WebClient` + Vert.x core for streaming)
- `ExamplesService` demonstrating text, file upload/search, streaming, functions, reasoning

Usage

1. Ensure your Quarkus project has Lombok and Mutiny WebClient dependencies and `OPENAI_API_KEY` set.

2. Configure optional system properties or env vars:

```
export OPENAI_API_KEY=your_key_here
# optional override
# -Dopenai.api.base=https://api.openai.com/v1
```

3. Inject `ExamplesService` into a resource or test and call methods. Example (in a Quarkus test or resource):

```java
@Inject ExamplesService examplesService;

// text
examplesService.textInput("gpt-4o-mini", "Write a short haiku about coffee.")
    .subscribe().with(resp -> System.out.println(resp.getRaw()));

// streaming
examplesService.streaming("gpt-4o-mini", "Stream a short story about a cat who programs.")
    .subscribe().with(chunk -> System.out.print(chunk));
```

Notes
- Replace model names with those available to you.
- The `functions` example uses a simple heuristic; adapt parsing to the exact tool-call schema you require.

HTTP endpoints (added)

- POST /examples/text?model={model}
    - Body: raw prompt string (application/json or text/plain)
    - Returns: JSON `ResponsesResponse`

- POST /examples/functions?model={model}
    - Body: prompt string — demonstrates function/tool-call heuristic.

- POST /examples/reasoning?model={model}
    - Body: prompt string — ask for step-by-step reasoning.

- GET /examples/stream?model={model}&prompt={prompt}
    - Returns server-sent events (SSE) stream of chunks from the model. Consume as text/event-stream.

Example curl (text):

```bash
curl -X POST "http://localhost:8080/examples/text?model=gpt-4o-mini" \
    -H "Content-Type: text/plain" \
    --data "Write a short haiku about coffee for programmers."
```

Example curl (stream):

```bash
curl -N "http://localhost:8080/examples/stream?model=gpt-4o-mini&prompt=Stream%20a%20short%20story"
```
