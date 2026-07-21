package com.oscar.proyectPilot.service;

import com.oscar.proyectPilot.dtoRequest.CreateDocumentRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateDocumentRequest;
import com.oscar.proyectPilot.dtoResponse.DocumentResponse;

import java.util.List;

public interface DocumentService {

    List<DocumentResponse> findAll();

    DocumentResponse findById(Long id);

    DocumentResponse create(CreateDocumentRequest request);

    DocumentResponse update(Long id, UpdateDocumentRequest request);

    void delete(Long id);

}