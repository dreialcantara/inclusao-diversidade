package inclusao_diversidade.service;

import inclusao_diversidade.entity.VagaDiversa;
import inclusao_diversidade.repository.VagaDiversaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VagaDiversaService {

    @Autowired
    private VagaDiversaRepository repository;

    public List<VagaDiversa> listarTodas() {
        return repository.findAll();
    }

    public Optional<VagaDiversa> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public VagaDiversa salvar(VagaDiversa vaga) {
        return repository.save(vaga);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
