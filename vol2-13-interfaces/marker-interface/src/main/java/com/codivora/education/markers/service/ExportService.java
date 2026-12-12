package com.codivora.education.markers.service;

import com.codivora.education.markers.dto.ExportView;
import com.codivora.education.markers.entity.Exportable;
import com.codivora.education.markers.entity.InternalNote;
import com.codivora.education.markers.entity.Report;
import com.codivora.education.markers.exception.NotExportableException;
import org.springframework.stereotype.Service;

@Service
public class ExportService {
  public ExportView exportReport() {
    return export(new Report("Quarterly results"));
  }

  public ExportView exportInternalNote() {
    return export(new InternalNote("private"));
  }

  private ExportView export(Object value) {
    if (!(value instanceof Exportable)) {
      throw new NotExportableException(value.getClass());
    }
    return new ExportView(
        value.getClass().getSimpleName(),
        true,
        Exportable.class.getDeclaredMethods().length,
        "accepted because instanceof reads the empty interface as a type-level signal");
  }
}
