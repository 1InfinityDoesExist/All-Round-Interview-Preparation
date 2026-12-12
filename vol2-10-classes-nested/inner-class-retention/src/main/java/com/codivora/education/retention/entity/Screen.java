package com.codivora.education.retention.entity;

public class Screen {
  private final String id;
  private final byte[] viewState;

  public Screen(String id, int stateBytes) {
    this.id = id;
    this.viewState = new byte[stateBytes];
  }

  public class ClickHandler implements RegisteredHandler {
    @Override
    public String screenId() {
      return id;
    }

    @Override
    public int retainedOuterBytes() {
      return viewState.length;
    }

    @Override
    public String handle() {
      return "inner handler reads " + id;
    }
  }

  public static class SafeClickHandler implements RegisteredHandler {
    private final String screenId;

    public SafeClickHandler(String screenId) {
      this.screenId = screenId;
    }

    @Override
    public String screenId() {
      return screenId;
    }

    @Override
    public int retainedOuterBytes() {
      return 0;
    }

    @Override
    public String handle() {
      return "static nested handler stores only " + screenId;
    }
  }
}
