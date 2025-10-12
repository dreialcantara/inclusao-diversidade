package inclusao_diversidade.controller;

import inclusao_diversidade.entity.VagaDiversa;
import inclusao_diversidade.exception.ResourceNotFoundException;
import inclusao_diversidade.service.VagaDiversaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vagas")
public class VagaDiversaController {

    @Autowired
    private VagaDiversaService service;

    @GetMapping
    public List<VagaDiversa> listarTodas() {
        return service.listarTodas();
    }

    @GetMapping("/{id}")
    public VagaDiversa buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vaga não encontrada com id: " + id));
    }

    @PostMapping
    public VagaDiversa salvar(@RequestBody VagaDiversa vaga) {
        return service.salvar(vaga);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        VagaDiversa vaga = service.buscarPorId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vaga não encontrada com id: " + id));
        service.deletar(id);
    }
}
