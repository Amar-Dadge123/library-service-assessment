package com.example.libraryservice.assessment.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.libraryservice.assessment.constant.AppConstant;
import com.example.libraryservice.assessment.dto.LibraryRequestDTO;
import com.example.libraryservice.assessment.dto.LibraryResponseDTO;
import com.example.libraryservice.assessment.dto.Response;
import com.example.libraryservice.assessment.service.LibraryService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

@RequestMapping(AppConstant.API_BASE_PATH)
@RestController
public class LibraryController {

    private final LibraryService libraryService;

    public LibraryController(LibraryService libraryService) {

        this.libraryService = libraryService;
    }

    @PostMapping(AppConstant.CREATE_LIBRARY)
    @Operation(
            summary = "Create a new Library",
            description = "Adds a new library to the system. Required fields: name, Library code,address, state, contact number  "
    )
    @ApiResponse(
            responseCode = "200",
            description = "Book created successfully",
            content = @Content(schema = @Schema(implementation = Response.class))
    )
    @ApiResponse(
            responseCode = "400",
            description = "Invalid input data - validation failed",
            content = @Content
    )
    @ApiResponse(
            responseCode = "500",
            description = "Internal server error",
            content = @Content
    )
    public ResponseEntity<Response<LibraryResponseDTO>> createLibrary(@Valid @RequestBody LibraryRequestDTO libraryRequestDTO) {

        LibraryResponseDTO createdLibrary = libraryService.addLibrary(libraryRequestDTO);
        return ResponseEntity.ok(new Response<>(AppConstant.SUCCESS, AppConstant.LIBRARY_CREATED, createdLibrary));
    }

    @GetMapping(AppConstant.GET_LIBRARY)
    public ResponseEntity<Response<LibraryResponseDTO>> getLibraryById(@PathVariable Long id) {

        LibraryResponseDTO getLibraryById = libraryService.getById(id);
        return ResponseEntity.ok(new Response<>(AppConstant.SUCCESS, AppConstant.LIBRARY_DELETED, getLibraryById));

    }

    @GetMapping(AppConstant.GET_ALL_LIBRARIES)
    public ResponseEntity<Response<List<LibraryResponseDTO>>> getAllLibrary() {

        List<LibraryResponseDTO> getAllLibrary = libraryService.getAllLibrary();
        return ResponseEntity.ok(new Response<>(AppConstant.SUCCESS, AppConstant.LIBRARY_FETCHED, getAllLibrary));
    }

    @PutMapping(AppConstant.UPDATE_LIBRARY)
    public ResponseEntity<Response<LibraryResponseDTO>> updateLibrary(@PathVariable long id,
            @Valid @RequestBody LibraryRequestDTO libraryRequestDTO) {

        LibraryResponseDTO update = libraryService.updateLibrary(id, libraryRequestDTO);

        return ResponseEntity.ok(new Response<>(AppConstant.SUCCESS, AppConstant.LIBRARY_UPDATED, update));
    }

}
