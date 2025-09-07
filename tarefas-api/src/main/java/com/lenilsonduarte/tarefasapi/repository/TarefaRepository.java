package com.lenilsonduarte.tarefasapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.lenilsonduarte.tarefasapi.model.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}
