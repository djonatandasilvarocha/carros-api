package br.com.senac.api.repositorios;

import br.com.senac.api.entidades.Carros;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarrosRepositorio
        extends JpaRepository<Carros, Long> {
}
