package microservicios.Inventario.Config;

import lombok.RequiredArgsConstructor;
import microservicios.Inventario.Model.Inventario;
import microservicios.Inventario.repository.InventarioRepository;
import net.datafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final InventarioRepository inventarioRepository;

    @Override
    public void run(String... args) {
        if (inventarioRepository.count() > 0) return;

        Faker faker = new Faker();

        // Productos fijos del negocio
        String[] instrumentos = {
            "Guitarra Eléctrica", "Bajo", "Batería", "Micrófono",
            "Teclado", "Amplificador", "Violín", "Trompeta",
            "Saxofón", "Ukulele"
        };

        for (String instrumento : instrumentos) {
            Inventario producto = new Inventario(
                    null,
                    instrumento,
                    faker.number().randomDouble(0, 50000, 1000000),
                    faker.number().numberBetween(1, 20)
            );
            inventarioRepository.save(producto);
        }

        System.out.println("10 productos cargados con DataFaker");
    }
}
