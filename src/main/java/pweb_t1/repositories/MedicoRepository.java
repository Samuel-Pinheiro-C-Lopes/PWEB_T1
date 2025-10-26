package pweb_t1.repositories;

import org.springframework.stereotype.Repository;

import pweb_t1.models.Medico;
import pweb_t1.repositories.abstractions.EntityRepository;

@Repository
public interface MedicoRepository extends EntityRepository<Medico>{

}
