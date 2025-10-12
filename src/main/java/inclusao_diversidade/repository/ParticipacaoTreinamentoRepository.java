package inclusao_diversidade.repository;

import inclusao_diversidade.entity.ParticipacaoTreinamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParticipacaoTreinamentoRepository extends JpaRepository<ParticipacaoTreinamento, Long> {
}
