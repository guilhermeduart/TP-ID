# Sistema de Integração e Validação de Dados Geográficos (Java & XML)

Aplicação desenvolvida em **Java (Maven)** para extração, validação estrutural, transformação e consulta de informação geográfica e demográfica sobre países e factos internacionais, utilizando tecnologias padrão de **Integração de Dados**.

## Arquitetura e Componentes

* **Modelação e Validação (`paises.*` & `factos.*`)**:
  * Documentos **XML** (`paises.xml`, `factos.xml`) estruturados com dados de países e respetivos indicadores/factos.
  * Definição formal de regras e restrições de integridade através de **DTD** (`.dtd`) e **XML Schema** (`.xsd`).
* **Processamento e Consultas (`src/`)**:
  * Parsing e validação programática de documentos XML em **Java**.
  * Execução de pesquisas avançadas e filtragem de dados com **XPath** e **XQuery**.
  * Transformação e geração de relatórios/vistas formatadas com **XSLT**.

## Tecnologias Utilizadas
* **Linguagem & Build:** Java, Apache Maven (`pom.xml`)
* **Tecnologias XML:** XML, DTD, XML Schema (XSD), XPath, XQuery, XSLT
* **APIs Java:** DOM / SAX / JAXP, Saxon (processamento XQuery/XSLT)

## Como Executar
1. Clonar o repositório:
   ```bash
   git clone [https://github.com/guilhermeduart/integracao-dados-xml-java.git](https://github.com/guilhermeduart/integracao-dados-xml-java.git)
   cd integracao-dados-xml-java
