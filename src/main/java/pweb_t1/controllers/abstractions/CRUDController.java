package pweb_t1.controllers.abstractions;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import pweb_t1.services.abstractions.RepositoryService;

public abstract class CRUDController<TRequest, TResponse> {
	protected final RepositoryService<TRequest, TResponse> service;
	
	protected CRUDController(final RepositoryService<TRequest, TResponse> service) {
		this.service = service;
	}
	
	@GetMapping
	public ResponseEntity<List<TResponse>> getAllPaginated(final Pageable pageable) {
		List<TResponse> values = this.service.getAllPaginated(pageable);
		
		if (values.size() == 0) 
			return ResponseEntity
					.noContent()
					.build();
		
		return ResponseEntity.ok(values);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<TResponse> getSingleById(@PathVariable final Long id) {
		return this.service
				.getById(id)
				.map(value -> ResponseEntity.ok(value))
				.orElse(ResponseEntity.notFound().build());
	}
	
	@PostMapping
	public ResponseEntity<TResponse> post(@RequestBody final TRequest request) {
		return ResponseEntity.status(201).body(this.service.post(request));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<TResponse> put(@PathVariable final Long id, @RequestBody TRequest request) {
		return this.service
				.put(id, request)
				.map(value -> ResponseEntity.ok(value))
				.orElse(ResponseEntity.notFound().build());
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable final Long id) {
		return this.service.delete(id)
				.map(value -> ResponseEntity.noContent().<Void>build())
				.orElse(ResponseEntity.notFound().<Void>build());
	}
	
}
