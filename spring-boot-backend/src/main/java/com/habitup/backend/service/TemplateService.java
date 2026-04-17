package com.habitup.backend.service;

import com.habitup.backend.model.Template;
import com.habitup.backend.repository.TemplateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TemplateService {

    @Autowired
    private TemplateRepository repo;

    public List<Template> getAllTemplates() {
        return repo.findAll();
    }
}