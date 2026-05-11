package evento_services.evento_services.Models.entities;


import java.util.Date;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


@Entity
@Table(name= "EVENTOS")
@Data
public class Eventos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_evento;

    @Column(nullable = false)
    private String nombre;
    
    @Column(nullable = false)
    private String deporte;
    
    @Column(nullable = false)
    private String liga;

    @Column(nullable = false)
    private String equipo_local;

    @Column(nullable = false)
    private String equipo_visitante;

    @Column(nullable = false)
    private Date fecha_inicio;

    @Column(nullable = false)
    private String estado;
    
}