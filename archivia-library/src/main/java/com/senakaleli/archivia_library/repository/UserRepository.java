package com.senakaleli.archivia_library.repository;

import com.senakaleli.archivia_library.enums.Role;
import com.senakaleli.archivia_library.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    boolean existsByRole(Role role);

    boolean existsByEmail(String email);

}
