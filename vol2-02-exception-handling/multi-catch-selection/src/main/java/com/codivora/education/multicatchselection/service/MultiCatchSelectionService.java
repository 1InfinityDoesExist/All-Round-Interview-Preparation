package com.codivora.education.multicatchselection.service;

import com.codivora.education.multicatchselection.dto.CatchSelectionView;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class MultiCatchSelectionService {

  /**
   * Handlers are tested top to bottom, so the specific {@link FileNotFoundException} handler must
   * be declared before its supertype {@link IOException}. {@link IOException} and {@link
   * SQLException} are unrelated siblings, which is exactly the case multi-catch exists for.
   */
  public CatchSelectionView select(String mode) {
    try {
      perform(mode);
      return view(
          mode,
          "no-exception",
          "none",
          "none",
          "the try block completed normally, so no handler ran at all");
    } catch (FileNotFoundException exception) {
      return view(
          mode,
          "specific-handler",
          exception.getClass().getSimpleName(),
          "catch (FileNotFoundException)",
          "the first assignable handler wins, so the subtype must be declared above IOException");
    } catch (IOException | SQLException exception) {
      return view(
          mode,
          "multi-catch-handler",
          exception.getClass().getSimpleName(),
          "catch (IOException | SQLException)",
          "two unrelated types share one body; the parameter is implicitly final");
    }
  }

  private void perform(String mode) throws IOException, SQLException {
    switch (mode) {
      case "file" -> throw new FileNotFoundException("ledger.dat not found");
      case "io" -> throw new IOException("disk read failed mid-record");
      case "sql" -> throw new SQLException("unique constraint violated on LEDGER.ID");
      default -> {
        // every other mode is the success path
      }
    }
  }

  private CatchSelectionView view(
      String mode, String outcome, String exceptionType, String handler, String explanation) {
    return new CatchSelectionView(
        mode,
        outcome,
        exceptionType,
        handler,
        explanation,
        List.of(
            "catch clauses are matched in source order, first assignable one wins",
            "listing IOException above FileNotFoundException is a compile error - unreachable catch",
            "multi-catch requires the alternatives to be unrelated; A | B where B extends A will not compile",
            "the multi-catch parameter is implicitly final and typed as the nearest common supertype"));
  }
}
