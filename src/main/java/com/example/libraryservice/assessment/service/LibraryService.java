package com.example.libraryservice.assessment.service;

import java.util.List;

import com.example.libraryservice.assessment.dto.LibraryRequestDTO;
import com.example.libraryservice.assessment.dto.LibraryResponseDTO;

public interface LibraryService {

    LibraryResponseDTO addLibrary(LibraryRequestDTO requestDTO);

    LibraryResponseDTO getById(long id);

    List<LibraryResponseDTO> getAllLibrary();

    LibraryResponseDTO updateLibrary(long id, LibraryRequestDTO requestDTO);

    void deleteLibrary(long id);

}
