package com.mongoDB.tarefas.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.mongoDB.tarefas.model.Tarefa;

public interface TarefaRepository extends MongoRepository<Tarefa, String> {
}
