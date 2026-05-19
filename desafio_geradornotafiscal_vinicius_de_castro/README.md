# Sobre o Desafio

O desafio desse projeto consistia em:
- Resolver os problemas estruturais pois o código estava difícil de manter e alterar.
- Resolver problemas de performance
- Otimizar a aplicação
- Facilitar a vida de outros desenvolvedores.
- Melhorar a cobertura de testes
- Resolver um problema funcional onde após a primeira execução os itens desta retornavam no segundo pedido
- Aplicar boas práticas

Entretanto para resolver os problemas acimas algumas premissas devem ser mantidas:
- O Payload de entrada não deve ser modificado
- Algumas integrações têm seu tempo simulando uma chamada, então essa parte não pode simplesmente ser removida
- A solução proposta deve resolver os problemas funcionais mencionados e melhorar a vida do desenvolvedor, demonstrando uma abordagem abrangente no fluxo de desenvolvimento e entrega de software.

## Solução
Para resolver os problemas acima realizei as seguintes implementações:
- Em classes/métodos cujo o principio da responsabilidade unica estava sendo ferido foi realizada criação de mais classes/métodos para melhor comportar as responsabilidades. Por exemplo, o metodo de gerar nota fiscal além de gerar a nota fiscal também enviada a nota para vários serviços externos. Para resolver isso deixei o metodo de gerar a Nota somente com essa responsabilidade e criei um metodo chamado processarPedido para fazer a regra de negocio que vai desde gerar a nota até chamar os serviços externos
- Apliquei um padrão de estrturação do projeto baseado no Ports&Adapters cujo objetivo é deixar a regra de negócio(domain) desacoplada das implementações externas de entrada ou saida, dessa forma se algum dia essas implementações mudarem a regra de negócio continua sem ser afetada. Acredito que esse desacomplamento irá contribuir para o objetivo de manutenção e alteração de código e de tabela faciliar a vida dos desenvolvedores. Nessa estrutura uma application chama uma porta de entrada que será implementada por um Adapter na domain e que caso precise de um serviço externo se comunicará com uma porta de saída implementada na camada de infrastructure
- Para resolver os problemas de muitos if/switch para aplicação de alguma lógica especifica escohli por implementar dois design patterns: Strategy e Factory. Gerei uma Straegy para cada Aliquota e uma Strategy para cada Regiao, em seguida criei uma Factory para as strategies de região e outra para a de aliquota. A Factory por fim seleciona a startegy correta baseada nos dados do pedido. Dessa forma quando uma nova regra para aliquota ou região for criada basta criar sua startegy e importa-la na Factory e o restante do ódigo continuará funcionando sem necessidade de mexer em regras de negócio. Acredito que essa implementação também contribui para facilitar a vida dos desenvolvedores e deixar o codigo mais fácil de manter e alterar
- Criei teste para cada método de cada classe que criei para que a cobertura ficasse próxima ao 100%
- Implementei um pequeno paralelismo de alguns serviços
- Adicionei algumas pastas por questão de organização para que fique mais intuitivo alguém que não mexeu no projeto entender seu funcinamento

## Pontos de Melhoria

Apesar das implementações realizada ainda existem pontos de melhoria a serem feitos na aplicação. Ponto que identifiquei mas que não consegui executar a tempo. São eles:


- [ ] Adicionar Health check
- [ ] Adicionar Swagger
- [ ] Melhorar o tratamento de exceções
- [ ] Criar uma classe de execções para controllers e implementar via @ControllerAdvice
- [ ] Melhorar o sistema de Threads e de preferência usando as Threads do próprio Spring
- [ ] Cobertura de testes em 100%

## Como utilizar o projeto

Como o swagger não foi implementado seguem aqui as instruções para testar a aplicação

- O projeto sobe na porta 8080

Exemplo de Corpo de Requisição
- ```{
  "id_pedido": 1,
  "data": "2022-05-01",
  "valor_total_itens": 100.0,
  "valor_frete": 10.0,
  "itens": [
    {
      "id_item": 1,
      "descricao": "Teclado USB",
      "valor_unitario": 50,
      "quantidade": 2
    },
    {
      "id_item": 2,
      "descricao": "Teclado USB",
      "valor_unitario": 50,
      "quantidade": 2
    },
        {
      "id_item": 3,
      "descricao": "Teclado USB",
      "valor_unitario": 50,
      "quantidade": 2
    },
        {
      "id_item": 4,
      "descricao": "Teclado USB",
      "valor_unitario": 50,
      "quantidade": 2
    },
        {
      "id_item": 5,
      "descricao": "Teclado USB",
      "valor_unitario": 50,
      "quantidade": 2
    },
        {
      "id_item": 6,
      "descricao": "Teclado USB",
      "valor_unitario": 50,
      "quantidade": 2
    },
        {
      "id_item": 7,
      "descricao": "Teclado USB",
      "valor_unitario": 50,
      "quantidade": 2
    }
  ],
  "destinatario": {
    "nome": "John Doe",
    "tipo_pessoa": "FISICA",
    "documentos": [
      {
        "tipo": "CPF",
        "numero": "88740347095"
      }
    ],
    "enderecos": [
      {
        "logradouro": "Av do estado",
        "numero": "5533",
        "complemento": "4 anndar b",
        "bairro": "Mooca",
        "cidade": "São Paulo",
        "estado": "SP",
        "pais": "Brasil",
        "cep": "03105003",
        "finalidade": "ENTREGA",
        "regiao": "SUDESTE"
      }
    ]
  }


Exemplo de resposta 200 OK
- ```{
    "id_nota_fiscal": "c973f384-1e7a-48a6-b285-b52d226c6510",
    "data": "2024-09-04T22:05:31.4890498",
    "valor_total_itens": 100.0,
    "valor_frete": 10.48,
    "itens": [
        {
            "id_item": "1",
            "descricao": "Teclado USB",
            "valor_unitario": 50.0,
            "quantidade": 2,
            "valor_tributo_item": 0.0
        },
        {
            "id_item": "2",
            "descricao": "Teclado USB",
            "valor_unitario": 50.0,
            "quantidade": 2,
            "valor_tributo_item": 0.0
        },
        {
            "id_item": "3",
            "descricao": "Teclado USB",
            "valor_unitario": 50.0,
            "quantidade": 2,
            "valor_tributo_item": 0.0
        },
        {
            "id_item": "4",
            "descricao": "Teclado USB",
            "valor_unitario": 50.0,
            "quantidade": 2,
            "valor_tributo_item": 0.0
        },
        {
            "id_item": "5",
            "descricao": "Teclado USB",
            "valor_unitario": 50.0,
            "quantidade": 2,
            "valor_tributo_item": 0.0
        },
        {
            "id_item": "6",
            "descricao": "Teclado USB",
            "valor_unitario": 50.0,
            "quantidade": 2,
            "valor_tributo_item": 0.0
        },
        {
            "id_item": "7",
            "descricao": "Teclado USB",
            "valor_unitario": 50.0,
            "quantidade": 2,
            "valor_tributo_item": 0.0
        }
    ],
    "destinatario": {
        "nome": "John Doe",
        "tipo_pessoa": "FISICA",
        "regime_tributacao": null,
        "documentos": [
            {
                "numero": "88740347095",
                "tipo": "CPF"
            }
        ],
        "enderecos": [
            {
                "cep": "03105003",
                "logradouro": "Av do estado",
                "numero": "5533",
                "estado": "SP",
                "complemento": "4 anndar b",
                "finalidade": "ENTREGA",
                "regiao": "SUDESTE"
            }
        ]
    }
Exemplo de resposta status 400 Bad Request
``````