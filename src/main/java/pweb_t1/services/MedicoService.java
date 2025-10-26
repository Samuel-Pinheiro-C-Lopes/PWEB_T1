package pweb_t1.services;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import pweb_t1.dtos.requests.MedicoRequestDTO;
import pweb_t1.dtos.responses.MedicoResponseDTO;
import pweb_t1.services.abstractions.RepositoryService;

@Service
public class MedicoService implements RepositoryService<MedicoRequestDTO, MedicoResponseDTO> {

	@Override
	public List<MedicoResponseDTO> getAllPaginated(final Pageable pageable) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Optional<MedicoResponseDTO> getById(final Long id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public MedicoResponseDTO post(final MedicoRequestDTO request) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Optional<MedicoResponseDTO> put(final Long id, final MedicoRequestDTO request) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public Optional<MedicoResponseDTO> delete(Long id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

}
