package com.djongjukung.repository;

import com.djongjukung.entity.ExampleEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class ExampleRepository implements PanacheRepository<ExampleEntity> {

    public List<ExampleEntity> findByName(String name) {
        return list("name", name);
    }
}

