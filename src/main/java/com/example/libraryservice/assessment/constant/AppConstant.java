package com.example.libraryservice.assessment.constant;

public class AppConstant {

    // API Base Paths
    public static final String API_BASE_PATH = "/api/library";

    // Book Endpoints
    public static final String CREATE_LIBRARY = "/create";
    public static final String GET_LIBRARY = "/get/{id}";
    public static final String GET_ALL_LIBRARIES = "/getAll";
    public static final String UPDATE_LIBRARY = "/update/{id}";
    public static final String DELETE_LIBRARY = "/delete/{id}";

    // Success Messages
    public static final String LIBRARY_CREATED = "Book created successfully!";
    public static final String LIBRARY_UPDATED = "Book updated successfully!";
    public static final String LIBRARY_DELETED = "Book deleted successfully!";
    public static final String LIBRARY_FETCHED = "Book fetched successfully!";
    public static final String SUCCESS = "success";

    // Exception Messages
    public static final String LIBRARY_NOT_FOUND = "Library not found with id: ";
    public static final String VALIDATION_FAILED = "Validation failed. Please check your input.";
    public static final String ERROR = "error";

}
