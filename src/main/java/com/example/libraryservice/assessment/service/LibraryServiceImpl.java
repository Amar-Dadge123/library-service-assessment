package com.example.libraryservice.assessment.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.example.libraryservice.assessment.constant.AppConstant;
import com.example.libraryservice.assessment.dto.LibraryRequestDTO;
import com.example.libraryservice.assessment.dto.LibraryResponseDTO;
import com.example.libraryservice.assessment.entity.Library;
import com.example.libraryservice.assessment.exception.ResourceNotFoundException;
import com.example.libraryservice.assessment.repository.LibraryRepository;

@Service
public class LibraryServiceImpl implements LibraryService {

    private final LibraryRepository repository;
    private final ModelMapper modelMapper;

    public LibraryServiceImpl(LibraryRepository repository, ModelMapper modelMapper) {

        this.repository = repository;
        this.modelMapper = modelMapper;

    }

    @Override
    public LibraryResponseDTO addLibrary(LibraryRequestDTO requestDTO) {

        Library book = modelMapper.map(requestDTO, Library.class);
        Library savedLibrary = repository.save(book);

        return modelMapper.map(savedLibrary, LibraryResponseDTO.class);
    }

    @Override
    public LibraryResponseDTO getById(long id) {

        Library book = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(AppConstant.LIBRARY_NOT_FOUND + id));
        return modelMapper.map(book, LibraryResponseDTO.class);
    }

    @Override
    public List<LibraryResponseDTO> getAllLibrary() {

        return repository.findAll()
                .stream()
                .map(book -> modelMapper.map(book, LibraryResponseDTO.class))
                .toList();
    }

    @Override
    public LibraryResponseDTO updateLibrary(long id, LibraryRequestDTO requestDTO) {

        Library existingLibrary = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(AppConstant.LIBRARY_NOT_FOUND + id));

        modelMapper.map(requestDTO, existingLibrary);

        Library updatedBook = repository.save(existingLibrary);
        return modelMapper.map(updatedBook, LibraryResponseDTO.class);
    }

    @Override
    public void deleteLibrary(long id) {

        Library book = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(AppConstant.LIBRARY_NOT_FOUND + id));
        repository.delete(book);
    }

}
