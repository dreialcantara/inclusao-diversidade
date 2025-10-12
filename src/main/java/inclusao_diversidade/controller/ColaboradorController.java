package inclusao_diversidade.controller;

import inclusao_diversidade.entity.Colaborador;
import inclusao_diversidade.exception.ResourceNotFoundException;
import inclusao_diversidade.service.ColaboradorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/colaboradores")
public class ColaboradorController {

    @Autowired
    private ColaboradorService service;

    @GetMapping
    public List<Colaborador> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Colaborador buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Colaborador não encontrado com id: " + id));
    }

    @PostMapping
    public Colaborador salvar(@RequestBody Colaborador colaborador) {
        return service.salvar(colaborador);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        Colaborador colaborador = service.buscarPorId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Colaborador não encontrado com id: " + id));
        service.deletar(id);
    }
}
