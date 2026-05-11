package evento_services.evento_services.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import evento_services.evento_services.Models.entities.Eventos;
import evento_services.evento_services.Services.ServicesEventos;



@RestController
@RequestMapping("/eventos")
public class EventosController {
    @Autowired
    private ServicesEventos eventoservices;
    @GetMapping
    private List<Eventos> ListarEventos(){
        return eventoservices.listarEventos();
    }
}