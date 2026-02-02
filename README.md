# 📚 Material Escolar API

Uma API RESTful desenvolvida em Java com Spring Boot para auxiliar na gestão e organização de listas de materiais escolares. O sistema permite o cadastro de usuários e o controle individualizado de itens, incluindo quantidade, preço e status de compra.

---

## ✨ Funcionalidades

* **Gestão de Usuários**: Cadastro e login de usuários.
* **Controle de Materiais**: CRUD completo (Criar, Ler, Atualizar e Deletar) de itens.
* **Multi-usuário**: Cada usuário gerencia apenas a sua própria lista de materiais.
* **Cálculo Automático**: A API calcula automaticamente o valor total de cada item utilizando `BigDecimal` para precisão financeira.
* **Segurança**: Criptografia de senhas com `BCryptPasswordEncoder`.

## 🛠️ Tecnologias Utilizadas

* **Java 21**
* **Spring Boot 4.0.2**
* **Spring Data JPA**: Persistência de dados e mapeamento objeto-relacional.
* **Spring Security**: Configurações de segurança.
* **MySQL**: Banco de dados relacional.
* **Lombok**: Produtividade com anotações (Getters/Setters/Builders).
* **Jakarta Validation**: Validação rigorosa dos dados de entrada (DTOs).

## 🏗️ Estrutura do Projeto

O projeto segue uma arquitetura organizada em camadas:
* `controller`: Endpoints da API e manipulação de requisições HTTP.
* `business (service)`: Camada de lógica de negócio e regras de validação.
* `infrastructure.entity`: Entidades JPA que representam as tabelas no banco de dados.
* `infrastructure.repository`: Interfaces Spring Data para comunicação com o MySQL.
* `dto`: Records Java para transferência de dados segura e eficiente.

## 🚀 Como Executar

1.  **Clone o repositório**:
    ```bash
    git clone [https://github.com/azeguti44-bit/material-escolar.git](https://github.com/azeguti44-bit/material-escolar.git)
    ```
2.  **Configure o Banco de Dados**:
    No arquivo `src/main/resources/application.properties`, ajuste as credenciais do seu MySQL:
    ```properties
    spring.datasource.url=jdbc:mysql://localhost:3306/material_escolar_db
    spring.datasource.username=seu_usuario
    spring.datasource.password=sua_senha
    ```

3.  **Compile e execute**:
    ```bash
    mvn spring-boot:run
    ```

## 📍 Principais Endpoints

### 👤 Usuários
| Método | Endpoint | Descrição |
| :--- | :--- | :--- |
| `POST` | `/usuarios/cadastro` | Registra um novo usuário |
| `POST` | `/usuarios/login` | Realiza login do usuário |

### 📝 Itens Escolares
| Método | Endpoint | Descrição |
| :--- | :--- | :--- |
| `POST` | `/ItemEscolar/{usuarioId}` | Adiciona material para um usuário |
| `GET` | `/ItemEscolar/{usuarioId}` | Lista todos os materiais do usuário |
| `GET` | `/ItemEscolar/{material}/{usuarioId}` | Busca material específico por nome |
| `PUT` | `/ItemEscolar/{usuarioId}/{id}` | Atualiza dados do material |
| `DELETE` | `/ItemEscolar/{email}/{material}` | Remove material da lista |

---

> **Nota**: No momento, a API está configurada com `anyRequest().permitAll()`
> para facilitar os testes de integração. Em versões futuras, será implementada a autenticação via JWT.

---
Desenvolvido por [azeguti44-bit](https://github.com/azeguti44-bit)
