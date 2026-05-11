package evento_services.evento_services.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import evento_services.evento_services.Models.entities.Eventos;
import evento_services.evento_services.Repository.EventoRepository;



@Service
public class ServicesEventos {

    @Autowired
    private EventoRepository eventorepository;

    
    public List<Eventos> listarEventos() {
        return eventorepository.findAll(); 
    }
}