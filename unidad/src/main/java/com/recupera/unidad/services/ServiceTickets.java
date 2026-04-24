package com.recupera.unidad.services;


import com.recupera.unidad.models.BeanTicket;
import com.recupera.unidad.models.BeanUsuario;
import com.recupera.unidad.models.RepositoryTicket;
import com.recupera.unidad.models.RepositoryUsuario;
import org.springframework.stereotype.Service;

@Service
public class ServiceTickets {
    private RepositoryUsuario repositoryUsuario;
    private RepositoryTicket repositoryTicket;

    public ServiceTickets(RepositoryUsuario repositoryUsuario) {
        this.repositoryUsuario = repositoryUsuario;
    }

    public ServiceTickets(RepositoryTicket repositoryTicket) {
        this.repositoryTicket = repositoryTicket;
    }

    public BeanTicket crearticket(Long idusuario, String descripcion, String prioridad) {

        BeanUsuario usuario = repositoryUsuario.findById(idusuario).get();

        if (!usuario.isActivo()) {
            throw new RuntimeException("error tu usuario no esta activo");
        }

        if (descripcion.isEmpty()) {
            throw new RuntimeException("valida tu info");
        }

        BeanTicket ticket = new BeanTicket();
        ticket.setDescripcion(descripcion);
        ticket.setPrioridad(prioridad);
        ticket.setEstado("ABIERTO");

        return repositoryTicket.save(ticket);
    }

    public void actualizarTicket(Long ticketid) {
        BeanTicket ticket = repositoryTicket.findById(ticketid).get();
        String estadoActual = ticket.getEstado();

        if (estadoActual.equals("abierto")) {
            ticket.setEstado("ENprocesoO");
        } else if (estadoActual.equals("ENproceso")) {
            ticket.setEstado("cerrado");
        } else if (estadoActual.equals("cerrado")) {
            throw new RuntimeException("no puedes modificar");
        }


        repositoryTicket.save(ticket);
    }


    public void desactivarUsuario(Long usuarioId) {
        BeanUsuario usuario = repositoryUsuario.findById(usuarioId).get();
        usuario.setActivo(false);
        repositoryUsuario.save(usuario);
    }

}




