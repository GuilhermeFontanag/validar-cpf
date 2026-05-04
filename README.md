O validador de cpf
Possui como finalidade verificar por meio de validadores iniciais e calculos se o cpf é valido ou não de maneira simples Seguindo as normas da receita federal. sendo usado em sua estrutura como um todo o java como linguagem de programação. 

*pacotes importados:* 

java.util.regex.Pattern;

*Funcionalidades:* 

Remoção de espaços: Limpa a entrada do usuário removendo espaços em branco no início e no fim. 

Bloqueio de sequências repetidas: Utiliza Expressões Regulares (Regex) para identificar e rejeitar CPFs com todos os dígitos iguais (ex: 111.111.111-11), que são válidos no cálculo, mas inválidos na prática. 

Validação de tamanho: Verifica se o usuário digitou exatamente 11 dígitos. 

Cálculo de Dígitos Verificadores: Implementa o algoritmo de Módulo 11 para validar o primeiro e o segundo dígito de controle.

*Pré-requisitos:*

Ter o JDK2025 (Java Development Kit) instalado.

*O validador segue os seguintes passos:*

Entrada: Lê o CPF apenas com números. 

Filtros iniciais: Checa se o campo está vazio, se tem 11 caracteres ou se é uma sequência repetida. 

Cálculo do 1º Dígito: Multiplica os 9 primeiros dígitos por pesos decrescentes de 10 a 2 e aplica a regra do resto da divisão por 11. 

Cálculo do 2º Dígito: Multiplica os 10 primeiros dígitos (incluindo o recém-calculado) por pesos de 11 a 2.

Verificação Final: Compara os resultados obtidos com os dígitos informados pelo usuário.
