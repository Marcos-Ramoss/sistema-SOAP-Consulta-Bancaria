# 🏦 Sistema SOAP - Consulta de Conta Bancária

Sistema desenvolvido em Spring Boot (Java 17) que expõe um endpoint SOAP para consulta de dados de conta bancária com dados mockados.

## 📋 Índice

- [Visão Geral](#-visão-geral)
- [Tecnologias](#-tecnologias)
- [Estrutura do Projeto](#-estrutura-do-projeto)
- [Instalação e Execução](#-instalação-e-execução)
- [Testando o Sistema](#-testando-o-sistema)
- [Dados Mockados](#-dados-mockados)
- [Documentação da API](#-documentação-da-api)
- [Arquitetura](#-arquitetura)
- [Testes](#-testes)
- [Sistema Consumidor](#-sistema-consumidor)

## 🎯 Visão Geral

Este sistema implementa um serviço SOAP que permite consultar informações de contas bancárias. O sistema utiliza dados mockados para demonstração e segue os princípios de Clean Architecture e SOLID.

### Funcionalidades
- ✅ Consulta de conta por número
- ✅ Dados mockados para demonstração
- ✅ Tratamento de exceções customizado
- ✅ Logging detalhado
- ✅ Testes unitários e de integração
- ✅ Documentação completa para sistema consumidor

## 🛠 Tecnologias

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Web Services**
- **Lombok**
- **JUnit 5**
- **Mockito**

## 📁 Estrutura do Projeto

```
backend/
├── src/main/java/com/consultarconta/
│   ├── dominio/
│   │   ├── entidades/
│   │   │   └── Conta.java
│   │   └── enums/
│   │       └── TipoConta.java
│   ├── service/
│   │   └── ConsultaContaService.java
│   ├── controller/
│   │   └── ConsultaContaController.java
│   ├── config/
│   │   └── ConfiguracaoSoap.java
│   ├── exceptions/
│   │   └── ContaNaoEncontradaExcecao.java
│   └── ConsultarContaApplication.java
├── src/main/resources/
│   ├── application.yml
│   └── wsdl/
│       └── conta.xsd
├── src/test/java/
│   └── com/consultarconta/
│       ├── service/
│       │   └── ConsultaContaServiceTest.java
│       └── controller/
│           └── ConsultaContaControllerTest.java
└── pom.xml
```

## 🚀 Instalação e Execução

### Pré-requisitos
- Java 17 ou superior
- Maven 3.6 ou superior

### Passos para Execução

1. **Clone o repositório:**
```bash
git clone <url-do-repositorio>
cd Consultar-Conta
```

2. **Navegue para o diretório backend:**
```bash
cd backend
```

3. **Compile o projeto:**
```bash
mvn clean compile
```

4. **Execute o sistema:**
```bash
mvn spring-boot:run
```

5. **Verifique se está funcionando:**
```bash
# Acesse o WSDL no navegador
http://localhost:8080/ws/contas.wsdl
```

## 🧪 Testando o Sistema

### 1. **SoapUI (Recomendado)**

1. Abra o SoapUI
2. **File** → **New SOAP Project**
3. URL do WSDL: `http://localhost:8080/ws/contas.wsdl`
4. Clique em **OK**
5. Execute o teste com uma das contas mockadas

### 2. **Postman**

1. **Method**: POST
2. **URL**: `http://localhost:8080/ws`
3. **Headers**: `Content-Type: text/xml; charset=utf-8`
4. **Body** (raw XML):

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" 
                  xmlns:con="http://consultarconta.com/soap">
   <soapenv:Header/>
   <soapenv:Body>
      <con:ConsultarContaRequest>
         <con:numeroConta>12345-6</con:numeroConta>
      </con:ConsultarContaRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

### 3. **cURL**

```bash
curl -X POST \
  -H "Content-Type: text/xml; charset=utf-8" \
  -H "SOAPAction: \"\"" \
  -d '<?xml version="1.0" encoding="UTF-8"?>
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" 
                  xmlns:con="http://consultarconta.com/soap">
   <soapenv:Header/>
   <soapenv:Body>
      <con:ConsultarContaRequest>
         <con:numeroConta>12345-6</con:numeroConta>
      </con:ConsultarContaRequest>
   </soapenv:Body>
</soapenv:Envelope>' \
  http://localhost:8080/ws
```

## 💳 Dados Mockados

O sistema possui 5 contas mockadas para teste:

| Número da Conta | Titular | Saldo | Tipo | Agência |
|----------------|---------|-------|------|---------|
| `12345-6` | João Silva | R$ 1.500,00 | Corrente | 001 |
| `67890-1` | Maria Santos | R$ 2.500,50 | Poupança | 002 |
| `11111-2` | Pedro Oliveira | R$ 3.200,75 | Salário | 001 |
| `22222-3` | Ana Costa | R$ 800,25 | Corrente | 003 |
| `33333-4` | Carlos Ferreira | R$ 5.000,00 | Poupança | 002 |

## 📚 Documentação da API

### Endpoint SOAP
- **URL**: `http://localhost:8080/ws`
- **WSDL**: `http://localhost:8080/ws/contas.wsdl`
- **Namespace**: `http://consultarconta.com/soap`

### Request SOAP
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" 
                  xmlns:con="http://consultarconta.com/soap">
   <soapenv:Header/>
   <soapenv:Body>
      <con:ConsultarContaRequest>
         <con:numeroConta>12345-6</con:numeroConta>
      </con:ConsultarContaRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

### Response SOAP (Sucesso)
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
   <soap:Body>
      <ns2:ConsultarContaResponse xmlns:ns2="http://consultarconta.com/soap">
         <ns2:conta>
            <ns2:numeroConta>12345-6</ns2:numeroConta>
            <ns2:titular>João Silva</ns2:titular>
            <ns2:saldo>1500.00</ns2:saldo>
            <ns2:tipoConta>CORRENTE</ns2:tipoConta>
            <ns2:agencia>001</ns2:agencia>
         </ns2:conta>
      </ns2:ConsultarContaResponse>
   </soap:Body>
</soap:Envelope>
```

### Response SOAP (Erro)
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
   <soap:Body>
      <soap:Fault>
         <faultcode>SOAP-ENV:Server</faultcode>
         <faultstring>Conta não encontrada: 99999-9</faultstring>
      </soap:Fault>
   </soap:Body>
</soap:Envelope>
```

## 🏗 Arquitetura

### Padrão MVC
- **Model**: Entidades de domínio (`Conta`, `TipoConta`)
- **View**: Schema XML (`conta.xsd`) para definição das mensagens SOAP
- **Controller**: Endpoint SOAP (`ConsultaContaController`)

### Camadas
1. **Domínio**: Entidades e enums
2. **Service**: Lógica de negócio
3. **Controller**: Exposição do endpoint SOAP
4. **Config**: Configurações do Spring WS

### Princípios SOLID
- ✅ **Single Responsibility**: Cada classe tem uma responsabilidade
- ✅ **Open/Closed**: Aberto para extensão, fechado para modificação
- ✅ **Liskov Substitution**: Substituição de implementações
- ✅ **Interface Segregation**: Interfaces específicas
- ✅ **Dependency Inversion**: Dependência de abstrações

## 🧪 Testes

### Executar Testes
```bash
# Todos os testes
mvn test

# Testes específicos
mvn test -Dtest=ConsultaContaServiceTest
mvn test -Dtest=ConsultaContaControllerTest
```

### Cobertura de Testes
- ✅ **ConsultaContaServiceTest**: Testa lógica de negócio
- ✅ **ConsultaContaControllerTest**: Testa endpoint SOAP
- ✅ **Cenários de sucesso**: Conta encontrada
- ✅ **Cenários de erro**: Conta não encontrada

## 🔗 Sistema Consumidor

Para implementar um sistema consumidor que se comunique com este serviço SOAP, consulte a documentação completa em:

📄 **[DOCUMENTACAO-SISTEMA-CONSUMIDOR.md](backend/docs/DOCUMENTACAO-SISTEMA-CONSUMIDOR.md)**

A documentação inclui:
- Estrutura do projeto consumidor
- Dependências necessárias
- Geração de classes a partir do WSDL
- Implementação do cliente SOAP
- Exemplos de uso
- Troubleshooting

## 🐛 Troubleshooting

### Problemas Comuns

1. **Erro de conexão**: Verifique se o sistema está rodando na porta 8080
2. **WSDL não acessível**: Teste `http://localhost:8080/ws/contas.wsdl`
3. **Erro de marshalling**: Verifique o namespace no XML
4. **Timeout**: Ajuste as configurações do cliente SOAP

### Logs Importantes
```bash
# Verificar logs do sistema
tail -f logs/application.log

# Logs específicos do SOAP
grep "SOAP" logs/application.log
```

## 📝 Logs

O sistema possui logging detalhado:
- **DEBUG**: `com.consultarconta`
- **DEBUG**: `org.springframework.ws`
- **INFO**: Operações de consulta
- **WARN**: Contas não encontradas
- **ERROR**: Exceções e falhas

## 🤝 Contribuição

1. Fork o projeto
2. Crie uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abra um Pull Request

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

## 👥 Autores

- **Marcos Oliveira** - *Desenvolvimento inicial* - [GitHub](https://github.com/Marcos-Ramoss)

## 📞 Suporte

Para dúvidas ou suporte:
- 📧 Email: suporte@exemplo.com
- 🐛 Issues: [GitHub Issues](https://github.com/usuario/repositorio/issues)

---

**Desenvolvido com ❤️ usando Spring Boot e Java 17**
