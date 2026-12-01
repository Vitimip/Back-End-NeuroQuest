package com.senai.vitor.bejogoia.repository;
import com.senai.vitor.bejogoia.entity.Interacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Repositório Spring Data JPA para persistência e consultas analíticas das interações.
 */
@Repository
public interface InteracaoRepository extends JpaRepository<Interacao, UUID> {

    List<Interacao> findBySessaoIdOrderByDataHoraAsc(String sessaoId);

    List<Interacao> findByPeriodoHistoricoOrderByDataHoraDesc(Integer periodoHistorico);

    long countByAcertouTrue();

    @Query("SELECT COUNT(DISTINCT i.sessaoId) FROM Interacao i")
    long countDistinctSessoes();
}
