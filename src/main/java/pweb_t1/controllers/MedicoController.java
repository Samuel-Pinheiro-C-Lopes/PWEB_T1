package pweb_t1.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pweb_t1.controllers.abstractions.CRUDController;
import pweb_t1.dtos.requests.MedicoRequestDTO;
import pweb_t1.dtos.responses.MedicoResponseDTO;
import pweb_t1.services.MedicoService;

@RestController
@RequestMapping("/medico")
public class MedicoController extends CRUDController<MedicoRequestDTO, MedicoResponseDTO> {
	@Autowired
	public MedicoController(final MedicoService medicoService) {
		super(medicoService);
	}
}
