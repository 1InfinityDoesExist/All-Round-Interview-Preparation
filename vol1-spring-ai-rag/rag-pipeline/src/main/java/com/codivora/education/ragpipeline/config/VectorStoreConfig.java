package com.codivora.education.ragpipeline.config;

import java.util.List;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Seeds an in-memory {@link SimpleVectorStore} with a small, fixed knowledge base about a fictional
 * outdoor-gear retailer, "Aurora Peak Outfitters". Every document is embedded once, at startup,
 * using the same {@link EmbeddingModel} that query-time questions are later embedded with — keeping
 * the indexing and querying embedding model consistent is what makes similarity search meaningful
 * at all.
 */
@Configuration
public class VectorStoreConfig {

  @Bean
  VectorStore vectorStore(EmbeddingModel embeddingModel) {
    SimpleVectorStore store = SimpleVectorStore.builder(embeddingModel).build();
    store.add(
        List.of(
            new Document(
                "Aurora Peak Outfitters offers a 30-day return policy on all unused gear with "
                    + "the original receipt. Returns after 30 days are only accepted as store "
                    + "credit, and sale items marked 'Final Sale' cannot be returned."),
            new Document(
                "Standard shipping with Aurora Peak Outfitters takes 5 to 7 business days and "
                    + "costs $6.99. Orders over $75 ship free. Expedited 2-day shipping is "
                    + "available for an additional $14.99."),
            new Document(
                "All Aurora Peak Outfitters hiking boots come with a 2-year manufacturer "
                    + "warranty covering defects in materials and workmanship. The warranty "
                    + "does not cover normal wear and tear or damage from misuse."),
            new Document(
                "Aurora Peak Outfitters customer support is available Monday through Friday, "
                    + "8am to 6pm Mountain Time, via phone, email, and live chat. There is no "
                    + "weekend phone support, but email tickets submitted on weekends are "
                    + "answered by Monday afternoon."),
            new Document(
                "The Aurora Peak Rewards membership program is free to join and gives members "
                    + "5% back in store credit on every purchase, early access to sales, and a "
                    + "free birthday gift each year. Members who spend over $500 in a calendar "
                    + "year are upgraded to Summit Status with 10% back.")));
    return store;
  }
}
