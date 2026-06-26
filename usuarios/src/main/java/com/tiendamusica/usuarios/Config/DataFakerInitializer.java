package com.tiendamusica.usuarios.Config;

import com.tiendamusica.usuarios.Entity.UserEntity;
import com.tiendamusica.usuarios.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import net.datafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
@RequiredArgsConstructor
public class DataFakerInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) return;

        Faker faker = new Faker();

        for (int i = 0; i < 10; i++) {
            UserEntity user = UserEntity.builder()
                    .username(faker.internet().username())
                    .email(faker.internet().emailAddress())
                    .password(passwordEncoder.encode("password123"))
                    .build();
            userRepository.save(user);
        }
        System.out.println("10 usuarios de prueba generados con DataFaker");
    }
}
