# JAVA04 - Arquivos CSV e persistência

Continuação do Sistema de Projetos e Portfólio da JAVA03, com Java 21 e sem bibliotecas externas.

## Estrutura
- `src/model/Projeto.java`: entidade preservada.
- `src/service/ProjetoService.java`: operações da aula 03 e métodos `carregar()` e `salvar()`.
- `src/dao/ProjetoCSV.java`: leitura e escrita do CSV.
- `src/Main.java`: teste de leitura, cadastro e gravação.
- `dados/projetos.csv`: três projetos iniciais, para testar a recuperação.

## Executar
Abra o terminal **dentro de SistemaProjetos** (caminhos relativos dependem disso).

```bash
javac -encoding UTF-8 -d out src/model/Projeto.java src/dao/ProjetoCSV.java src/service/ProjetoService.java src/Main.java
java -cp out Main
java -cp out Main
```

Na primeira execução, três projetos são carregados e o projeto 4 é gravado. Na segunda, os quatro são recuperados e nenhum é duplicado. Confira `dados/projetos.csv`.

## Atividades práticas
1. Abra o CSV e identifique o cabeçalho e as cinco colunas.
2. Execute duas vezes para comprovar a persistência.
3. Teste a busca pelo ID 999.
4. Para experimentar alterações e exclusões, utilize `alterarStatus(1, "Concluído")` ou `removerPorId(2)` e depois `salvar()`. Faça uma cópia do CSV antes de testar.

## Limites didáticos
- O delimitador é `;`. Os campos não podem conter `;` ou quebras de linha; a gravação rejeita esses valores.
- A leitura verifica cabeçalho, número de campos, ID e duplicações, mas não implementa CSV completo com aspas.
- O arquivo é regravado integralmente. Não há transações nem controle de acesso concorrente. Isso será relevante quando introduzirmos a API.
- A gravação ainda é explícita por `salvar()`. O CRUD da aula 05 poderá automatizar o processo.
