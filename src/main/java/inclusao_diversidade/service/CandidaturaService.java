package inclusao_diversidade.service;

import inclusao_diversidade.entity.Candidatura;
import inclusao_diversidade.repository.CandidaturaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CandidaturaService {

    @Autowired
    private CandidaturaRepository repository;

    public List<Candidatura> listarTodas() {
        return repository.findAll();
    }

    public Optional<Candidatura> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Candidatura salvar(Candidatura candidatura) {
        return repository.save(candidatura);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
