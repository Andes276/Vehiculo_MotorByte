package cl.Duoc.vehiculo.repository;

import cl.Duoc.vehiculo.model.HistoryVehiculo;
import org.springframework.data.jpa.repository.JpaRepository;   

public interface HistoryVehiculoRepository extends JpaRepository<HistoryVehiculo, Long> {
}
