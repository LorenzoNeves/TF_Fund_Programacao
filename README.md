# 🐾 Adoption

Um sistema de adoção e doação de gatos e cachorros, feito em Java e executado no console. A ideia nasceu de uma pergunta simples: e se adotar um animal fosse tão fácil quanto escolher o que você procura e deixar o programa mostrar quem combina mais com você?

![Java](https://img.shields.io/badge/Java-8%2B-orange?logo=openjdk&logoColor=white)
![Status](https://img.shields.io/badge/status-trabalho%20acad%C3%AAmico-blue)
![PUCRS](https://img.shields.io/badge/PUCRS-Engenharia%20de%20Software-2F5597)


## Autores

| Nome | Matrícula |
|------|-----------|
| Joice da Rosa Araujo | 26204061|
| Lorenzo Neves | **26103920** |
| Alice Moreira | 22204052 |

Bacharelado em Engenharia de Software, PUCRS.


## 📑 Sumário

1. [Descrição geral do sistema](#2-descrição-geral-do-sistema)
2. [Diagrama de classes e composição](#3-diagrama-de-classes-e-composição-entre-as-classes)
3. [Fontes de consulta](#4-fontes-de-consulta)
4. [Uso de inteligência artificial](#5-uso-de-inteligência-artificial)
5. [Dificuldades encontradas e como foram superadas](#6-dificuldades-encontradas-e-como-foram-superadas)
6. [Divisão de tarefas](#7-divisão-de-tarefas-entre-os-integrantes)
7. [Lições aprendidas](#8-lições-aprendidas)

---

## 1. Descrição geral do sistema

O **Adoption** conecta pessoas que querem adotar um gato ou um cachorro com os animais que estão disponíveis. Desde o começo decidimos que o sistema seria voltado ao **usuário comum**, e não a ONGs ou abrigos: a própria pessoa cria seu perfil, conta o que procura num animal e adota. Se um dia não puder mais ficar com o bichinho, pode devolvê-lo ao catálogo (doação), e ele volta a ficar disponível para outra família.

### ✨ O que o sistema faz

- **Cadastro de usuário** com nome, ano de nascimento, telefone, tipo de moradia, região no mapa e sete preferências (tipo, raça, cor, porte, faixa etária, moradia ideal e proximidade). Também dá para entrar como **convidado**, só para olhar.
- **Catálogo** com os animais disponíveis e **adoção** pelo número da listagem. Quando alguém adota, o animal sai do catálogo e vai para o histórico dessa pessoa.
- **Busca** por nome, idade, tipo, raça, cor, peso, porte ou **localização**.
- **Recomendação**, a nossa funcionalidade inovadora: para cada animal disponível, o sistema calcula a porcentagem de compatibilidade com o que o usuário escolheu e lista do mais para o menos compatível.
- **Mapa de regiões** (matriz 3×4: Norte, Centro e Sul × colunas A a D), que mostra quantos animais há em cada posição e permite listar os de uma região.
- **Edição** do perfil e dos animais adotados (doar de volta, adicionar vacina, alterar a condição de saúde), além da **listagem** dos animais do usuário e do **histórico** de adoções e doações.

### ▶️ Como executar

O programa começa perguntando se você quer cadastrar, entrar como convidado ou sair. Depois disso aparece o menu principal:

```text
1) Entrar no perfil | 2) Listar Catálogo | 3) Buscar animais | 4) Recomendar |
5) Editar meus animais | 6) Listar meus animais | 7) Mapa | 8) Editar perfil |
9) Histórico | 10) Sair
```

Alguns cuidados ao usar:

- Responda em minúsculas, exceto as regiões do mapa (`Norte`, `Centro`, `Sul` e `A`, `B`, `C`, `D`).
- Nas preferências, digite `0` quando não tiver preferência naquele item.
- O catálogo já começa com 10 animais cadastrados no `main`.

### 🗺️ Exemplo: o mapa de regiões

A opção 7 mostra quantos animais disponíveis existem em cada posição. Com o catálogo inicial, o mapa aparece assim:

```text
        A B C D
Norte   1 1 . 1
Centro  1 1 1 1
Sul     1 1 . 1
```

Em seguida o programa pede uma zona e uma coluna, e lista os animais daquela posição.


## 2. Diagrama de classes e composição entre as classes

![Diagrama de classes do Adoption]
<img width="1439" height="1020" alt="WhatsApp Image 2026-12-02 at 02 08 10" src="https://github.com/user-attachments/assets/4518ed02-9cf8-4641-b050-b30ac3c1bb11" />

Durante o trabalho fizemos diagramas rascunho, mas o que aparece acima foi **refeito por todos nós no final**, depois de analisarmos juntos o código pronto. Foi um exercício mais útil do que parece: várias coisas que tínhamos desenhado no começo já não existiam mais (como a classe `Atividade`), e outras tinham surgido no caminho (como as funções de localização). Passar o código para o diagrama nos obrigou a conferir se o que desenhamos era mesmo o que tínhamos programado. A versão final foi desenhada com o Graphviz.

### Explicação das classes

**`Adoption` (classe principal).** É onde está o `main`, o menu e todas as funções estáticas que trabalham sobre os objetos: cadastro, catálogo, busca, adoção, recomendação, edições, histórico e mapa. Também guarda os vetores `zonas` e `colunas`, que dão nome às linhas e colunas da matriz de localização. `Animal`, `Usuario` e `FichaVeterinaria` são classes internas estáticas, declaradas dentro dela.

**`Animal`.** Representa um gato ou cachorro: nome, ano de nascimento, tipo, raça, cor, peso, porte, moradia ideal, localização e o booleano `disponivel`, que decide se ele aparece no catálogo. Não guardamos a idade, e sim o ano de nascimento, porque a idade muda e o ano não. Em `getIdade()` calculamos a idade, e dela `getFaixaEtaria()` tira a faixa (`bebe`, `jovem` ou `idoso`), que é o que a recomendação compara. O método `descrever()` monta o texto das listagens.

**`Usuario`.** Guarda os dados do perfil, as sete preferências usadas na recomendação e o histórico, em dois vetores de `Animal` (`adotados` e `doados`). Os métodos `adotar()` e `doar()` são os que mudam a disponibilidade do animal e o movem entre os vetores.

**`FichaVeterinaria`.** Guarda as vacinas (um vetor de até 10 textos) e a condição de saúde do animal. `setVacina()` acrescenta uma vacina respeitando o limite do vetor e `getVacinas()` devolve o texto para exibição.

### Relações entre as classes

| Relação | Tipo | Por quê |
|---------|------|---------|
| `Animal` ◆— `FichaVeterinaria` | **Composição** | A ficha é criada dentro do próprio animal (`new FichaVeterinaria()`), não é compartilhada com nenhum outro e não faz sentido existir sozinha. Se o animal deixa de existir, a ficha vai junto. |
| `Usuario` ◇— `Animal` | **Agregação** | Um usuário referencia até 10 animais adotados e até 10 doados, mas o animal existe independentemente dele: continua no vetor `animais` do `main` e só muda o valor de `disponivel`. Os vetores guardam *referências* aos mesmos objetos do catálogo, não cópias. |
| `Adoption` ⇢ `Usuario` / `Animal` | **Dependência** | A classe principal só usa os objetos dentro das suas funções, sem ser dona deles. |

A composição foi o que justificou manter a ficha como uma classe própria, em vez de espalhar vacinas e saúde como atributos soltos dentro de `Animal`: ela é uma *parte* do animal, com comportamento próprio, e que só existe por causa dele. Já o usuário e o animal são coisas independentes que se *relacionam* na hora da adoção, por isso a relação entre eles é uma agregação.

### Decisões de projeto importantes

- **A classe `Atividade` saiu.** No planejamento ela ligaria animal, usuário, data e tipo (doação ou adoção). Quando fomos implementar, percebemos que ela só repetia o que dois vetores dentro de `Usuario` já resolviam, então o histórico virou `adotados` e `doados`. Ficamos com uma classe a menos e a mesma funcionalidade.
- **Localização como matriz.** Cada animal e cada usuário têm uma `int[3][4]` com um único `1` marcando onde estão. Funções auxiliares (`posicionar`, `getLinha`, `getColuna`, `mesmaPosicao`) escondem esse detalhe, e `getDistancia` calcula quantos "passos" (linhas mais colunas) separam duas posições. Para o sistema, "perto" quer dizer distância menor ou igual a 2.
- **Compatibilidade em porcentagem.** Em `recomendar()`, só contam as preferências diferentes de `0`. A porcentagem é `acertos × 100 / preferências escolhidas`: um animal que atende 4 de 5 critérios tem 80%. Como não podemos usar coleções, a ordenação do maior para o menor é feita à mão, sobre dois vetores paralelos (animais e porcentagens) que são trocados juntos.

---

## 3. Fontes de consulta

- Make a README, guia de estrutura de README: <https://www.makeareadme.com/>
- UML Diagrams, visão geral de diagramas de classes (composição, agregação, dependência): <https://www.uml-diagrams.org/class-diagrams-overview.html>
- diagrams.net (draw.io), ferramenta usada para desenhar o diagrama de classes: <https://app.diagrams.net/>
- Claude (IA), Anthropic, apoio no planejamento das classes, na revisão do diagrama, no esclarecimento de dúvidas e na redação do README (detalhes na seção 5): <https://claude.ai>
- **[Material da disciplina: enunciado do trabalho, slides de POO/vetores/matrizes]**

---

## 4. Uso de inteligência artificial

Usamos o **Claude**, da Anthropic ([claude.ai](https://claude.ai)), em conversas de chat. Preferimos ser transparentes sobre como, porque o uso de IA foi uma das partes do trabalho que mais nos fez pensar.

### Como usamos

1. **No planejamento.** Conversamos sobre o tema, sobre quais classes fariam sentido e se `FichaVeterinaria` deveria mesmo ser uma classe. Também pedimos ajuda para melhorar a redação da proposta inicial e para analisar um diagrama de classes que tínhamos desenhado, com sugestões de melhoria. As decisões finais, como tirar a `Atividade` e usar uma matriz para localização e compatibilidade, foram nossas.
2. **Para tirar dúvidas de conceito.** Uma das nossas dúvidas era se "adotar" e "doar" deveriam ser atributos, funções ou vetores. A conclusão foi que são comportamentos (métodos) que agem sobre os vetores de histórico.
4. **Na geração da documentação.** A IA e escreveu o rascunho deste README.

### O que achamos do uso de IA

A IA nos ajudou mais a **pensar** do que a **entregar**: perguntas como "isso deveria ser uma classe?" renderam decisões melhores do que receber código pronto. Também notamos que as partes que escrevemos nós mesmos são as que conseguimos explicar linha por linha, enquanto o código recebido pronto dá mais trabalho para entender e revisar. E a IA não substitui o teste: foi ao reler e testar o código final que encontramos limitações reais (listadas na seção 8). Por isso tratamos a IA como apoio, e a responsabilidade pelo que entregamos é nossa.

---

## 5. Dificuldades encontradas e como foram superadas

| Dificuldade | Como superamos |
|-------------|----------------|
| **Decidir quais classes existiam de verdade.** A primeira versão tinha a `Atividade`, e tínhamos dúvida sobre o papel da `FichaVeterinaria`. | Desenhamos o diagrama, olhamos o que cada classe realmente guardava e começamos a perguntar "isso existe sozinho?". A ficha não existe sem o animal (composição), então ficou. A `Atividade` só duplicava dados, então saiu e virou os vetores `adotados` e `doados`. |
| **Representar localização sem coleções nem coordenadas soltas.** O mapa mudou durante o trabalho: começamos com 3×3 e terminamos em 3×4. | Usamos uma matriz com um único `1` por posição e escondemos os detalhes em funções (`posicionar`, `getLinha`, `getColuna`, `getDistancia`). Como `posicionar` devolve uma matriz zerada quando o texto digitado não existe, validamos a entrada com um laço que só avança quando encontra um `1`. |
| **Fazer a recomendação funcionar de um jeito justo.** A primeira ideia era um monte de `if/else`, um para cada perfil. | Trocamos por uma pontuação: contar quantas das preferências *escolhidas* o animal atende e converter em porcentagem. Isso acabou com a explosão de casos e deixou claro, para o usuário, por que um animal aparece antes do outro. |
| **Manter tudo consistente** entre catálogo, usuário e histórico. | Guardamos referências ao mesmo objeto em vez de cópias e concentramos a mudança de `disponivel` em `adotar()` e `doar()`, para não existir outro caminho que deixe o animal no catálogo e no histórico ao mesmo tempo. |
| **Juntar partes feitas por pessoas diferentes.** Cada um cuidou de uma classe, mas o sistema só funciona quando todas conversam entre si. | Revisamos o código uns dos outros e ajustamos o que fosse necessário para as partes se encaixarem. Isso está explicado melhor na seção 7. |

---

## 6. Divisão de tarefas entre os integrantes

Trabalhamos assim: no início, **dividimos as classes entre os integrantes**, e cada pessoa ficou responsável por uma classe e por todas as funcionalidades que pertenciam a ela. Isso deu um ponto de partida claro e evitou que todo mundo mexesse no mesmo lugar ao mesmo tempo.

| Integrante | Classe e funcionalidades |
|------------|--------------------------|

| Joice da Rosa Araujo | `FichaVeterinaria`: guarda o histórico de saúde de cada animal|

Contendo dois métodos:

- **`setVacina(String nova)`** acrescenta uma vacina na próxima posição livre do vetor e só faz isso se ainda houver espaço (limite de 10).
- **`getVacinas()`** devolve todas as vacinas em um único texto separado por vírgula, ou "Nenhuma" quando o vetor está vazio. Assim, quem chama o método não precisa saber como as vacinas estão guardadas.

Ligações com o resto do programa:

- **Composição com `Animal`:** a ficha é criada dentro do próprio animal (`new FichaVeterinaria()`), então todo animal já nasce com uma ficha, inicialmente vazia.
- **Exibição:** o `descrever()` da classe `Animal` usa a ficha para mostrar as vacinas e a condição de saúde, com "Nenhuma" e "Não informada" quando ainda não há dados.
- **Edição pelo menu:** na opção "Editar meus animais", o usuário pode adicionar uma vacina ou alterar a condição de saúde do animal que adotou. Essas duas opções chamam a minha classe.

---

| Lorenzo Neves |`Animal`: representa cada gato ou cachorro do sistema.|

Possui os atributos nome, ano de nascimento, tipo, raça, cor, peso, porte, moradia ideal, localização, a ficha veterinária e o booleano `disponivel`. 
O construtor recebe todos os dados básicos de uma vez, e a ficha é criada dentro do próprio animal (composição), então todo animal já nasce com uma ficha vazia.

Contendo três métodos:

- **`getIdade()`** calcula a idade a partir do ano de nascimento. Guardei o ano e não a idade porque a idade muda todo ano e o ano de nascimento não.
- **`getFaixaEtaria()`** transforma a idade em uma faixa (`bebe` até 1 ano, `jovem` até 7 e `idoso` acima disso). Isso existe por causa da recomendação: o usuário escolhe uma faixa, não uma idade exata, então o animal precisa saber em qual faixa está.
- **`descrever()`** monta o texto que aparece nas listagens, com todos os dados do animal, as vacinas e a condição de saúde (vindas da ficha), se ele está disponível e a região em que se encontra. Para a região, o método percorre a matriz de localização, acha o `1` e usa os vetores `zonas` e `colunas` para escrever algo como "Norte-B".

Ligações com o resto do programa:

- **Catálogo e adoção:** o atributo `disponivel` decide se o animal aparece no catálogo. Quando alguém adota, `Usuario.adotar()` muda esse valor para `false`, e `doar()` volta para `true`.
- **Busca:** a busca compara o que o usuário digitou com os atributos do animal.
- **Recomendação:** cada animal é comparado com as preferências do usuário (tipo, raça, cor, porte, faixa etária, moradia ideal e distância), e é daí que sai a porcentagem de compatibilidade.
- **Mapa:** a localização do animal alimenta a contagem por região.
- **Dados iniciais:** os 10 animais do catálogo são criados no `main`, cada um com a sua posição no mapa.

---

| Alice Moreira |  `Usuario`: pessoa que usa o sistema. |
Possui os atributos: nome, ano de nascimento, telefone, tipo de moradia e a localização no mapa (uma matriz `int[3][4]`). 
Guarda também as **sete preferências** usadas na recomendação (`prefTipo`, `prefRaca`, `prefCor`, `prefPorte`, `prefFaixaEtaria`, `prefMoradia` e `prefPerto`) e o **histórico**, em dois vetores de `Animal`: `adotados` e `doados`, cada um com seu contador (`qtdAdotados` e `qtdDoados`). Todas as preferências começam com o valor `"0"`, que significa "sem preferência".

Contendo três métodos:

- **`adotar(Animal)`** marca o animal como indisponível, guarda a referência dele no vetor `adotados` e aumenta o contador. É por causa dele que o animal sai do catálogo na hora.
- **`doar(Animal)`** procura o animal em `adotados`, desloca os elementos seguintes uma posição para trás para fechar o buraco, diminui o contador, volta o animal para disponível e o registra em `doados`. Esse deslocamento manual foi necessário porque não podemos usar `ArrayList`.
- **`entrarNoPerfil()`** mostra os dados do usuário, incluindo a idade (calculada a partir do ano de nascimento) e a região em que ele mora.

Ligações com o resto do programa:

- **Cadastro (`cadastrarUsuario` e `lerPreferencias`):** lê os dados, valida a região com um laço que só avança quando a posição digitada existe no mapa, cria o `Usuario` e pergunta as preferências.
- **Edição de perfil (`editarUsuario`):** permite mudar nome, telefone, moradia, região e preferências.
- **Histórico (`verHistorico`, `listarMeusAnimais` e `editarMeusAnimais`):** mostra o que o usuário adotou e doou, e permite devolver um animal ao catálogo.
- **Convidado:** quem entra como convidado recebe um `Usuario` vazio, só para poder visualizar o catálogo.


Mas a divisão inicial foi só o começo. O projeto foi **criado por todos juntos**: quando alguém via que o código de outra pessoa podia melhorar, a gente sentava, discutia e ajustava. Ninguém tratou uma classe como "propriedade" de uma pessoa só. Na reta final, o código mudou bastante no conjunto: revisamos o programa inteiro, corrigimos o que não se encaixava e simplificamos o que estava mais complicado do que precisava.

O **diagrama de classes** também foi refeito por todos: analisamos o código final em grupo e passamos para o diagrama o que realmente tinha sido implementado. O **README** foi escrito e revisado pelo grupo.

---

## 7. Lições aprendidas

### O que o projeto nos ensinou

- **Modelar antes de programar compensa.** As maiores mudanças do projeto (tirar a `Atividade`, trocar o mapa, trocar o `if/else` por pontuação) aconteceram no papel e no diagrama, quando custavam pouco. Se tivessem vindo depois do código pronto, teriam virado retrabalho.
- **Composição e agregação são decisões de significado, não de sintaxe.** Em Java as duas se parecem muito: um atributo que guarda outro objeto. O que muda é o ciclo de vida, e só conseguimos escolher direito quando começamos a perguntar "o que acontece com isso se o outro deixar de existir?".
- **Trabalhar em grupo é mais do que dividir tarefas.** Dividir as classes foi o que nos deixou andar rápido, mas foi revisar o código uns dos outros que fez o sistema ficar coerente. Quando cada um só olha para a sua parte, os problemas aparecem na hora de juntar.
- **Código que funciona não é o mesmo que código bom.** Ao reler o resultado final, vimos o quanto ele ainda poderia melhorar, como mostramos a seguir.

### Limitações conhecidas e o que faríamos diferente

Preferimos registrar os problemas que encontramos a escondê-los, porque eles mostram o que mais aprendemos:

- **Entrada com espaços.** O `Scanner.next()` lê só uma palavra. Valores como `pastor alemão` ou `preto e branco` não podem ser digitados nem buscados do jeito que aparecem no catálogo. A correção é usar `nextLine()`, com cuidado para limpar o buffer depois de um `nextInt()`.
- **Validações incompletas.** Escolher um número inválido na adoção ou na edição de animais não gera mensagem de erro; `adotados` e `doados` não verificam se o vetor de 10 posições já está cheio; e uma opção inválida no menu principal encerra o programa em vez de perguntar de novo.
- **Regra do convidado não aplicada.** Pela regra original, o convidado só visualiza, mas o código ainda deixa ele adotar. Falta checar se existe um usuário cadastrado antes da adoção.
- **Doação limitada.** No sistema final, "doar" é devolver ao catálogo um animal que o próprio usuário adotou. Cadastrar um animal novo para doação, que era a ideia original, não chegou ao menu: os 10 animais são fixos no `main`.
- **Código repetido.** O laço que lê e valida a região aparece quatro vezes (cadastro, busca, edição de perfil e mapa). O ideal seria extrair para uma única função `lerPosicao()`.
- **Detalhes menores.** O ano atual (2026) está escrito direto em `getIdade()` e no perfil, o peso é `int` e não `double`, e não existe persistência: ao fechar o programa, tudo se perde.

