package com.projetogerenciamentodetarefas.repositoy;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetogerenciamentodetarefas.entity.ItemExecucao;

public interface ItemExecucaoRepository extends JpaRepository<ItemExecucao, Long>{

}
