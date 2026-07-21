package com.oscar.proyectPilot.service.impl;

import com.oscar.proyectPilot.dtoRequest.CreateDocumentRequest;
import com.oscar.proyectPilot.dtoRequest.UpdateDocumentRequest;
import com.oscar.proyectPilot.dtoResponse.DocumentResponse;
import com.oscar.proyectPilot.entity.Document;
import com.oscar.proyectPilot.entity.Proyect;
import com.oscar.proyectPilot.exception.ResourceNotFoundException;
import com.oscar.proyectPilot.mapper.DocumentMapper;
import com.oscar.proyectPilot.repository.DocumentRepository;
import com.oscar.proyectPilot.repository.ProyectRepository;
import com.oscar.proyectPilot.service.DocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DocumentServiceImpl implements DocumentService {

    private final DocumentRepository documentRepository;
    private final ProyectRepository proyectRepository;
    private final DocumentMapper documentMapper;

    @Override
    public List<DocumentResponse> findAll() {
        return documentRepository.findAll()
                .stream()
                .map(documentMapper::toResponse)
                .toList();
    }

    @Override
    public DocumentResponse findById(Long id) {

        Document document = documentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Document not found with id: " + id));

        return documentMapper.toResponse(document);
    }

    @Override
    public DocumentResponse create(CreateDocumentRequest request) {

        Proyect proyect = proyectRepository.findById(request.getProyectId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Proyect not found with id: " + request.getProyectId()));

        Document document = documentMapper.toEntity(request);

        document.setProyect(proyect);

        document = documentRepository.save(document);

        return documentMapper.toResponse(document);
    }

    @Override
    public DocumentResponse update(Long id, UpdateDocumentRequest request) {

        Document document = documentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Document not found with id: " + id));

        Proyect proyect = proyectRepository.findById(request.getProyectId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Proyect not found with id: " + request.getProyectId()));

        documentMapper.updateEntity(request, document);

        document.setProyect(proyect);

        document = documentRepository.save(document);

        return documentMapper.toResponse(document);
    }

    @Override
    public void delete(Long id) {

        Document document = documentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Document not found with id: " + id));

        documentRepository.delete(document);
    }

}