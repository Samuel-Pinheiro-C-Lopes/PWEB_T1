package pweb_t1.services;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import pweb_t1.dtos.requests.ConsultaRequestDTO;
import pweb_t1.dtos.responses.ConsultaResponseDTO;
import pweb_t1.services.abstractions.RepositoryService;

@Service
public class ConsultaService implements RepositoryService<ConsultaRequestDTO, ConsultaResponseDTO>  {

	@Override
	public List<ConsultaResponseDTO> getAllPaginated(Pageable pageable) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Optional<ConsultaResponseDTO> getById(final Long id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public ConsultaResponseDTO post(ConsultaRequestDTO request) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Optional<ConsultaResponseDTO> put(Long id, ConsultaRequestDTO request) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public Optional<ConsultaResponseDTO> delete(Long id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

}
