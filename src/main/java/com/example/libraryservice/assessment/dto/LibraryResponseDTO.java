package com.example.libraryservice.assessment.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LibraryResponseDTO {

    @Schema(description = "Library ID", example = "1")
    private long id;

    @Schema(description = "Library name", example = "Central Library")
    private String name;

    @Schema(description = "library Code", example = "LIB001")
    private String libraryCode;

    @Schema(description = "Library address", example = "MG road, Pune ")
    private String address;

    @Schema(description = "state", example = "Maharashtra")
    private String state;

    @Schema(description = "contactNumber", example = "9874561230")
    private long contactNumber;
}
