package com.inventario_backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "ordenes")

public class ordenesEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tipo_orden", nullable = false)
    private String tipoOrden;

    @Column(name = "fecha", nullable = false)
    private LocalDateTime fecha;

    @Column(name = "estado", nullable = false, length = 50, columnDefinition = "varchar(50) default 'PENDIENTE'")
    private String estado = "PENDIENTE";

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_usuario", nullable = false)
    private usuarioEntity usuario;

    @OneToMany(mappedBy = "orden", fetch = FetchType.LAZY)
    private List<detallesOrdenesEntity> detalles = new ArrayList<>();

    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_modificacion", nullable = false)
    private LocalDateTime fechaModificacion;

    @PrePersist
    void prePersist() {
        LocalDateTime now = LocalDateTime.now();
        if (this.fecha == null) this.fecha = now;
        this.fechaCreacion = now;
        this.fechaModificacion = now;
    }

    @PreUpdate
    void preUpdate() {
        this.fechaModificacion = LocalDateTime.now();
    }
}
