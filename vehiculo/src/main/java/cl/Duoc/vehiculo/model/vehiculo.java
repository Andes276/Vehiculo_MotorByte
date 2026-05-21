package cl.Duoc.vehiculo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
//import jakarta.persistence.JoinColumn;
//import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
//import jakarta.persistence.OneToOne;
//import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;
import jakarta.persistence.GenerationType;
import jakarta.persistence.FetchType;

//se importan las anotaciones de lombok para generar los métodos getter, setter, constructor sin argumentos y constructor con argumentos.
@Entity 
@Setter 
@Getter 
@NoArgsConstructor 
@AllArgsConstructor


//se define la clase vehiculo con sus atributos y anotaciones para mapearla a una tabla en la base de datos.
public class Vehiculo {

    //constructor con argumentos para inicializar los atributos de la clase vehiculo.
    public Vehiculo(long id, String marca, String modelo, int ano, String color, String tipoCombustible) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.color = color;
        this.tipoCombustible = tipoCombustible;
    }



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;
    String marca;
    String modelo;
    @Column(name = "ano")
    int ano;
    String color;
    int kilometraje;
    String tipoCombustible; 

    @OneToMany( mappedBy = "vehiculo", fetch = FetchType.LAZY)
    List<HistoryVehiculo> history; // Relación con la entidad HistoryVehiculo   


}
