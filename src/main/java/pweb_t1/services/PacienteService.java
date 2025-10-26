package pweb_t1.services;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import pweb_t1.dtos.requests.PacienteRequestDTO;
import pweb_t1.dtos.responses.PacienteResponseDTO;
import pweb_t1.services.abstractions.RepositoryService;

@Service
public class PacienteService implements RepositoryService<PacienteRequestDTO, PacienteResponseDTO> {

	@Override
	public List<PacienteResponseDTO> getAllPaginated(final Pageable pageable) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Optional<PacienteResponseDTO> getById(final Long id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public PacienteResponseDTO post(final PacienteRequestDTO request) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Optional<PacienteResponseDTO> put(final Long id, final PacienteRequestDTO request) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public Optional<PacienteResponseDTO> delete(Long id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

}
