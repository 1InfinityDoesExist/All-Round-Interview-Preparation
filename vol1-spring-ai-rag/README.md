# Spring AI + RAG

| Project | Port | Demonstrates |
| --- | ---: | --- |
| `chat-basics` | 9998 | `ChatClient`, a Prompt Template as a fixed system message, and structured output into a Java record via `.entity(Class)` |
| `rag-pipeline` | 9999 | Retrieval-Augmented Generation end to end: an in-memory `SimpleVectorStore`, similarity search, an augmented prompt, and answers grounded in retrieved context instead of the model's own memory |

Both modules run against a **real, local Ollama model** (`llava:7b`, plus `nomic-embed-text` for
embeddings in `rag-pipeline`) — no API key, no network call leaves the machine, nothing is mocked or
stubbed. `spring.ai.ollama.base-url=http://localhost:11434` and `spring.ai.ollama.chat.model=llava:7b`
in each module's `application.properties` are the only configuration needed to point Spring AI's
`spring-ai-starter-model-ollama` at it. Build everything with `mvn clean install`. Each module has
its own README and executable `curl.sh`.

## Why a small local model, and what that does (and doesn't) prove

`llava:7b` is a 7-billion-parameter, Q4-quantized, vision-oriented model running on CPU. It is not a
frontier model, and both READMEs are explicit about where that shows up: local inference is slow
(tens of seconds per call, not milliseconds) and structured-output extraction on a small model is
not guaranteed to be perfectly reliable on every input, even though it was reliable across everything
tested here. Compare that to what Volume 1 and Volume 2's AI Engineering chapters cover conceptually
about hosted, frontier-scale models — `spring-ai-starter-model-openai` against GPT-4-class models or
`spring-ai-starter-model-anthropic` against Claude would answer faster, follow structured-output and
grounding instructions more reliably, and handle harder questions than a 7B local model comfortably
can. Swapping to either is a dependency, a property, and an API key — not a rewrite — because both
modules are written against Spring AI's portable `ChatModel`/`ChatClient`/`EmbeddingModel`/
`VectorStore` interfaces, never against Ollama-specific types.

What running against `llava:7b` *does* prove, because every response in both modules' READMEs was
read from the real model, not assumed: the `ChatClient` wiring is correct, the Prompt Template and
structured-output converter are correct, the embedding → vector store → similarity search → augmented
prompt pipeline is correct, and the RAG grounding instruction actually changes model behavior — the
model answers from the seeded documents when the answer is there, and says it doesn't know when it
isn't, rather than hallucinating either way. That's the whole point of this module: proving the code
and the pipeline are real and correct, not showcasing state-of-the-art model quality.

## Spring AI version note

Both modules pin `spring-ai-bom` to **1.1.8** rather than 1.0.0. Spring AI's 2.0.x line requires
Spring Boot 4.0.x/4.1.x, which this repo's modules don't use (the convention here is
`spring-boot-starter-parent:3.5.16`); 1.1.8 is the latest patch on the 1.1.x line still built against
Spring Boot 3.5.x, confirmed against Maven Central at the time this module was built.
