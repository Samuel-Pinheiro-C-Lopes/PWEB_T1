package pweb_t1.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pweb_t1.controllers.abstractions.CRUDController;
import pweb_t1.dtos.requests.PacienteRequestDTO;
import pweb_t1.dtos.responses.PacienteResponseDTO;
import pweb_t1.services.PacienteService;

@RestController
@RequestMapping("/paciente")
public class PacienteController extends CRUDController<PacienteRequestDTO, PacienteResponseDTO>{
	@Autowired
	protected PacienteController(final PacienteService service) {
		super(service);
	}
}
