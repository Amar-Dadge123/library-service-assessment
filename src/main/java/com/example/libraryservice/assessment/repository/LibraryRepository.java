package com.example.libraryservice.assessment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.libraryservice.assessment.entity.Library;

@Repository
public interface LibraryRepository extends JpaRepository<Library, Long> {

}
