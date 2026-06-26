package microservicios.Inventario.Model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table (name = "inventario")
@Data
@NoArgsConstructor
@AllArgsConstructor


public class Inventario {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id_producto;

    @Column (nullable = false, length = 50)
    private String nombre;

    @Column (nullable = false, length = 50)
    private double precio;

    @Column (nullable = false)
    private Integer stock;

}
