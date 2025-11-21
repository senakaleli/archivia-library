package com.senakaleli.archivia_library.config;

import com.senakaleli.archivia_library.enums.Role;
import com.senakaleli.archivia_library.model.User;
import com.senakaleli.archivia_library.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {

        if (!userRepository.existsByRole(Role.ADMIN)) {
            log.info("Sistemde ADMIN kullanıcısı bulunamadı. Varsayılan ADMIN oluşturuluyor...");

            var adminUser = User.builder()
                    .username("admin")
                    .email("admin@archivia.com")
                    .password(passwordEncoder.encode("admin123"))
                    .role(Role.ADMIN)
                    .isEnabled(true)
                    .isAccountNonExpired(true)
                    .isAccountNonLocked(true)
                    .isCredentialsNonExpired(true)
                    .build();

            userRepository.save(adminUser);
            log.info("Varsayılan ADMIN kullanıcısı ('admin' / 'admin123') oluşturuldu.");
        } else {
            log.info("Sistemde ADMIN kullanıcısı zaten mevcut.Oluşturma işlemi atlandı.");
        }
    }
}
