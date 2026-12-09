/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package br.com.gastrodesconto.app;

import br.com.gastrodesconto.conexao.Conexao;
import br.com.gastrodesconto.dao.RestauranteDAO;
import br.com.gastrodesconto.model.Restaurante;
import br.com.gastrodesconto.repository.RestauranteRepository;
import br.com.gastrodesconto.service.RestauranteService;
import java.sql.Connection;
import java.sql.SQLException;
import br.com.gastrodesconto.dao.UsuarioDAO;
import br.com.gastrodesconto.model.Usuario;
import br.com.gastrodesconto.repository.UsuarioRepository;
import br.com.gastrodesconto.service.UsuarioService;
import br.com.gastrodesconto.util.SenhaUtil;
import br.com.gastrodesconto.dao.AvaliacaoDAO;
import br.com.gastrodesconto.model.Avaliacao;
import br.com.gastrodesconto.repository.AvaliacaoRepository;
import br.com.gastrodesconto.service.AvaliacaoService;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import br.com.gastrodesconto.dao.CupomDAO;
import br.com.gastrodesconto.model.Cupom;
import br.com.gastrodesconto.repository.CupomRepository;
import br.com.gastrodesconto.service.CupomService;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class GastroDescontoRefatorado {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("GASTRODESCONTO - TESTES DO SISTEMA");
        System.out.println("====================================");

        testarConexao();
        testarCadastroRestaurante();
        testarCadastroUsuario();
        testarCadastroAvaliacao();
        testarCadastroCupom();
        testarListagem();
        testarRegrasNegocio();
    }

    private static void testarConexao() {

        System.out.println("\nTESTE 1 - Conexao com o MySQL");

        try (Connection conn = Conexao.conectar()) {

            if (!conn.isValid(5)) {
                throw new SQLException("Conexao invalida.");
            }

            System.out.println("Conexao realizada com sucesso!");
            System.out.println("RESULTADO: APROVADO");

        } catch (Exception e) {

            System.out.println("Erro ao conectar ao banco.");
            System.out.println("RESULTADO: REPROVADO");
            e.printStackTrace();
        }
    }

    private static void testarCadastroRestaurante() {

        System.out.println("\nTESTE 2 - Cadastro de restaurante");

        try {

            RestauranteRepository repository =
                    new RestauranteDAO();

            RestauranteService service =
                    new RestauranteService(repository);

            String nome = "Restaurante Teste "
                    + System.currentTimeMillis();

            Restaurante restaurante = new Restaurante(
                    nome,
                    "Rua das Flores, 100",
                    "Italiano",
                    "54999999999"
            );

            service.cadastrar(restaurante);

            if (!repository.existePorNome(nome)) {
                throw new IllegalStateException(
                        "Restaurante nao encontrado no banco.");
            }

            System.out.println("Restaurante cadastrado com sucesso!");
            System.out.println("Nome: " + restaurante.getNome());
            System.out.println("RESULTADO: APROVADO");

        } catch (Exception e) {

            System.out.println("Erro ao cadastrar restaurante.");
            System.out.println("RESULTADO: REPROVADO");
            e.printStackTrace();
        }
    }
    private static void testarCadastroUsuario() {

    System.out.println("\nTESTE 3 - Cadastro de usuario");

    try {

        UsuarioRepository repository = new UsuarioDAO();

        UsuarioService service =
                new UsuarioService(repository);

        String email = "teste"
                + System.currentTimeMillis()
                + "@exemplo.com";

        String senhaOriginal = "Teste@123";

        Usuario usuario = new Usuario(
                "Usuario Teste",
                email,
                senhaOriginal,
                "Cliente"
        );

        service.cadastrar(usuario);

        if (!repository.existePorEmail(email)) {
            throw new IllegalStateException(
                    "Usuario nao encontrado no banco.");
        }

        if (senhaOriginal.equals(usuario.getSenha())
                || !SenhaUtil.verificarSenha(
                        senhaOriginal, usuario.getSenha())) {

            throw new IllegalStateException(
                    "Falha na protecao da senha.");
        }

        System.out.println("Usuario cadastrado com sucesso!");
        System.out.println("E-mail: " + email);
        System.out.println("Senha protegida com BCrypt!");
        System.out.println("RESULTADO: APROVADO");

    } catch (Exception e) {

        System.out.println("Erro ao cadastrar usuario.");
        System.out.println("RESULTADO: REPROVADO");
        e.printStackTrace();
        }
    }
    private static void testarCadastroAvaliacao() {

    System.out.println("\nTESTE 4 - Cadastro de avaliacao");

    try {

        AvaliacaoRepository repository =
                new AvaliacaoDAO();

        RestauranteRepository restauranteRepository =
                new RestauranteDAO();

        AvaliacaoService service =
                new AvaliacaoService(
                        repository, restauranteRepository);

        String restaurante =
                "Restaurante Teste 1796794702790";

        String comentario = "Excelente atendimento! Teste "
                + System.currentTimeMillis();

        Avaliacao avaliacao = new Avaliacao(
                restaurante,
                5,
                comentario
        );

        service.cadastrar(avaliacao);

        String sql = "SELECT 1 FROM avaliacao "
                + "WHERE restaurante = ? "
                + "AND nota = ? AND comentario = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, restaurante);
            stmt.setInt(2, 5);
            stmt.setString(3, comentario);

            try (ResultSet rs = stmt.executeQuery()) {

                if (!rs.next()) {
                    throw new IllegalStateException(
                            "Avaliacao nao encontrada no banco.");
                }
            }
        }

        System.out.println("Avaliacao cadastrada com sucesso!");
        System.out.println("Restaurante: " + restaurante);
        System.out.println("Nota: " + avaliacao.getNota());
        System.out.println("RESULTADO: APROVADO");

    } catch (Exception e) {

        System.out.println("Erro ao cadastrar avaliacao.");
        System.out.println("RESULTADO: REPROVADO");
        e.printStackTrace();
        }
    }
    private static void testarCadastroCupom() {

    System.out.println("\nTESTE 5 - Cadastro de cupom");

    try {

        CupomRepository repository = new CupomDAO();

        RestauranteRepository restauranteRepository =
                new RestauranteDAO();

        CupomService service = new CupomService(
                repository, restauranteRepository);

        String restaurante =
                "Restaurante Teste 1796794702790";

        String validade = LocalDate.now()
                .plusDays(30)
                .format(DateTimeFormatter.ofPattern("dd/MM/uuuu"));

        Cupom cupom = new Cupom(
                restaurante,
                validade,
                "25%"
        );

        service.cadastrar(cupom);

        String sql = "SELECT 1 FROM cupom "
                + "WHERE restaurante = ? "
                + "AND validade = ? AND desconto = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, restaurante);
            stmt.setString(2, validade);
            stmt.setString(3, "25%");

            try (ResultSet rs = stmt.executeQuery()) {

                if (!rs.next()) {
                    throw new IllegalStateException(
                            "Cupom nao encontrado no banco.");
                }
            }
        }

        if (!service.estaValido(cupom)) {
            throw new IllegalStateException(
                    "O cupom deveria estar valido.");
        }

        System.out.println("Cupom cadastrado com sucesso!");
        System.out.println("Restaurante: " + restaurante);
        System.out.println("Validade: " + validade);
        System.out.println("Desconto: " + cupom.getDesconto());
        System.out.println("RESULTADO: APROVADO");

    } catch (Exception e) {

        System.out.println("Erro ao cadastrar cupom.");
        System.out.println("RESULTADO: REPROVADO");
        e.printStackTrace();
        }
    }
    private static void testarListagem() {

    System.out.println("\nTESTE 6 - Listagem de dados");

    try {

        RestauranteRepository restauranteRepository =
                new RestauranteDAO();

        CupomRepository cupomRepository =
                new CupomDAO();

        RestauranteService restauranteService =
                new RestauranteService(restauranteRepository);

        CupomService cupomService =
                new CupomService(
                        cupomRepository, restauranteRepository);

        List<Restaurante> restaurantes =
                restauranteService.listarTodos();

        List<Cupom> cupons =
                cupomService.listarTodos();

        List<Cupom> disponiveis =
                cupomService.listarDisponiveis();

        if (restaurantes.isEmpty()) {
            throw new IllegalStateException(
                    "Nenhum restaurante encontrado.");
        }

        if (cupons.isEmpty()) {
            throw new IllegalStateException(
                    "Nenhum cupom encontrado.");
        }

        System.out.println("\nRESTAURANTES CADASTRADOS:");

        for (Restaurante restaurante : restaurantes) {
            System.out.println(
                    restaurante.getNome() + " - "
                    + restaurante.getCategoria());
        }

        System.out.println("\nTODOS OS CUPONS:");

        for (Cupom cupom : cupons) {
            System.out.println(
                    cupom.getRestaurante() + " - "
                    + cupom.getDesconto() + " - "
                    + cupom.getValidade());
        }

        System.out.println("\nCUPONS DISPONIVEIS:");

        for (Cupom cupom : disponiveis) {
            System.out.println(
                    cupom.getRestaurante() + " - "
                    + cupom.getDesconto() + " - "
                    + cupom.getValidade());
        }

        DateTimeFormatter formato =
                DateTimeFormatter.ofPattern("dd/MM/uuuu")
                        .withResolverStyle(
                                java.time.format.ResolverStyle.STRICT);

        int quantidadeEsperada = 0;

        for (Cupom cupom : cupons) {

            boolean valido;

            try {
                valido = !LocalDate.parse(
                        cupom.getValidade(), formato)
                        .isBefore(LocalDate.now());

            } catch (java.time.format.DateTimeParseException
                     | NullPointerException e) {
                valido = false;
            }

            boolean presente = disponiveis.stream()
                    .anyMatch(c -> c.getId() == cupom.getId());

            if (valido != presente) {
                throw new IllegalStateException(
                        "Falha na filtragem dos cupons.");
            }

            if (valido) {
                quantidadeEsperada++;
            }
        }

        if (disponiveis.size() != quantidadeEsperada) {
            throw new IllegalStateException(
                    "Quantidade incorreta de cupons disponiveis.");
        }

        System.out.println("\nTotal de restaurantes: "
                + restaurantes.size());

        System.out.println("Total de cupons: "
                + cupons.size());

        System.out.println("Cupons disponiveis: "
                + disponiveis.size());

        System.out.println("Cupons indisponiveis: "
                + (cupons.size() - disponiveis.size()));

        System.out.println("Filtragem realizada corretamente!");
        System.out.println("RESULTADO: APROVADO");

    } catch (Exception e) {

        System.out.println("Erro ao listar os dados.");
        System.out.println("RESULTADO: REPROVADO");
        e.printStackTrace();
        }
    }
    private static void testarRegrasNegocio() {

    System.out.println("\nTESTE 7 - Validacao das regras de negocio");

    try {

        RestauranteRepository restauranteRepository =
                new RestauranteDAO();

        UsuarioRepository usuarioRepository =
                new UsuarioDAO();

        RestauranteService restauranteService =
                new RestauranteService(restauranteRepository);

        UsuarioService usuarioService =
                new UsuarioService(usuarioRepository);

        AvaliacaoService avaliacaoService =
                new AvaliacaoService(
                        new AvaliacaoDAO(),
                        restauranteRepository);

        CupomService cupomService =
                new CupomService(
                        new CupomDAO(),
                        restauranteRepository);

        String restaurante =
                "Restaurante Teste 1796794702790";

        String inexistente =
                "Inexistente " + System.nanoTime();

        String validadeFutura = LocalDate.now()
                .plusDays(30)
                .format(DateTimeFormatter.ofPattern("dd/MM/uuuu"));

        String validadeVencida = LocalDate.now()
                .minusDays(1)
                .format(DateTimeFormatter.ofPattern("dd/MM/uuuu"));

        verificarRejeicao(
                "Restaurante com nome vazio",
                () -> restauranteService.cadastrar(
                        new Restaurante(
                                "",
                                "Rua Teste, 100",
                                "Italiano",
                                "54999999999")));

        verificarRejeicao(
                "Usuario com e-mail invalido",
                () -> usuarioService.cadastrar(
                        new Usuario(
                                "Usuario Teste",
                                "email-invalido",
                                "Teste@123",
                                "Cliente")));

        String email = "duplicado"
                + System.currentTimeMillis()
                + "@exemplo.com";

        usuarioService.cadastrar(
                new Usuario(
                        "Usuario Teste",
                        email,
                        "Teste@123",
                        "Cliente"));

        verificarRejeicao(
                "Usuario com e-mail duplicado",
                () -> usuarioService.cadastrar(
                        new Usuario(
                                "Outro Usuario",
                                email,
                                "Teste@123",
                                "Cliente")));

        verificarRejeicao(
                "Avaliacao com nota invalida",
                () -> avaliacaoService.cadastrar(
                        new Avaliacao(
                                restaurante,
                                6,
                                "Nota invalida")));

        verificarRejeicao(
                "Avaliacao de restaurante inexistente",
                () -> avaliacaoService.cadastrar(
                        new Avaliacao(
                                inexistente,
                                5,
                                "Teste")));

        verificarRejeicao(
                "Cupom com validade vencida",
                () -> cupomService.cadastrar(
                        new Cupom(
                                restaurante,
                                validadeVencida,
                                "20%")));

        verificarRejeicao(
                "Cupom com data inexistente",
                () -> cupomService.cadastrar(
                        new Cupom(
                                restaurante,
                                "31/02/2099",
                                "20%")));

        verificarRejeicao(
                "Cupom com desconto superior a 100%",
                () -> cupomService.cadastrar(
                        new Cupom(
                                restaurante,
                                validadeFutura,
                                "150%")));

        verificarRejeicao(
                "Cupom de restaurante inexistente",
                () -> cupomService.cadastrar(
                        new Cupom(
                                inexistente,
                                validadeFutura,
                                "20%")));

        System.out.println(
                "\nTodas as regras de negocio foram validadas!");

        System.out.println("RESULTADO: APROVADO");

    } catch (Exception e) {

        System.out.println("Falha na validacao das regras.");
        System.out.println("RESULTADO: REPROVADO");
        e.printStackTrace();
        }
    }
    private static void verificarRejeicao(
        String descricao, Runnable operacao) {

    try {

        operacao.run();

    } catch (IllegalArgumentException e) {

        System.out.println("\n[OK] " + descricao);
        System.out.println("Motivo: " + e.getMessage());
        return;
    }

    throw new IllegalStateException(
            "O sistema deveria rejeitar: " + descricao);
    }
}