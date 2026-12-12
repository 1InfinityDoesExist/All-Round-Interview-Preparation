package com.codivora.education.restcrudapi.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

// Doubles as both the create body and the PUT (full-replace) body -- both operations need
// every field, matching PUT's "replace the entire resource" semantics from book Topic 11.
public record CreateBookRequest(
    @NotBlank(message = "Title is required")
        @Size(min = 1, max = 200, message = "Title must be between 1 and 200 characters")
        String title,
    @NotBlank(message = "ISBN is required")
        @Size(min = 10, max = 13, message = "ISBN must be between 10 and 13 characters")
        String isbn,
    @NotNull(message = "Published year is required")
        @Min(value = 1450, message = "Published year must be 1450 or later")
        @Max(value = 2100, message = "Published year must be 2100 or earlier")
        Integer publishedYear,
    @NotNull(message = "authorId is required") Long authorId) {}
