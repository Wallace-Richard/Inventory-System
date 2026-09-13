# 📦 Inventory Management System

Um **sistema de gerenciamento de inventário** desenvolvido em **Java**, com foco em gerenciar produtos e categorias através de uma interface baseada em menu de console.

## 📋 Descrição

O projeto implementa um sistema  de gestão de estoque que permite:
- **Cadastro e gerenciamento de produtos** com atributos como nome, descrição, preço e quantidade
- **Organização de produtos por categorias**
- **Controle de estoque** com operações de entrada e saída
- **Persistência de dados** através de repositórios
- **Interface interativa via console** com menus navegáveis

## 🏗️ Arquitetura

O projeto segue o padrão arquitetural **MVC (Model-View-Controller)** organizado por camadas:

```
src/inventory/system/
├── model/              # Modelos de dados
│   ├── Product.java
│   └── Category.java
├── view/               # Interface de usuário (Menus)
│   ├── MainMenu.java
│   ├── ProductMenu.java
│   ├── CategoryMenu.java
│   ├── StockMenu.java
│   └── Menu.java
├── service/            # Lógica de negócio
│   ├── ProductService.java
│   └── CategoryService.java
├── repository/         # Acesso aos dados
│   ├── ProductRepository.java
│   └── CategoryRepository.java
├── util/               # Utilitários
│   ├── Console.java
│   └── IdGenerator.java
└── Main.java           # Ponto de entrada da aplicação

data/
├── categories/     # Arquivos .properties com as categorias no formato [ID - NOME.properties]
├── id/             # Contadores de sequências para IDs únicos
└── products/       # Arquivos .properties dos produtos cadastrados

```

## 🔧 Componentes Principais

### **Model (Modelos)**
- `Product.java` - Representa um produto com id, nome, categoria, preço e quantidade
- `Category.java` - Representa uma categoria de produtos com id e nome

### **View (Apresentação)**
- `MainMenu.java` - Menu principal da aplicação
- `ProductMenu.java` - SubMenu para gerenciar produtos
- `CategoryMenu.java` - SubMenu para gerenciar categorias
- `StockMenu.java` - SubMenu para controlar estoque
- `Menu.java` - Interface base para que os menus sigam os mesmos padrões
- `Console.java` - Utilitário para interações com console

### **Service (Lógica de Negócio)**
- `ProductService.java` - Serviço com operações de negócio para produtos
- `CategoryService.java` - Serviço com operações de negócio para categorias

### **Repository (Persistência)**
- `ProductRepository.java` - Acesso aos dados de produtos
- `CategoryRepository.java` - Acesso aos dados de categorias

### **Utilitários**
- `IdGenerator.java` - Gerador de IDs únicos para entidades
- `Console.java` - Métodos auxiliares para interação com o console

## Menu

```
Inventory Management System
═══════════════════════════════════

[1] Product Management 
    [1] Register product
    [2] Search product
        [1] Search by name
        [2] Search by category
        [3] Back
    [3] Update product
        [1] Update price
        [2] Update name
        [3] Back
    [4] Delete product
    [5] All products
    [6] Back

[2] Stock Operations 
    [1] Add stock
    [2] Remove stock
    [3] Back

[3] Category Management  
    [1] Register category
    [2] List categories
    [3] Back

[0] Exit
```

---

## 📋 O que cada opção faz

### [1] Product Management
Gerencia O QUE existe no estoque.

| Opção | O que faz |
|-------|-----------|
| Register product | Cadastra novo produto com nome, categoria, preço e quantidade |
| Search Product| Busca produto pelo nome ou pela categoria|
| Update Product | Atualiza o preço de um produto ou o nome|
| All products | Lista todos os produtos com quantidade e preço |
| Delete product | Remove produto do sistema |

---

### [2] Stock Operations
Gerencia QUANTO existe no estoque.

| Opção | O que faz |
|-------|-----------|
| Add stock | Registra entrada de produtos (ex: chegou mercadoria) |
| Remove stock | Registra saída de produtos (ex: produto usado/vendido) |

---

### [3] Category Management
Gerencia as categorias dos produtos.

| Opção | O que faz |
|-------|-----------|
| Register category | Cadastra nova categoria (ex: Eletrônicos, Papelaria) |
| List categories | Lista todas as categorias cadastradas |


## 💻 Tecnologias Utilizadas

- **Linguagem:** Java
- **Paradigma:** Programação Orientada a Objetos (POO)
- **Padrão:** MVC (Model-View-Controller)
- **Interface:** Console (CLI)
- **Persistência:** - **Persistência:** Arquivos de propriedades (`.properties`) via Java NIO.2 (`java.nio.file`) e `Stream API`

## 🎓 Conceitos de Aprendizado

Este projeto demonstra:
- ✅ Separação de responsabilidades (MVC)
- ✅ Programação Orientada a Objetos
- ✅ Padrão Repository para acesso a dados
- ✅ Padrão Service para lógica de negócio
- ✅ Manipulação de coleções em Java
- ✅ Persistência baseada em arquivos (`.properties`) usando `java.nio.file`
- ✅ Interfaces de console interativas

## 🤝 Melhorias futuras do projeto

Melhorias sugeridas:
- Implementar banco de dados relacional (PostgreSQL, MySQL)
- Adicionar testes unitários (JUnit)
- Melhorar validações de entrada
- Adicionar relatórios e filtros avançados
- Implementar autenticação de usuários
- Criar interface gráfica (GUI) com Swing ou JavaFX


## 👤 Autor

**Wallace Richard** - [@Wallace-Richard](https://github.com/Wallace-Richard)   