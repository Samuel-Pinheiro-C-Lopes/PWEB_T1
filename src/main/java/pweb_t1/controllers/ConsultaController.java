package pweb_t1.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pweb_t1.controllers.abstractions.CRUDController;
import pweb_t1.dtos.requests.ConsultaRequestDTO;
import pweb_t1.dtos.responses.ConsultaResponseDTO;
import pweb_t1.services.ConsultaService;

@RestController
@RequestMapping("/consulta")
public class ConsultaController extends CRUDController<ConsultaRequestDTO, ConsultaResponseDTO>{
	@Autowired
	protected ConsultaController(final ConsultaService service) {
		super(service);
	}
}
