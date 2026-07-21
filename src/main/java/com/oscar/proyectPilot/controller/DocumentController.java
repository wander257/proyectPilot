package com.oscar.proyectPilot.controller;

import com.oscar.proyectPilot.dtoRequest.CreateDocumentRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateDocumentRequest;
import com.oscar.proyectPilot.dtoResponse.DocumentResponse;
import com.oscar.proyectPilot.service.DocumentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/documents")
@RequiredArgsConstructor
public class DocumentController {

    private final DocumentService documentService;

    @GetMapping
    public List<DocumentResponse> findAll() {
        return documentService.findAll();
    }

    @GetMapping("/{id}")
    public DocumentResponse findById(@PathVariable Long id) {
        return documentService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DocumentResponse create(
            @Valid @RequestBody CreateDocumentRequest request) {

        return documentService.create(request);
    }

    @PutMapping("/{id}")
    public DocumentResponse update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateDocumentRequest request) {

        return documentService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        documentService.delete(id);
    }

}