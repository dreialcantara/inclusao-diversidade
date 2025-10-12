package inclusao_diversidade.controller;

import inclusao_diversidade.entity.Treinamento;
import inclusao_diversidade.exception.ResourceNotFoundException;
import inclusao_diversidade.service.TreinamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/treinamentos")
public class TreinamentoController {

    @Autowired
    private TreinamentoService service;

    @GetMapping
    public List<Treinamento> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Treinamento buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Treinamento não encontrado com id: " + id));
    }

    @PostMapping
    public Treinamento salvar(@RequestBody Treinamento treinamento) {
        return service.salvar(treinamento);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        Treinamento treinamento = service.buscarPorId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Treinamento não encontrado com id: " + id));
        service.deletar(id);
    }
}
