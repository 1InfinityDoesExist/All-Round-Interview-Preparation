package com.codivora.education.instrumentation.domain;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

public final class ForwardingInstrumentedSet<E> extends AbstractSet<E> {
  private final Set<E> delegate;
  private int addCount;

  public ForwardingInstrumentedSet(Set<E> delegate) {
    this.delegate = delegate;
  }

  @Override
  public boolean add(E element) {
    addCount++;
    return delegate.add(element);
  }

  @Override
  public boolean addAll(Collection<? extends E> elements) {
    addCount += elements.size();
    return delegate.addAll(elements);
  }

  @Override
  public Iterator<E> iterator() {
    return delegate.iterator();
  }

  @Override
  public int size() {
    return delegate.size();
  }

  public int addCount() {
    return addCount;
  }
}
