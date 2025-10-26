package pweb_t1.repositories;

import pweb_t1.models.Paciente;
import pweb_t1.repositories.abstractions.EntityRepository;

import org.springframework.stereotype.Repository;

@Repository
public interface PacienteRepository extends EntityRepository<Paciente>{

}
