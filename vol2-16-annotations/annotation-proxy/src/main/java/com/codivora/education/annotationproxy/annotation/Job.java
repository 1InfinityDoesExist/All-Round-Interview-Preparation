package com.codivora.education.annotationproxy.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Job {
  String name();

  int retries() default 3;

  Class<?> handler();

  JobMode mode() default JobMode.BATCH;

  String[] tags() default {};
}
