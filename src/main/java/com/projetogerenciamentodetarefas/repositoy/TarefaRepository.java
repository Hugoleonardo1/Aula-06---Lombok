package com.projetogerenciamentodetarefas.repositoy;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetogerenciamentodetarefas.entity.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long>{

}
