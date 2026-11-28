# Sistema de Gestão Acadêmica (Java Desktop)

Aplicação desktop desenvolvida em **Java puro + Swing** como projeto acadêmico semestral (A3) da disciplina de **Programação e Algoritmos** do curso de **Ciência da Computação** (Universidade Anhembi Morumbi).

O sistema simula a operação interna de uma instituição de ensino superior, conectando **cursos, matérias (com pré-requisitos), semestres, turmas, professores, alunos e lançamento de notas (A1, A2 e A3)**, com persistência local em arquivo binário (`banco.dat`).

---

## Contexto e Requisitos Acadêmicos

Este projeto foi desenvolvido **individualmente** dentro do prazo do semestre, seguindo restrições específicas propostas pela disciplina:

### O que era permitido / exigido
- **Java puro** com foco em Programação Orientada a Objetos (herança, encapsulamento, interfaces, enums e separação em camadas).
- **Interface gráfica em Java Swing** (construída com painéis e navegação via `CardLayout`).
- **Arrays tradicionais (`[]`)** com controle manual de tamanho e redimensionamento (implementado em `utils.RedimensionarArray`).
- **Persistência em arquivo local** utilizando serialização nativa do Java (`Serializable` em `src/dados/banco.dat`).

### O que NÃO era permitido
- Uso de `ArrayList`, `HashMap` ou outras estruturas prontas de `java.util.Collections`.
- Uso de banco de dados externo (MySQL, PostgreSQL, SQLite, etc.).
- Uso de frameworks externos ou gerenciadores de dependências (Maven/Gradle).

---

## Principais Funcionalidades

- **Cursos:** cadastro, edição, ativação/inativação e visualização de indicadores.
- **Matérias:** cadastro vinculado a cursos, controle de pré-requisitos e acompanhamento por turma.
- **Semestres:** criação, ativação de semestre vigente e encerramento de semestre.
- **Turmas (`MateriaSemestre`):** abertura de turmas por semestre vinculando matérias, professores e alunos.
- **Alunos e Professores:** cadastro completo, vínculo com cursos/turmas e histórico acadêmico.
- **Notas e Situação:** cálculo de notas **A1, A2 e A3** e atualização de situação do aluno.
- **Base de dados de demonstração inclusa:** o arquivo `src/dados/banco.dat` já acompanha dados fictícios cadastrados (5 cursos, 25 matérias, 10 professores, 25 alunos, 2 semestres e 50 turmas) para facilitar o teste imediato.

---

## Capturas de Tela

### Dashboard Geral
![Dashboard Geral](docs/screenshots/01-dashboard.png)

### Gestão de Cursos
![Gestão de Cursos](docs/screenshots/02-cursos.png)

### Gestão de Matérias
![Gestão de Matérias](docs/screenshots/03-materias.png)

### Gestão de Alunos
![Gestão de Alunos](docs/screenshots/04-alunos.png)

### Gestão de Semestres
![Gestão de Semestres](docs/screenshots/05-semestres.png)

---

## Arquitetura do Projeto

O código em `src/` foi organizado em camadas para manter responsabilidade clara entre interface, regras de negócio e persistência:

```text
src/
├── principal/    # Ponto de entrada (App.java) e contexto compartilhado (AppContexto.java)
├── model/        # Entidades do domínio (Aluno, Professor, Curso, Materia, Semestre, Turma, etc.)
├── enums/        # Enumerações (Campus, Turno, Situacao, etc.)
├── interfaces/   # Contratos compartilhados do domínio e telas
├── repository/   # Persistência em banco.dat e repositórios baseados em arrays
├── service/      # Regras de negócio e validações
├── controller/   # Mediação entre as telas Swing e os serviços
├── view/         # Telas e painéis gráficos em Java Swing
├── utils/        # Utilitários (incluindo RedimensionarArray)
├── dados/        # Arquivo serializado banco.dat
└── imagens/      # Recursos visuais da interface
```

---

## Como Executar o Projeto

### Pré-requisitos
- **Java JDK** instalado (o projeto foi configurado originalmente no NetBeans com **JDK 24**; caso utilize outra versão do JDK, como 17 ou 21, basta ajustar o *Source/Binary Format* nas propriedades do projeto no NetBeans ou compilar via terminal).

### Opção 1 — Pelo Apache NetBeans (recomendado)
1. Clone o repositório:
   ```bash
   git clone https://github.com/Lucas-Mendes-Leal/sistema-gestao-academica-java.git
   ```
2. No **Apache NetBeans**, vá em **File > Open Project** e selecione a pasta do projeto.
3. Clique em **Run Project** (`F6`).
   - A classe principal configurada é `principal.App`.

### Opção 2 — Pelo Terminal (Windows / Linux / macOS)
Na pasta raiz do projeto:

**Windows (PowerShell):**
```powershell
mkdir -Force build\classes
Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName } > sources.txt
javac -encoding UTF-8 -d build\classes "@sources.txt"
Copy-Item -Recurse -Force src\imagens build\classes\imagens
Copy-Item -Recurse -Force src\dados build\classes\dados
java -cp build\classes principal.App
```

**Linux / macOS:**
```bash
mkdir -p build/classes
find src -name "*.java" > sources.txt
javac -encoding UTF-8 -d build/classes @sources.txt
cp -r src/imagens src/dados build/classes/
java -cp build/classes principal.App
```

> O carregamento e salvamento de `src/dados/banco.dat` resolve o diretório dinamicamente a partir da localização do projeto/executável, permitindo rodar a aplicação em qualquer pasta.

---

## Limitações Conhecidas e Pontos Pendentes

Por se tratar de um projeto acadêmico entregue dentro do prazo e desenvolvido por uma única pessoa com o conhecimento da época, nem todos os fluxos passaram por bateria completa de testes. Alguns pontos conhecidos que ficaram pendentes de evolução:

- **Módulos inacabados:** o cadastro completo de aulas (`AulaService`) e a tela de usuários/login (menu lateral) não foram finalizados.
- **Janela fixa:** a interface principal foi projetada para resolução `1920x1080`, podendo exigir ajuste em telas menores.
- **Persistência ao fechar:** o encerramento direto pelo botão "X" da janela não dispara o salvamento automático (`bancoDados.salvar()`).
- **Bugs de borda em regras específicas:** existem ajustes pendentes em fluxos pontuais (como remoção definitiva em arrays, alguns filtros de contagem/porcentagem quando o banco está vazio e validações pontuais de formulário).

Este repositório preserva o projeto como registro real de evolução técnica na graduação.

---

## Sobre o Uso de IA no Desenvolvimento

Durante o desenvolvimento deste trabalho, ferramentas de IA foram utilizadas **exclusivamente como apoio de estudo e consulta** — para tirar dúvidas, interpretar mensagens de erro e entender o comportamento de trechos de código. Toda a concepção da ideia, arquitetura de camadas, modelagem das regras e escrita do código foi feita manualmente.

---

## Autor

**Lucas Mendes Leal**  
Estudante de Ciência da Computação — Universidade Anhembi Morumbi  
[GitHub](https://github.com/Lucas-Mendes-Leal)
