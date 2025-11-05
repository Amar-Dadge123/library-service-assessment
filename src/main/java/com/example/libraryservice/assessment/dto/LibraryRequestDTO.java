package com.example.libraryservice.assessment.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Book request data transfer object")
public class LibraryRequestDTO {

    @NotBlank(message = "Library name is required")
    @Schema(description = "Library name", example = "Central Library", requiredMode = RequiredMode.REQUIRED)
    private String name;

    @NotBlank(message = "Library address is required")
    @Schema(description = "Library address", example = "MG Road, Pune", requiredMode = RequiredMode.REQUIRED)
    private String address;

    @NotBlank(message = "Library code is required")
    @Schema(description = "Library code", example = "LIB001", requiredMode = RequiredMode.REQUIRED)
    private String libraryCode;

    @NotBlank(message = "state  is required")
    @Schema(description = "state", example = "Maharashtra", requiredMode = RequiredMode.REQUIRED)
    private String state;

    @NotNull(message = "contact number   is required")
    @Schema(description = "state", example = "Maharashtra", requiredMode = RequiredMode.REQUIRED)
    private long contactNumber;

}
