# Novo Projeto Maven

Este é um novo projeto Java criado com Maven dentro do workspace de Computação Distribuída.

## Estrutura do Projeto

```
projeto-novo/
├── pom.xml                     # Arquivo de configuração do Maven
├── README.md                   # Documentação do projeto
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/novoprojeto/
│   │   │       ├── App.java            # Classe principal
│   │   │       └── Servico.java        # Classe de serviço
│   │   └── resources/              # Recursos do projeto
│   └── test/
│       ├── java/
│       │   └── com/example/novoprojeto/
│       │       └── ServicoTest.java    # Testes unitários
│       └── resources/              # Recursos de teste
```

## Tecnologias Utilizadas

- **Java 17**: Linguagem de programação
- **Maven**: Sistema de build e gerenciamento de dependências
- **JUnit 5**: Framework para testes unitários

## Como Executar

### Navegue para o diretório do projeto
```bash
cd projeto-novo
```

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
mvn exec:java -Dexec.mainClass="com.example.novoprojeto.App"
```

### Criar JAR executável
```bash
mvn package
```

## Funcionalidades

- **App.java**: Classe principal que demonstra o uso do serviço
- **Servico.java**: Classe com métodos utilitários (processar, calcular comprimento, inverter)
- **ServicoTest.java**: Testes unitários completos para validar as funcionalidades

## Comandos Maven Úteis

- `mvn clean`: Limpa os arquivos de build
- `mvn compile`: Compila o código fonte
- `mvn test`: Executa os testes
- `mvn package`: Cria o JAR do projeto
- `mvn clean compile`: Limpa e compila
- `mvn clean test`: Limpa e executa os testes

Este projeto pode ser usado como base para implementar diferentes padrões de computação distribuída!