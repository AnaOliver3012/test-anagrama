# Gerador de Anagramas
![alt text](image.png)

## Visão Geral

Este projeto é uma aplicação full stack para geração de anagramas, composta por um back-end em Java (Spring Boot) e um front-end em Angular. O usuário informa letras (a, b ou c) e recebe todos os anagramas possíveis.

## Tecnologias Utilizadas

- **Back-end:** Java, Spring Boot
- **Front-end:** Angular
- **Comunicação:** REST API

## Como Executar

### Back-end
1. Acesse a pasta `server/anagrama`.
2. Execute o comando:
	```bash
	./mvnw spring-boot:run
	```

### Front-end
1. Acesse a pasta `front`.
2. Instale as dependências:
	```bash
	npm install
	```
3. Inicie o servidor Angular:
	```bash
	 npx ng serve --proxy-config proxy.conf.json
	```
4. Acesse ` http://localhost:57191/` no navegador.

## Estrutura do Projeto

- `server/anagrama`: Código do back-end (Java/Spring Boot)
- `front`: Código do front-end (Angular)

## Exemplo de Uso

1. Digite letras (apenas a, b ou c) no campo do formulário.
2. Clique em "Gerar".
3. Veja a lista de anagramas possíveis.

![Exemplo de tela](./src/assets/anagrama-print.png)

> Substitua o arquivo `src/assets/anagrama-print.png` por um print real da tela do front-end.

## Detalhes Técnicos

### Back-end
- O endpoint `/api/v1/anagrams?input=abc` retorna todos os anagramas possíveis da palavra informada.
- Validações: aceita apenas letras a, b ou c.
- Arquitetura em camadas (Controller, Service, Repository, Domain).

### Front-end
- Formulário para entrada de letras.
- Exibe erros de validação e loading.
- Consome a API REST do back-end.

---

Desenvolvido por Renan.
