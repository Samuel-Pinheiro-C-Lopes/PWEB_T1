package pweb_t1.repositories.abstractions;

import org.springframework.data.jpa.repository.JpaRepository;

import pweb_t1.models.abstractions.Identificable;

public interface EntityRepository<T extends Identificable> extends JpaRepository<T, Long> { }
