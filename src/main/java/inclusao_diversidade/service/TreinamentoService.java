package inclusao_diversidade.service;

import inclusao_diversidade.entity.Treinamento;
import inclusao_diversidade.repository.TreinamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TreinamentoService {

    @Autowired
    private TreinamentoRepository repository;

    public List<Treinamento> listarTodos() {
        return repository.findAll();
    }

    public Optional<Treinamento> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Treinamento salvar(Treinamento treinamento) {
        return repository.save(treinamento);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
