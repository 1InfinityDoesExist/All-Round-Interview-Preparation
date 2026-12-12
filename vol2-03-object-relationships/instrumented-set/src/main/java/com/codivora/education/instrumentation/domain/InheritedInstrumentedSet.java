package com.codivora.education.instrumentation.domain;

import java.util.Collection;
import java.util.HashSet;

public final class InheritedInstrumentedSet<E> extends HashSet<E> {
  private int addCount;

  @Override
  public boolean add(E element) {
    addCount++;
    return super.add(element);
  }

  @Override
  public boolean addAll(Collection<? extends E> elements) {
    addCount += elements.size();
    return super.addAll(elements);
  }

  public int addCount() {
    return addCount;
  }
}
