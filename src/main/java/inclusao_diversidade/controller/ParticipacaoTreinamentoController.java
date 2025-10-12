package inclusao_diversidade.controller;

import inclusao_diversidade.entity.ParticipacaoTreinamento;
import inclusao_diversidade.exception.ResourceNotFoundException;
import inclusao_diversidade.service.ParticipacaoTreinamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/participacoes")
public class ParticipacaoTreinamentoController {

    @Autowired
    private ParticipacaoTreinamentoService service;

    @GetMapping
    public List<ParticipacaoTreinamento> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public ParticipacaoTreinamento buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Participação em treinamento não encontrada com id: " + id));
    }

    @PostMapping
    public ParticipacaoTreinamento salvar(@RequestBody ParticipacaoTreinamento participacao) {
        return service.salvar(participacao);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        ParticipacaoTreinamento participacao = service.buscarPorId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Participação em treinamento não encontrada com id: " + id));
        service.deletar(id);
    }
}
