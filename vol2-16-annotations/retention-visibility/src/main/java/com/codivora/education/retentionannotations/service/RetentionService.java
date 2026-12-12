package com.codivora.education.retentionannotations.service;

import com.codivora.education.retentionannotations.annotation.ClassMarker;
import com.codivora.education.retentionannotations.annotation.RuntimeMarker;
import com.codivora.education.retentionannotations.annotation.SourceMarker;
import com.codivora.education.retentionannotations.dto.RetentionPolicyView;
import com.codivora.education.retentionannotations.dto.RetentionView;
import com.codivora.education.retentionannotations.entity.AnnotatedType;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class RetentionService {
  public RetentionView inspect() {
    return new RetentionView(
        List.of(
            new RetentionPolicyView(
                "SOURCE",
                AnnotatedType.class.isAnnotationPresent(SourceMarker.class),
                "source compilation",
                "compiler or source processor"),
            new RetentionPolicyView(
                "CLASS",
                AnnotatedType.class.isAnnotationPresent(ClassMarker.class),
                "class file",
                "bytecode tool or agent"),
            new RetentionPolicyView(
                "RUNTIME",
                AnnotatedType.class.isAnnotationPresent(RuntimeMarker.class),
                "running JVM",
                "reflection-based framework")),
        "only RUNTIME retention is loaded for reflection");
  }
}
