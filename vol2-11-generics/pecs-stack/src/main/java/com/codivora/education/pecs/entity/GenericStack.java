package com.codivora.education.pecs.entity;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class GenericStack<E> {
  private final List<E> elements = new ArrayList<>();

  public void push(E element) {
    elements.add(element);
  }

  public E pop() {
    return elements.removeLast();
  }

  public void pushAll(Collection<? extends E> source) {
    source.forEach(this::push);
  }

  public void popAll(Collection<? super E> destination) {
    while (!elements.isEmpty()) {
      destination.add(pop());
    }
  }
}
