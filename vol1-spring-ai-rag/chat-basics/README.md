# Chat Basics

A `ChatClient`-based service that talks to a real, local Ollama model — no API key, no network call
leaving the machine. It demonstrates three Spring AI fundamentals: a plain chat call, a fixed
Prompt Template applied as a system message, and structured output into a Java record.

- `POST /chat` — sends `message` to the model through a `ChatClient` whose `defaultSystem("You are
  a concise assistant. Answer in one sentence.")` is the Prompt Template: the same instruction is
  applied to every request without being re-typed.
- `POST /chat/structured` — asks the model to extract a name and age out of a free-text sentence
  into a `PersonInfo(String name, Integer age)` record, via
  `chatClient.prompt().user(message).call().entity(PersonInfo.class)`. Spring AI generates a JSON
  Schema from the record, appends format instructions to the prompt, and parses the reply back into
  a real `PersonInfo` object — no manual JSON parsing in application code.

Two separate `ChatClient` beans back these two endpoints (`ChatClientConfig`), because the "answer
in one sentence" system prompt that's perfect for `/chat` actively works against clean JSON
generation on `/chat/structured`.

## Model

`spring.ai.ollama.chat.model=llava:7b` against `spring.ai.ollama.base-url=http://localhost:11434`.
`llava:7b` is a small (7B, Q4 quantized), vision-oriented model — not a top-tier instruction
follower. In practice here it handled both endpoints solidly: across three separate `/chat/structured`
calls with different names, ages, and even a spelled-out number ("twenty-five"), it returned
correctly-parsed `PersonInfo` JSON every time. That won't be true of every possible input — with a
model this small, structured-output extraction can still occasionally need a retry on trickier or
longer inputs. That's an honest characteristic of running a small local model, not a bug in the
extraction code.

Run:

```bash
mvn spring-boot:run
```

The first call after startup is slow (the model has to load into memory); expect low-to-mid tens of
seconds per call on CPU. `curl.sh` uses `--max-time 120` accordingly.
