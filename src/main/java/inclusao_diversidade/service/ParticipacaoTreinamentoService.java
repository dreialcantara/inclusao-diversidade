package inclusao_diversidade.service;

import inclusao_diversidade.entity.ParticipacaoTreinamento;
import inclusao_diversidade.repository.ParticipacaoTreinamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ParticipacaoTreinamentoService {

    @Autowired
    private ParticipacaoTreinamentoRepository repository;

    public List<ParticipacaoTreinamento> listarTodos() {
        return repository.findAll();
    }

    public Optional<ParticipacaoTreinamento> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public ParticipacaoTreinamento salvar(ParticipacaoTreinamento participacao) {
        return repository.save(participacao);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
