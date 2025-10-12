package inclusao_diversidade.controller;

import inclusao_diversidade.entity.Candidatura;
import inclusao_diversidade.service.CandidaturaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import inclusao_diversidade.exception.ResourceNotFoundException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/candidaturas")
public class CandidaturaController {

    @Autowired
    private CandidaturaService service;

    @GetMapping
    public List<Candidatura> listarTodas() {
        return service.listarTodas();
    }

    @GetMapping("/{id}")
    public Candidatura buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Candidatura não encontrada com id: " + id));
    }

    @PostMapping
    public Candidatura salvar(@RequestBody Candidatura candidatura) {
        return service.salvar(candidatura);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        Candidatura candidatura = service.buscarPorId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Candidatura não encontrada com id: " + id));
        service.deletar(id);
    }

}
