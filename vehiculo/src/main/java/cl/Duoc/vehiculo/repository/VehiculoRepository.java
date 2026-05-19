package cl.Duoc.vehiculo.repository;

import cl.Duoc.vehiculo.model.vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;   

public interface VehiculoRepository extends JpaRepository<vehiculo, Long> {
} 
