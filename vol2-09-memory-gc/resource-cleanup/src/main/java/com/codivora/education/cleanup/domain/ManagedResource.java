package com.codivora.education.cleanup.domain;

import com.codivora.education.cleanup.exception.ResourceClosedException;
import java.lang.ref.Cleaner;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public final class ManagedResource implements AutoCloseable {
  private static final Cleaner CLEANER = Cleaner.create();

  private final String name;
  private final State state;
  private final Cleaner.Cleanable cleanable;

  public ManagedResource(String name) {
    this.name = name;
    this.state = new State();
    this.cleanable = CLEANER.register(this, state);
  }

  public String use() {
    if (state.isClosed()) {
      throw new ResourceClosedException(name);
    }
    return "using " + name;
  }

  public boolean isClosed() {
    return state.isClosed();
  }

  public int cleanupExecutions() {
    return state.cleanupExecutions();
  }

  public void runRegisteredCleanup() {
    cleanable.clean();
  }

  @Override
  public void close() {
    cleanable.clean();
  }

  private static final class State implements Runnable {
    private final AtomicBoolean closed = new AtomicBoolean();
    private final AtomicInteger cleanupExecutions = new AtomicInteger();

    @Override
    public void run() {
      if (closed.compareAndSet(false, true)) {
        cleanupExecutions.incrementAndGet();
      }
    }

    private boolean isClosed() {
      return closed.get();
    }

    private int cleanupExecutions() {
      return cleanupExecutions.get();
    }
  }
}
