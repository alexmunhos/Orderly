package com.orderly.app.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.data.domain.Persistable;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serializable;
import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Nova entidade base para salvar no banco usando UUID como id.
 * Salva as datas em formato legível.
 * Usar timestamp como tipo de dado da coluna no banco.
 **/
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class JpaEntity implements Serializable, Persistable<UUID> {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue
    @Column(nullable = false, updatable = false)
    protected UUID id;

    @Column(nullable = false, updatable = false)
    private OffsetDateTime createdDate = OffsetDateTime.now();

    @Column(name = "last_modified_date", nullable = false)
    private OffsetDateTime lastModifiedDate = OffsetDateTime.now();

    @Column(name = "removed_date")
    private OffsetDateTime removedDate;

    public JpaEntity() {
        // Default constructor
    }

    @Override
    public UUID getId() {
        return this.id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public OffsetDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(OffsetDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public OffsetDateTime getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(OffsetDateTime lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public OffsetDateTime getRemovedDate() {
        return removedDate;
    }

    public void setRemovedDate(OffsetDateTime removedDate) {
        this.removedDate = removedDate;
    }

    @Override
    @JsonIgnore
    public boolean isNew() {
        return id == null;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        JpaEntity other = (JpaEntity) obj;
        return id != null && id.equals(other.id);
    }
}
