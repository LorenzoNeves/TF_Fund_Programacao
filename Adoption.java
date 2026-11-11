import java.util.Scanner;

public class Adoption {

    static Scanner sc = new Scanner(System.in);
    // ======================CLASSES========================

    static class FichaVeterinaria {
        String[] vacinas = new String[10];
        int qtdVacinas = 0;
        String condicaoSaude = "";

        void setVacina(String nova) {
            if (qtdVacinas < 10) {
                vacinas[qtdVacinas] = nova;
                qtdVacinas++;
            }
        }

        String getVacinas() {
            if (qtdVacinas == 0) {
                return "Nenhuma";
            }
            String texto = "";
            for (int i = 0; i < qtdVacinas; i++) {
                if (i > 0) {
                    texto = texto + ", ";
                }
                texto = texto + vacinas[i];
            }
            return texto;
        }
    }

    static class Animal {
        String nome;
        int anoNascimento;
        String tipo;
        String raca;
        String cor;
        int peso;
        String porte;
        String moradiaIdeal;
        int[][] localizacao;
        boolean disponivel;
        FichaVeterinaria ficha = new FichaVeterinaria();

        Animal(String nome, int anoNascimento, String tipo, String raca, String cor, int peso,
               String porte, String moradiaIdeal, int[][] localizacao, boolean disponivel) {
            this.nome = nome;
            this.anoNascimento = anoNascimento;
            this.tipo = tipo;
            this.raca = raca;
            this.cor = cor;
            this.peso = peso;
            this.porte = porte;
            this.moradiaIdeal = moradiaIdeal;
            this.localizacao = localizacao;
            this.disponivel = disponivel;
        }

        int getIdade() {
            return 2026 - anoNascimento;
        }

        String getFaixaEtaria() {
            int idade = getIdade();
            if (idade <= 1) {
                return "bebe";
            }
            if (idade <= 7) {
                return "jovem";
            }
            return "idoso";
        }

        String descrever() {
            String saude = ficha.condicaoSaude;
            if (saude.equals("")) {
                saude = "Não informada";
            }
            String disp = "Não";
            if (disponivel) {
                disp = "Sim";
            }
            String local = "Não informada";
            for (int i = 0; i < localizacao.length; i++) {
                for (int j = 0; j < localizacao[i].length; j++) {
                    if (localizacao[i][j] == 1) {
                        local = zonas[i] + "-" + colunas[j];
                    }
                }
            }
            return "Nome: " + nome + " | Idade: " + getIdade() + " | Tipo: " + tipo + " | Raça: " + raca
                    + " | Cor: " + cor + " | Peso: " + peso + "kg | Porte: " + porte
                    + " | Moradia ideal: " + moradiaIdeal
                    + " | Localização: " + local
                    + " | Disponível: " + disp
                    + " | Vacinas: " + ficha.getVacinas()
                    + " | Saúde: " + saude;
        }
    }

    static class Usuario {
        String nome;
        int anoNascimento;
        String telefone;
        String moradia;
        int[][] localizacao;
        String prefTipo = "0";
        String prefRaca = "0";
        String prefCor = "0";
        String prefPorte = "0";
        String prefFaixaEtaria = "0";
        String prefMoradia = "0";
        String prefPerto = "0";
        Animal[] adotados = new Animal[10];
        int qtdAdotados = 0;
        Animal[] doados = new Animal[10];
        int qtdDoados = 0;

        Usuario(String nome, int anoNascimento, String telefone, String moradia, int[][] localizacao) {
            this.nome = nome;
            this.anoNascimento = anoNascimento;
            this.telefone = telefone;
            this.moradia = moradia;
            this.localizacao = localizacao;
        }

        void adotar(Animal animal) {
            animal.disponivel = false;
            adotados[qtdAdotados] = animal;
            qtdAdotados++;
        }

        void doar(Animal animal) {
            for (int i = 0; i < qtdAdotados; i++) {
                if (adotados[i] == animal) {
                    for (int j = i; j < qtdAdotados - 1; j++) {
                        adotados[j] = adotados[j + 1];
                    }
                    qtdAdotados--;
                    animal.disponivel = true;
                    doados[qtdDoados] = animal;
                    qtdDoados++;
                    return;
                }
            }
        }

        void entrarNoPerfil() {
            String local = "Não informada";
            for (int i = 0; i < localizacao.length; i++) {
                for (int j = 0; j < localizacao[i].length; j++) {
                    if (localizacao[i][j] == 1) {
                        local = zonas[i] + "-" + colunas[j];
                    }
                }
            }
            System.out.println("Nome = " + nome + " | Idade = " + (2026 - anoNascimento) + " | Telefone = " + telefone
                    + " | Moradia = " + moradia + " | Região = " + local);
        }
    }

    

    static String[] zonas = {"Norte", "Centro", "Sul"};
    static String[] colunas = {"A", "B", "C", "D"};

    // ======================FUNÇÕES========================

    static int[][] posicionar(String zona, String coluna) {

        int[][] matriz = new int[zonas.length][colunas.length];
        for (int i = 0; i < zonas.length; i++) {
            for (int j = 0; j < colunas.length; j++) {
                if (zonas[i].equals(zona) && colunas[j].equals(coluna)) {
                    matriz[i][j] = 1;
                }
            }
        }
        return matriz;
    }

    static int getLinha(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == 1) {
                    return i;
                }
            }
        }
        return 0;
    }

    static int getColuna(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == 1) {
                    return j;
                }
            }
        }
        return 0;
    }

    static boolean mesmaPosicao(int[][] matrizUm, int[][] matrizDois) {
        for (int i = 0; i < matrizUm.length; i++) {
            for (int j = 0; j < matrizUm[i].length; j++) {
                if (matrizUm[i][j] != matrizDois[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    static int getDistancia(int[][] matrizUm, int[][] matrizDois) {
        int passosLinha = getLinha(matrizUm) - getLinha(matrizDois);
        int passosColuna = getColuna(matrizUm) - getColuna(matrizDois);
        if (passosLinha < 0) {
            passosLinha = -passosLinha;
        }
        if (passosColuna < 0) {
            passosColuna = -passosColuna;
        }
        return passosLinha + passosColuna;
    }

    static void mostrarRegioes() {
        System.out.println("Qual região você mora?");
        System.out.println("         A B C D");
        System.out.println("Norte  - # # # #");
        System.out.println("Centro - # # # #");
        System.out.println("Sul    - # # # #");
    }

    static Usuario cadastrarUsuario() {
        System.out.println("Responda em minúsculas, exceto as regiões do mapa (Norte, Centro, Sul e A, B, C, D).");
        System.out.println("Nome: ");
        String nome = sc.next();
        System.out.println("Ano de Nascimento: ");
        int nascimento = sc.nextInt();
        System.out.println("Telefone: ");
        String telefone = sc.next();
        System.out.println("Moradia: ");
        String moradia = sc.next();

        mostrarRegioes();
        int[][] localizacao = new int[zonas.length][colunas.length];
        boolean valida = false;
        while (!valida) {
            System.out.println("Zona (Norte/Centro/Sul): ");
            String zona = sc.next();
            System.out.println("Coluna (A/B/C/D): ");
            String coluna = sc.next();
            localizacao = posicionar(zona, coluna);
            valida = false;
            for (int i = 0; i < localizacao.length; i++) {
                for (int j = 0; j < localizacao[i].length; j++) {
                    if (localizacao[i][j] == 1) {
                        valida = true;
                    }
                }
            }
            if (!valida) {
                System.out.println("Posição inválida. Digite exatamente como mostrado, por exemplo: Norte e B.");
            }
        }

        Usuario usuario = new Usuario(nome, nascimento, telefone, moradia, localizacao);
        lerPreferencias(usuario);
        return usuario;
    }

    static void lerPreferencias(Usuario usuario) {
        System.out.println("Preferências (digite 0 para não ter preferência nesse item):");
        System.out.println("Tipo de animal (ex: gato ou cachorro): ");
        usuario.prefTipo = sc.next();
        System.out.println("Raça (ex: persa): ");
        usuario.prefRaca = sc.next();
        System.out.println("Cor (ex: branco): ");
        usuario.prefCor = sc.next();
        System.out.println("Porte (ex: pequeno, médio ou grande): ");
        usuario.prefPorte = sc.next();
        System.out.println("Faixa etária (bebe, jovem ou idoso): ");
        usuario.prefFaixaEtaria = sc.next();
        System.out.println("Moradia ideal (casa ou apartamento): ");
        usuario.prefMoradia = sc.next();
        System.out.println("Perto de você? (1 = sim): ");
        usuario.prefPerto = sc.next();
    }

    static int getTotalDisponiveis(Animal[] animais) {
        int total = 0;
        for (int i = 0; i < animais.length; i++) {
            if (animais[i].disponivel) {
                total++;
            }
        }
        return total;
    }

    static void listarCatalogo(Animal[] animais) {
        int numero = 0;
        for (int i = 0; i < animais.length; i++) {
            if (animais[i].disponivel) {
                numero++;
                System.out.println("\n" + numero + ") " + animais[i].descrever());
            }
        }
    }

    static void adotarAnimal(Usuario usuario, Animal[] animais) {
        System.out.println("Número do animal para adotar (0 para voltar): ");
        int numero = sc.nextInt();
        int contador = 0;
        for (int i = 0; i < animais.length; i++) {
            if (animais[i].disponivel) {
                contador++;
                if (contador == numero) {
                    usuario.adotar(animais[i]);
                    System.out.println(animais[i].nome + " agora faz parte da sua família!");
                }
            }
        }
    }

    static String getAtributo(Animal animal, int opcao) {
        switch (opcao) {
            case 1:
                return animal.nome;
            case 2:
                return "" + animal.getIdade();
            case 3:
                return animal.tipo;
            case 4:
                return animal.raca;
            case 5:
                return animal.cor;
            case 6:
                return "" + animal.peso;
            case 7:
                return animal.porte;
            default:
                return "";
        }
    }

    static void listarNaPosicao(Animal[] animais, int[][] posicao) {
        int achados = 0;
        for (int i = 0; i < animais.length; i++) {
            if (animais[i].disponivel && mesmaPosicao(animais[i].localizacao, posicao)) {
                achados++;
                System.out.println("\n" + achados + ") " + animais[i].descrever());
            }
        }
        if (achados == 0) {
            System.out.println("Nenhum animal nesta posição.");
        }
    }

    static void buscarAnimais(Animal[] animais) {
        System.out.println("Pesquisar por...\n1) Nome | 2) Idade | 3) Tipo | 4) Raça | 5) Cor | 6) Peso | "
                + "7) Porte | 8) Localização\n> ");
        int opcao = sc.nextInt();

        if (opcao == 8) {
            int[][] posicao = new int[zonas.length][colunas.length];
            boolean valida = false;
            while (!valida) {
                System.out.println("Zona (Norte/Centro/Sul): ");
                String zona = sc.next();
                System.out.println("Coluna (A/B/C/D): ");
                String coluna = sc.next();
                posicao = posicionar(zona, coluna);
                valida = false;
                for (int i = 0; i < posicao.length; i++) {
                    for (int j = 0; j < posicao[i].length; j++) {
                        if (posicao[i][j] == 1) {
                            valida = true;
                        }
                    }
                }
                if (!valida) {
                    System.out.println("Posição inválida. Digite exatamente como mostrado, por exemplo: Norte e B.");
                }
            }
            listarNaPosicao(animais, posicao);
            return;
        }

        System.out.println("Pesquise: ");
        String pesquisa = sc.next();
        int achados = 0;
        for (int i = 0; i < animais.length; i++) {
            if (animais[i].disponivel && getAtributo(animais[i], opcao).equals(pesquisa)) {
                achados++;
                System.out.println("\n" + achados + ") " + animais[i].descrever());
            }
        }
        if (achados == 0) {
            System.out.println("Nenhum animal encontrado.");
        }
    }

    static void listarMeusAnimais(Usuario usuario) {
        for (int i = 0; i < usuario.qtdAdotados; i++) {
            System.out.println("\n" + (i + 1) + ") " + usuario.adotados[i].descrever());
        }
    }

    static void editarMeusAnimais(Usuario usuario) {
        if (usuario.qtdAdotados == 0) {
            System.out.println("Você ainda não adotou nenhum animal.");
            return;
        }

        listarMeusAnimais(usuario);
        System.out.println("Escolha o animal (0 para voltar): ");
        int numero = sc.nextInt();
        if (numero == 0) {
            return;
        }

        Animal animal = usuario.adotados[numero - 1];
        System.out.println("\n1) Doar " + animal.nome + " de volta ao abrigo\n2) Adicionar vacina\n"
                + "3) Alterar condição de saúde\n0) Voltar");
        System.out.println("> ");
        int opcao = sc.nextInt();

        switch (opcao) {
            case 1:
                usuario.doar(animal);
                System.out.println(animal.nome + " foi doado e voltou ao catálogo.");
                break;
            case 2:
                System.out.println("Nome da vacina: ");
                String vacina = sc.next();
                if (!vacina.equals("")) {
                    animal.ficha.setVacina(vacina);
                    System.out.println("Vacina '" + vacina + "' registrada para " + animal.nome + ".");
                }
                break;
            case 3:
                System.out.println("Condição de saúde: ");
                animal.ficha.condicaoSaude = sc.next();
                break;
            default:
                break;
        }
    }

    static void editarUsuario(Usuario usuario) {
        System.out.println("\n1) Nome | 2) Telefone | 3) Moradia | 4) Região | 5) Preferências | 0) Voltar");
        System.out.println("> ");
        int opcao = sc.nextInt();

        switch (opcao) {
            case 1:
                System.out.println("Novo nome: ");
                String novoNome = sc.next();
                if (!novoNome.equals("")) {
                    usuario.nome = novoNome;
                }
                break;
            case 2:
                System.out.println("Novo telefone: ");
                String novoTelefone = sc.next();
                if (!novoTelefone.equals("")) {
                    usuario.telefone = novoTelefone;
                }
                break;
            case 3:
                System.out.println("Nova moradia: ");
                String novaMoradia = sc.next();
                if (!novaMoradia.equals("")) {
                    usuario.moradia = novaMoradia;
                }
                break;
            case 4:
                mostrarRegioes();
                boolean valida = false;
                while (!valida) {
                    System.out.println("Zona (Norte/Centro/Sul): ");
                    String zona = sc.next();
                    System.out.println("Coluna (A/B/C/D): ");
                    String coluna = sc.next();
                    usuario.localizacao = posicionar(zona, coluna);
                    valida = false;
                    for (int i = 0; i < usuario.localizacao.length; i++) {
                        for (int j = 0; j < usuario.localizacao[i].length; j++) {
                            if (usuario.localizacao[i][j] == 1) {
                                valida = true;
                            }
                        }
                    }
                    if (!valida) {
                        System.out.println("Posição inválida. Digite exatamente como mostrado, por exemplo: Norte e B.");
                    }
                }
                break;
            case 5:
                lerPreferencias(usuario);
                break;
            default:
                break;
        }
    }

    static void verHistorico(Usuario usuario) {
        if (usuario.qtdAdotados == 0 && usuario.qtdDoados == 0) {
            System.out.println("Nenhuma atividade registrada.");
        }
        for (int i = 0; i < usuario.qtdAdotados; i++) {
            System.out.println("Adotou: " + usuario.adotados[i].nome);
        }
        for (int i = 0; i < usuario.qtdDoados; i++) {
            System.out.println("Doou: " + usuario.doados[i].nome);
        }
    }

    static void recomendar(Usuario usuario, Animal[] animais) {
        int escolhidas = 0;
        if (!usuario.prefTipo.equals("0")) {
            escolhidas++;
        }
        if (!usuario.prefRaca.equals("0")) {
            escolhidas++;
        }
        if (!usuario.prefCor.equals("0")) {
            escolhidas++;
        }
        if (!usuario.prefPorte.equals("0")) {
            escolhidas++;
        }
        if (!usuario.prefFaixaEtaria.equals("0")) {
            escolhidas++;
        }
        if (!usuario.prefMoradia.equals("0")) {
            escolhidas++;
        }
        if (!usuario.prefPerto.equals("0")) {
            escolhidas++;
        }

        if (escolhidas == 0) {
            System.out.println("Você não escolheu nenhuma preferência (todas estão em 0).");
            return;
        }

        Animal[] lista = new Animal[animais.length];
        int[] porcentagens = new int[animais.length];
        int total = 0;

        for (int i = 0; i < animais.length; i++) {
            Animal animal = animais[i];
            if (animal.disponivel) {
                int acertos = 0;
                if (usuario.prefTipo.equals(animal.tipo)) {
                    acertos++;
                }
                if (usuario.prefRaca.equals(animal.raca)) {
                    acertos++;
                }
                if (usuario.prefCor.equals(animal.cor)) {
                    acertos++;
                }
                if (usuario.prefPorte.equals(animal.porte)) {
                    acertos++;
                }
                if (usuario.prefFaixaEtaria.equals(animal.getFaixaEtaria())) {
                    acertos++;
                }
                if (usuario.prefMoradia.equals(animal.moradiaIdeal)) {
                    acertos++;
                }
                if (usuario.prefPerto.equals("1") && getDistancia(animal.localizacao, usuario.localizacao) <= 2) {
                    acertos++;
                }
                lista[total] = animal;
                porcentagens[total] = acertos * 100 / escolhidas;
                total++;
            }
        }

        for (int i = 0; i < total; i++) {
            for (int j = i + 1; j < total; j++) {
                if (porcentagens[j] > porcentagens[i]) {
                    Animal guardaAnimal = lista[i];
                    lista[i] = lista[j];
                    lista[j] = guardaAnimal;

                    int guardaPorcentagem = porcentagens[i];
                    porcentagens[i] = porcentagens[j];
                    porcentagens[j] = guardaPorcentagem;
                }
            }
        }

        for (int i = 0; i < total; i++) {
            System.out.println((i + 1) + ") " + lista[i].nome + " | Compatibilidade: " + porcentagens[i] + "%");
        }
    }

    static void mostrarMapa(Animal[] animais) {
        int[][] contagem = new int[zonas.length][colunas.length];
        for (int indice = 0; indice < animais.length; indice++) {
            Animal animal = animais[indice];
            if (animal.disponivel) {
                for (int i = 0; i < zonas.length; i++) {
                    for (int j = 0; j < colunas.length; j++) {
                        contagem[i][j] = contagem[i][j] + animal.localizacao[i][j];
                    }
                }
            }
        }

        String[] nomesNoMapa = {"Norte  ", "Centro ", "Sul    "};

        System.out.println("\n        A B C D");
        for (int i = 0; i < zonas.length; i++) {
            String textoLinha = nomesNoMapa[i];
            for (int j = 0; j < colunas.length; j++) {
                if (contagem[i][j] == 0) {
                    textoLinha = textoLinha + " .";
                } else {
                    textoLinha = textoLinha + " " + contagem[i][j];
                }
            }
            System.out.println(textoLinha);
        }

        System.out.println("\nEscolha uma posição para ver os animais disponíveis nela:");
        int[][] posicao = new int[zonas.length][colunas.length];
        boolean valida = false;
        while (!valida) {
            System.out.println("Zona (Norte/Centro/Sul): ");
            String zona = sc.next();
            System.out.println("Coluna (A/B/C/D): ");
            String coluna = sc.next();
            posicao = posicionar(zona, coluna);
            valida = false;
            for (int i = 0; i < posicao.length; i++) {
                for (int j = 0; j < posicao[i].length; j++) {
                    if (posicao[i][j] == 1) {
                        valida = true;
                    }
                }
            }
            if (!valida) {
                System.out.println("Posição inválida. Digite exatamente como mostrado, por exemplo: Norte e B.");
            }
        }
        listarNaPosicao(animais, posicao);
    }

    // ======================MAIN========================

    public static void main(String[] args) {
        Animal[] animais = new Animal[10];
        animais[0] = new Animal("thor", 2020, "cachorro", "labrador", "caramelo", 30, "grande", "casa", posicionar("Norte", "B"), true);
        animais[1] = new Animal("mia", 2022, "gato", "siamês", "creme", 4, "pequeno", "apartamento", posicionar("Centro", "C"), true);
        animais[2] = new Animal("bob", 2015, "cachorro", "vira-lata", "preto", 15, "médio", "casa", posicionar("Sul", "A"), true);
        animais[3] = new Animal("luna", 2024, "gato", "persa", "branco", 3, "pequeno", "apartamento", posicionar("Norte", "D"), true);
        animais[4] = new Animal("rex", 2018, "cachorro", "pastor alemão", "marrom", 35, "grande", "casa", posicionar("Centro", "A"), true);
        animais[5] = new Animal("nina", 2021, "gato", "vira-lata", "tricolor", 5, "pequeno", "apartamento", posicionar("Sul", "D"), true);
        animais[6] = new Animal("pipoca", 2025, "cachorro", "poodle", "branco", 6, "pequeno", "apartamento", posicionar("Norte", "A"), true);
        animais[7] = new Animal("frajola", 2016, "gato", "vira-lata", "preto e branco", 6, "médio", "apartamento", posicionar("Centro", "D"), true);
        animais[8] = new Animal("mel", 2019, "cachorro", "golden retriever", "dourado", 28, "grande", "casa", posicionar("Sul", "B"), true);
        animais[9] = new Animal("tom", 2023, "gato", "maine coon", "cinza", 8, "médio", "apartamento", posicionar("Centro", "B"), true);

        Usuario usuarioAtual = new Usuario("", 0, "", "", new int[3][4]);
        System.out.println("1) Cadastrar\n2) Entrar como convidado\n3) Sair\n");
        int opcaoInicial = sc.nextInt();
        switch (opcaoInicial) {
            case 1:
                usuarioAtual = cadastrarUsuario();
                break;
            case 2:
                break;
            default:
                return;
        }

        while (true) {
            System.out.println("\n1) Entrar no perfil | 2) Listar Catálogo | 3) Buscar animais | 4) Recomendar | "
                    + "5) Editar meus animais | 6) Listar meus animais | 7) Mapa | 8) Editar perfil | "
                    + "9) Histórico | 10) Sair\n");
            int opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    usuarioAtual.entrarNoPerfil();
                    break;
                case 2:
                    listarCatalogo(animais);
                    adotarAnimal(usuarioAtual, animais);
                    break;
                case 3:
                    buscarAnimais(animais);
                    break;
                case 4:
                    recomendar(usuarioAtual, animais);
                    break;
                case 5:
                    editarMeusAnimais(usuarioAtual);
                    break;
                case 6:
                    listarMeusAnimais(usuarioAtual);
                    break;
                case 7:
                    mostrarMapa(animais);
                    break;
                case 8:
                    editarUsuario(usuarioAtual);
                    break;
                case 9:
                    verHistorico(usuarioAtual);
                    break;
                default:
                    return;
            }
        }
    }
}
