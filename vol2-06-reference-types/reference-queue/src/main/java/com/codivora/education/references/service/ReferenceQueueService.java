package com.codivora.education.references.service;

import com.codivora.education.references.domain.CacheValue;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class ReferenceQueueService {
  public Map<String, Object> demonstrate() {
    ReferenceQueue<CacheValue> queue = new ReferenceQueue<>();
    WeakReference<CacheValue> reference = new WeakReference<>(new CacheValue("temporary"), queue);
    CacheValue beforeClear = reference.get();
    reference.clear();
    boolean explicitlyEnqueued = reference.enqueue();
    Reference<? extends CacheValue> notification = queue.poll();

    Map<String, Object> result = new LinkedHashMap<>();
    result.put("beforeClear", beforeClear);
    result.put("afterClear", reference.get());
    result.put("explicitlyEnqueued", explicitlyEnqueued);
    result.put("queueReturnedSameReference", notification == reference);
    result.put(
        "gcNote",
        "The demo clears and enqueues explicitly because System.gc does not guarantee collection");
    return result;
  }
}
