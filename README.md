# 🍳 Minhas Receitas

Bem-vindo ao **Minhas Receitas**, um aplicativo Android desenvolvido para ajudar você a organizar suas receitas favoritas, ingredientes e modos de preparo de forma simples e eficiente.

## ✨ Funcionalidades

- 📋 **Listagem de Receitas:** Visualize todas as suas receitas cadastradas.
- ➕ **Adicionar Receita:** Cadastre novas receitas com nome e tempo de preparo.
- 🥗 **Gestão de Ingredientes:** Adicione, atualize e remova ingredientes de cada receita.
- 👨‍🍳 **Modo de Preparo:** Gerencie os passos detalhados para a execução do prato.
- 🔄 **Estado em Tempo Real:** Interface reativa que reflete as mudanças instantaneamente.

## 🏗️ Arquitetura do Projeto

O projeto segue os princípios da **Clean Architecture**, garantindo separação de conceitos e facilidade de manutenção:

- **Presentation:** Gerenciamento de UI com `ViewModels` utilizando `LiveData` e `SharedFlow`.
- **Domain:** Contém as regras de negócio puras, modelos de domínio e `UseCases` (Casos de Uso).
- **Data:** Implementação dos repositórios e acesso a dados via Room Database.

## 🚀 Tecnologias Utilizadas

- 🟢 **Kotlin:** Linguagem principal do projeto.
- 🏛️ **Architecture Components:** ViewModel, LiveData, Flow e Coroutines.
- 💾 **Room Database:** Persistência de dados local.
- 💉 **Dependency Injection:** Padrão Factory para injeção manual de dependências nos ViewModels.
- 🗺️ **Mappers:** Conversão entre modelos de dados, domínio e UI.

## 📁 Estrutura de Pastas Principal

```text
br.dani.minhasreceitas
├── data          # Repositórios e Banco de Dados
├── domain        # Modelos de Domínio e Casos de Uso
└── presentation  # ViewModels e Mapeadores de UI
```

## 🛠️ Como Executar

1. Clone este repositório.
2. Abra o projeto no **Android Studio**.
3. Sincronize o Gradle.
4. Execute o app em um emulador ou dispositivo físico com API 21+.

---

## 📝 Melhorias Futuras Sugeridas

Com base no código atual, algumas implementações interessantes seriam:
- [ ] Adicionar Hilt ou Koin para Injeção de Dependências automática.
- [ ] Implementar testes unitários para os `UseCases`.
- [ ] Adicionar suporte a fotos das receitas.

---

Desenvolvido com ❤️ por Dani

*Este projeto é um exemplo de aplicação de boas práticas em desenvolvimento Android moderno.*