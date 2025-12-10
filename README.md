# Projeto Integrado - Gestão de Produtos

Este projeto foi desenvolvido como requisito avaliativo, demonstrando o uso de estruturas de dados (Árvore ABB, MergeSort), POO Avançada (Polimorfismo, Generics, Interfaces) e Reflection.

## Descrição do Tema
O sistema simula uma gestão de produtos de E-commerce, classificando-os em Eletrônicos (com voltagem) e Perecíveis/Alimentícios (com validade).

## Tecnologias e Conceitos Aplicados
- **Árvore Binária de Busca (ABB):** Indexação e busca rápida por ID, com operações de inserção, remoção e percurso em ordem.
- **MergeSort:** Algoritmo recursivo de ordenação (divide e conquista) para ordenação personalizada (ex: por Preço).
- **Generics:** Classes e interfaces reutilizáveis (`Arvore<K,V>`, `RepositorioHash<T,ID>`).
- **Polimorfismo:** Hierarquia de classes (Produto → ProdutoEletronico, ProdutoPerecivel) com método abstrato.
- **Reflection:** Leitura de anotação personalizada `@InfoAutor` em tempo de execução.
- **Repositório Hash:** Implementação de CRUD completo usando HashMap com Function para extração de ID.
- **Exceptions:** Tratamento robusto com `NegocioException` para regras de negócio (ex: chave duplicada).

## Como Compilar e Executar

Certifique-se de ter o JDK instalado (Java 8 ou superior).

1. Abra o terminal na raiz do projeto.
2. Compile o código:
   ```bash
   mkdir -p bin
   javac -d bin -sourcepath src src/projeto/app/Main.java
   ```
3. Execute a aplicação:
   ```bash
   java -cp bin projeto.app.Main
   ```

## Estrutura do Projeto
- `projeto.model`: Classes de domínio (Produto abstrata, ProdutoEletronico, ProdutoPerecivel).
- `projeto.estruturas`: Implementações de Árvore Binária de Busca e MergeSort.
- `projeto.repositorio`: Interface Repositorio e implementação RepositorioHash com HashMap.
- `projeto.annotation`: Anotação personalizada `@InfoAutor` para metadados.
- `projeto.exception`: Exceção personalizada `NegocioException` para regras de negócio.
- `projeto.app`: Classe Main com demonstração de todas as funcionalidades.


