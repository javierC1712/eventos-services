package evento_services.evento_services.Repository;



import org.springframework.data.jpa.repository.JpaRepository;

import evento_services.evento_services.Models.entities.Eventos;



public interface EventoRepository extends JpaRepository<Eventos,Integer>{
    
}