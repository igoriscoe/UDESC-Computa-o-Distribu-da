# Projeto Computação Distribuída

Este é um projeto Java criado com Maven para a disciplina de Computação Distribuída.

## Estrutura do Projeto

```
projeto-computacao-distribuida/
├── pom.xml                     # Arquivo de configuração do Maven
├── README.md                   # Documentação do projeto
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/projeto/
│   │   │       ├── Main.java           # Classe principal
│   │   │       └── Calculadora.java    # Classe de exemplo
│   │   └── resources/              # Recursos do projeto
│   └── test/
│       ├── java/
│       │   └── com/example/projeto/
│       │       └── CalculadoraTest.java # Testes unitários
│       └── resources/              # Recursos de teste
```

## Tecnologias Utilizadas

- **Java 17**: Linguagem de programação
- **Maven**: Sistema de build e gerenciamento de dependências
- **JUnit 5**: Framework para testes unitários

## Como Executar

### Pré-requisitos
- Java 17 ou superior
- Maven 3.6 ou superior

### Compilar o projeto
```bash
mvn compile
```

### Executar os testes
```bash
mvn test
```

### Executar a aplicação
```bash
mvn exec:java -Dexec.mainClass="com.example.projeto.Main"
```

### Criar JAR executável
```bash
mvn package
```

Após executar o comando acima, um JAR executável será criado em `target/projeto-computacao-distribuida-1.0.0.jar`.

Para executar o JAR:
```bash
java -jar target/projeto-computacao-distribuida-1.0.0.jar
```

## Comandos Maven Úteis

- `mvn clean`: Limpa os arquivos de build
- `mvn compile`: Compila o código fonte
- `mvn test`: Executa os testes
- `mvn package`: Cria o JAR do projeto
- `mvn clean compile`: Limpa e compila
- `mvn clean test`: Limpa e executa os testes
- `mvn clean package`: Limpa e cria o JAR

## Desenvolvimento

### Adicionando Dependências

Para adicionar novas dependências, edite o arquivo `pom.xml` na seção `<dependencies>`. Por exemplo:

```xml
<dependency>
    <groupId>com.fasterxml.jackson.core</groupId>
    <artifactId>jackson-core</artifactId>
    <version>2.15.2</version>
</dependency>
```

### Estrutura de Pacotes

- `com.example.projeto`: Pacote principal com as classes da aplicação
- Testes devem seguir a mesma estrutura de pacotes em `src/test/java`

## Autor

Projeto criado para a disciplina de Computação Distribuída - UDESC