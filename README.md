 API de Tarefas com Spring Boot e MongoDB

Esta é uma API RESTful para gerenciamento de tarefas, construída com Spring Boot e MongoDB. Permite criar, listar, atualizar e excluir tarefas.

---

 Como executar

1. Certifique-se de ter o MongoDB rodando localmente (`mongodb://localhost:27017`)
2. Clone o projeto:
   ```bash
   git clone https://github.com/seu-usuario/api-tarefas-mongodb.git


Endpoints


Método	Caminho	         Descrição
GET	    /tarefas	       Lista todas as tarefas
GET	    /tarefas/{id}	   Busca tarefa por ID
POST	  /tarefas	       Cria nova tarefa
PUT	    /tarefas/{id}	   Atualiza tarefa existente
DELETE	/tarefas/{id}    Exclui tarefa

Exemplos de JSON para testes:
Criar tarefa (POST /tarefas)
{
  "titulo": "Estudar Spring Boot",
  "descricao": "Revisar conceitos de API REST",
  "dataConclusao": "2025-10-10",
  "status": "PENDENTE"
}


Atualizar tarefa (PUT /tarefas/{id})
{
  "titulo": "Atualizado",
  "descricao": "Nova descrição",
  "dataConclusao": "2025-10-15",
  "status": "CONCLUIDA"
}
