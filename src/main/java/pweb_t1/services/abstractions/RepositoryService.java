package pweb_t1.services.abstractions;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;

public interface RepositoryService<TRequest, TResponse> {
	List<TResponse> getAllPaginated(Pageable pageable);
	Optional<TResponse> getById(Long id);
	TResponse post(TRequest request);
	Optional<TResponse> put(Long id, TRequest request);
	Optional<TResponse> delete(Long id);
}
