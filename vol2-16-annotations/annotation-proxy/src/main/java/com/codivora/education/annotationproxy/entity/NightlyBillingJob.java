package com.codivora.education.annotationproxy.entity;

import com.codivora.education.annotationproxy.annotation.Job;
import com.codivora.education.annotationproxy.service.BillingJobHandler;

@Job(
    name = "nightly-billing",
    handler = BillingJobHandler.class,
    tags = {"billing", "critical"})
public class NightlyBillingJob {}
