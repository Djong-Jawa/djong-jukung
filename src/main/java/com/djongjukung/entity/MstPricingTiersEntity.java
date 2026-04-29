package com.djongjukung.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "mst_pricing_tiers", schema = "djong_jukung")
public class MstPricingTiersEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @JsonProperty("created_at")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "created_at", updatable = false)
    public LocalDateTime createdAt;

    @JsonProperty("updated_at")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "updated_at")
    public LocalDateTime updatedAt;

    @JsonProperty("product_id")
    @Column(name = "product_id", nullable = false)
    public Integer productId;

    @JsonProperty("pr_valid_min")
    @Column(name = "pr_valid_min", nullable = false)
    public Integer prValidMin;

    @JsonProperty("pr_valid_max")
    @Column(name = "pr_valid_max", nullable = false)
    public Integer prValidMax;

    @JsonProperty("created_by")
    @Column(name = "created_by")
    public String createdBy;

    @JsonProperty("updated_by")
    @Column(name = "updated_by")
    public String updatedBy;

    @JsonProperty("is_active")
    @Column(name = "is_active", nullable = false)
    public Boolean isActive;

    @Column(name = "rate")
    public Integer rate;

    @Column(name = "currency")
    public Integer currency;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
