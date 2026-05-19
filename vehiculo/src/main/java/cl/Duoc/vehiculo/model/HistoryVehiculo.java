package cl.Duoc.vehiculo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;  


@Entity
@Table(name = "history_vehiculo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class HistoryVehiculo {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;
    String descripcion;   
    
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehiculo_id")
    vehiculo vehiculo; // Relación con la entidad Vehiculo  

}
