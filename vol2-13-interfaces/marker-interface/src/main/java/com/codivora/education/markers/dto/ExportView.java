package com.codivora.education.markers.dto;

public record ExportView(
    String objectType, boolean markerDetected, int markerMethodCount, String decision) {}
