package com.djongjukung.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "example", schema = "djong_jukung")
public class ExampleEntity extends BaseEntity {

    @Column(name = "name", nullable = false)
    public String name;

    @Column(name = "description")
    public String description;
}

