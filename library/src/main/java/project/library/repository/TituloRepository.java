package project.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import project.library.entity.Titulo;

import java.util.Optional;

public interface TituloRepository extends JpaRepository<Titulo,Long> {

}
