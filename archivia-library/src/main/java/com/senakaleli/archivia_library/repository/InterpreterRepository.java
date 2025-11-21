package com.senakaleli.archivia_library.repository;

import com.senakaleli.archivia_library.model.Author;
import com.senakaleli.archivia_library.model.Interpreter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InterpreterRepository extends JpaRepository<Interpreter, Long> {
    List<Interpreter> findByNameContainingIgnoreCase(String name);
}
