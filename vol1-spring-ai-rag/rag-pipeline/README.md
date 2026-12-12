# RAG Pipeline

A small, real Retrieval-Augmented Generation pipeline, end to end, against a local Ollama model —
no external vector database, no API key.

`POST /ask` takes a `question`, embeds it, retrieves the top 2 most similar documents from an
in-memory `SimpleVectorStore`, builds an augmented prompt (retrieved context + question), and asks
the chat model to answer **using only that context**. The response includes `retrievedContext` so
you can see exactly which stored documents backed the answer, not just the answer itself.

## The knowledge base

Five short, fixed documents about a fictional outdoor-gear retailer, "Aurora Peak Outfitters"
(returns, shipping, boot warranty, support hours, rewards program), seeded into the `SimpleVectorStore`
on startup in `VectorStoreConfig`. Each is embedded once at startup with the same `EmbeddingModel`
used for queries at request time — keeping the indexing and querying embedding model consistent is
what makes similarity search meaningful at all.

The system prompt (`RagService.SYSTEM_PROMPT`) explicitly instructs the model to answer only from
the supplied context and to say `"I don't know based on the provided context."` when the answer
isn't there — this is what makes the "doesn't know" verification below meaningful rather than a
lucky guess.

## Embedding model: `nomic-embed-text`, not `llava:7b`

`llava:7b` is a chat/vision model; Ollama does not serve a meaningful text-embedding vector from it
in the way a dedicated embedding model does. Rather than force it, this module pulled a small,
purpose-built embedding model (`ollama pull nomic-embed-text`, 274MB) and uses it only for
embeddings, while `llava:7b` still does all the generation:

```properties
spring.ai.ollama.chat.model=llava:7b
spring.ai.ollama.embedding.model=nomic-embed-text
```

Both models are served by the same local Ollama daemon; Spring AI's `spring-ai-starter-model-ollama`
autoconfigures both an `OllamaChatModel` and an `OllamaEmbeddingModel` bean from one `base-url`.

## What was actually verified against the real model

**A question the documents answer** — `"How long is the warranty on hiking boots?"` — retrieved the
warranty document first and the model answered *"The warranty on Aurora Peak Outfitters hiking boots
is 2 years."*, matching the document's actual text ("2-year manufacturer warranty ... defects in
materials and workmanship"), not a generic or hallucinated answer.

**A question the documents do not answer** — `"What is the name of the company's CEO?"` — the vector
store still returned its top-2 nearest documents (there's no fact in the knowledge base *about* a
CEO, but similarity search always returns *something* up to `topK`), yet the model correctly
answered *"I don't know based on the provided context."* instead of inventing a name — proof the
grounding instruction is doing real work, not just proof retrieval ran.

A third question, `"How much does standard shipping cost?"`, retrieved the shipping document and
the model answered *"$6.99"*, matching the seeded fact exactly.

Run:

```bash
mvn spring-boot:run
```

Startup embeds all 5 seed documents (a few seconds with `nomic-embed-text`); each `/ask` call still
takes on the order of 15-30+ seconds because `llava:7b` generation on CPU is the slow part, not
retrieval. `curl.sh` uses `--max-time 120` accordingly.
