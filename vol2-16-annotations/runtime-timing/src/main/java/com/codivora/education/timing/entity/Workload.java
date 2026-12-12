package com.codivora.education.timing.entity;

import com.codivora.education.timing.annotation.Timed;
import java.util.stream.LongStream;

public class Workload {
  @Timed("sum one through one thousand")
  public long sum() {
    return LongStream.rangeClosed(1, 1000).sum();
  }

  public String unannotated() {
    return "reader must ignore this method";
  }
}
