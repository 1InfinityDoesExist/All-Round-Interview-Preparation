package com.codivora.education.annotationproxy.service;

import com.codivora.education.annotationproxy.annotation.Job;
import com.codivora.education.annotationproxy.dto.AnnotationProxyView;
import com.codivora.education.annotationproxy.entity.NightlyBillingJob;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AnnotationProxyService {
  public AnnotationProxyView inspect() {
    Job job = NightlyBillingJob.class.getAnnotation(Job.class);
    List<String> methods =
        Arrays.stream(Job.class.getDeclaredMethods()).map(Method::getName).sorted().toList();
    return new AnnotationProxyView(
        Job.class.isInterface(),
        Annotation.class.isAssignableFrom(Job.class),
        Proxy.isProxyClass(job.getClass()),
        job.getClass().getName(),
        job.name(),
        job.retries(),
        job.handler().getSimpleName(),
        job.mode().name(),
        List.of(job.tags()),
        methods,
        List.of(
            "primitive",
            "String",
            "Class",
            "enum",
            "annotation",
            "one-dimensional array of a legal type"),
        List.of(
            "List<String> tags() is illegal because annotation elements cannot use collections",
            "String owner() default null is illegal because annotation defaults cannot be null"));
  }
}
