package com.recupera.unidad.models;


import jakarta.persistence.*;
import lombok.Data;


@Entity
@Data
@Table(name = "ticket")
public class BeanTicket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String descripcion;
    private String estado;
    private String prioridad;


    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private BeanUsuario usuario;

}
