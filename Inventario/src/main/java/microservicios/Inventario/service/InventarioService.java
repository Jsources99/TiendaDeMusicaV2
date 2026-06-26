package microservicios.Inventario.service;

import jakarta.transaction.Transactional;
import microservicios.Inventario.Model.Inventario;
import microservicios.Inventario.repository.InventarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
@Transactional
public class InventarioService {

    private final InventarioRepository inventarioRepository;

    //metodo para obtener todos del inventario
    public List<Inventario> findAll() {
        return inventarioRepository.findAll();
    }

    //metodo para encontrar por Id
    public Optional<Inventario> findById(Long id_producto) {
        return inventarioRepository.findById(id_producto);
    };

    //metodo para crear
    public Inventario save(Inventario inventario) {
        return inventarioRepository.save(inventario);
    }


    public Inventario update(Inventario inventario) {
        if (!inventarioRepository.existsById(inventario.getId_producto())) {
            throw new RuntimeException("No existe el producto");
        }
        return inventarioRepository.save(inventario);
    }

    //metodo para borrar por Id
    public void delete(Long id) {
        inventarioRepository.deleteById(id);
    }

    public List<Inventario> saveAll(List<Inventario> lista) {
        return inventarioRepository.saveAll(lista);
    }

}
