package com.redesocial;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

import com.redesocial.dao.CurtidaDAO;
import com.redesocial.dao.MidiaDAO;
import com.redesocial.dao.PublicacaoDAO;
import com.redesocial.dao.UsuarioDAO;
import com.redesocial.model.Curtida;
import com.redesocial.model.Midia;
import com.redesocial.model.Publicacao;
import com.redesocial.model.Usuario;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private static final PublicacaoDAO publicacaoDAO = new PublicacaoDAO();
    private static final MidiaDAO midiaDAO = new MidiaDAO();
    private static final CurtidaDAO curtidaDAO = new CurtidaDAO();
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Lê um inteiro do scanner com tratamento de erro.
     * @param prompt mensagem a exibir
     * @return inteiro lido ou -1 se inválido
     */
    private static int lerInteiro(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.err.println(" Erro: Digite um número válido!");
            return -1;
        }
    }

    /**
     * Valida se uma string é não-vazia e não é apenas espaços.
     * @param valor string a validar
     * @param nomeCampo nome do campo para mensagem de erro
     * @return true se válida, false caso contrário
     */
    private static boolean validarCampo(String valor, String nomoCampo) {
        if (valor.isBlank()) {
            System.err.println(" Erro: O campo '" + nomoCampo + "' não pode ser vazio!");
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("=== Rede Social BD - CRUD Console ===");
        while (true) {
            System.out.println("\nEscolha a entidade:");
            System.out.println("1. Usuario");
            System.out.println("2. Publicacao");
            System.out.println("3. Midia");
            System.out.println("4. Curtida");
            System.out.println("0. Sair");
            System.out.print("Opção: ");
            String option = scanner.nextLine().trim();

            try {
                switch (option) {
                    case "1":
                        menuUsuario();
                        break;
                    case "2":
                        menuPublicacao();
                        break;
                    case "3":
                        menuMidia();
                        break;
                    case "4":
                        menuCurtida();
                        break;
                    case "0":
                        System.out.println("Saindo...");
                        return;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (SQLException ex) {
                System.err.println("Erro de banco de dados: " + ex.getMessage());
            }
        }
    }

    private static void menuUsuario() throws SQLException {
        System.out.println("\n-- CRUD Usuario --");
        System.out.println("1. Criar usuario");
        System.out.println("2. Listar todos");
        System.out.println("3. Buscar por id");
        System.out.println("4. Atualizar usuario");
        System.out.println("5. Excluir usuario");
        System.out.println("0. Voltar");
        System.out.print("Opção: ");
        switch (scanner.nextLine().trim()) {
            case "1":
                criarUsuario();
                break;
            case "2":
                listarUsuarios();
                break;
            case "3":
                buscarUsuarioPorId();
                break;
            case "4":
                atualizarUsuario();
                break;
            case "5":
                excluirUsuario();
                break;
            case "0":
                break;
            default:
                System.out.println("Opção inválida.");
        }
    }

    private static void criarUsuario() throws SQLException {
        try {
            System.out.println("-- Criar Usuario --");
            System.out.print("Nome: ");
            String nome = scanner.nextLine();
            if (!validarCampo(nome, "nome")) return;

            System.out.print("Email: ");
            String email = scanner.nextLine();
            if (!validarCampo(email, "email")) return;

            System.out.print("Username: ");
            String username = scanner.nextLine();
            if (!validarCampo(username, "username")) return;

            System.out.print("Senha: ");
            String senha = scanner.nextLine();
            if (!validarCampo(senha, "senha")) return;

            System.out.print("Foto perfil: ");
            String fotoPerfil = scanner.nextLine();
            if (!validarCampo(fotoPerfil, "foto perfil")) return;

            System.out.print("Bio: ");
            String bio = scanner.nextLine();
            if (!validarCampo(bio, "bio")) return;

            LocalDate dataCadastro = LocalDate.now();
            System.out.println("Data cadastro definida como: " + dataCadastro);

            Usuario usuario = new Usuario(nome, email, username, senha, fotoPerfil, bio, dataCadastro);
            usuarioDAO.create(usuario);
            System.out.println(" Usuario criado com sucesso: " + usuario);
        } catch (SQLException ex) {
            System.err.println(" Erro ao criar usuario: " + ex.getMessage());
        }
    }

    private static void listarUsuarios() throws SQLException {
        try {
            List<Usuario> usuarios = usuarioDAO.findAll();
            if (usuarios.isEmpty()) {
                System.out.println("  Nenhum usuario encontrado.");
            } else {
                System.out.println(" Total de usuarios: " + usuarios.size());
                usuarios.forEach(System.out::println);
            }
        } catch (SQLException ex) {
            System.err.println(" Erro ao listar usuarios: " + ex.getMessage());
        }
    }

    private static void buscarUsuarioPorId() throws SQLException {
        try {
            int id = lerInteiro("ID do usuario: ");
            if (id == -1) return;

            Usuario usuario = usuarioDAO.findById(id);
            if (usuario != null) {
                System.out.println(" " + usuario);
            } else {
                System.err.println(" Usuario com ID " + id + " não encontrado.");
            }
        } catch (SQLException ex) {
            System.err.println(" Erro ao buscar usuario: " + ex.getMessage());
        }
    }

    private static void atualizarUsuario() throws SQLException {
        try {
            int id = lerInteiro("ID do usuario: ");
            if (id == -1) return;

            Usuario usuario = usuarioDAO.findById(id);
            if (usuario == null) {
                System.err.println(" Usuario com ID " + id + " não encontrado.");
                return;
            }

            System.out.print("Nome [" + usuario.getNome() + "]: ");
            String nome = scanner.nextLine();
            if (!nome.isBlank()) usuario.setNome(nome);

            System.out.print("Email [" + usuario.getEmail() + "]: ");
            String email = scanner.nextLine();
            if (!email.isBlank()) usuario.setEmail(email);

            System.out.print("Username [" + usuario.getUsername() + "]: ");
            String username = scanner.nextLine();
            if (!username.isBlank()) usuario.setUsername(username);

            System.out.print("Senha [********]: ");
            String senha = scanner.nextLine();
            if (!senha.isBlank()) usuario.setSenha(senha);

            System.out.print("Foto perfil [" + usuario.getFotoPerfil() + "]: ");
            String fotoPerfil = scanner.nextLine();
            if (!fotoPerfil.isBlank()) usuario.setFotoPerfil(fotoPerfil);

            System.out.print("Bio [" + usuario.getBio() + "]: ");
            String bio = scanner.nextLine();
            if (!bio.isBlank()) usuario.setBio(bio);

            boolean updated = usuarioDAO.update(usuario);
            if (updated) {
                System.out.println(" Usuario atualizado com sucesso.");
            } else {
                System.err.println(" Falha ao atualizar usuario.");
            }
        } catch (SQLException ex) {
            System.err.println(" Erro ao atualizar usuario: " + ex.getMessage());
        }
    }

    private static void excluirUsuario() throws SQLException {
        try {
            int id = lerInteiro("ID do usuario: ");
            if (id == -1) return;

            boolean deleted = usuarioDAO.deleteCascade(id);
            if (deleted) {
                System.out.println(" Usuario e seus registros dependentes foram excluídos com sucesso.");
            } else {
                System.err.println(" Usuario com ID " + id + " não encontrado ou não foi excluído.");
            }
        } catch (SQLException ex) {
            System.err.println(" Erro ao excluir usuario: " + ex.getMessage());
        }
    }

    private static void menuPublicacao() throws SQLException {
        System.out.println("\n-- CRUD Publicacao --");
        System.out.println("1. Criar publicacao");
        System.out.println("2. Listar todas");
        System.out.println("3. Buscar por id");
        System.out.println("4. Atualizar publicacao");
        System.out.println("5. Excluir publicacao");
        System.out.println("0. Voltar");
        System.out.print("Opção: ");
        switch (scanner.nextLine().trim()) {
            case "1":
                criarPublicacao();
                break;
            case "2":
                listarPublicacoes();
                break;
            case "3":
                buscarPublicacaoPorId();
                break;
            case "4":
                atualizarPublicacao();
                break;
            case "5":
                excluirPublicacao();
                break;
            case "0":
                break;
            default:
                System.out.println("Opção inválida.");
        }
    }

    private static void criarPublicacao() throws SQLException {
        try {
            System.out.println("-- Criar Publicacao --");
            System.out.print("Legenda: ");
            String legenda = scanner.nextLine();
            if (!validarCampo(legenda, "legenda")) return;

            LocalDateTime dataPublicacao = LocalDateTime.now();
            System.out.println("Data publicacao definida como: " + dataPublicacao.format(DATE_TIME_FORMATTER));

            System.out.print("Tipo (story/default): ");
            String tipo = scanner.nextLine();
            if (!validarCampo(tipo, "tipo")) return;

            System.out.print("Localizacao: ");
            String localizacao = scanner.nextLine();
            if (!validarCampo(localizacao, "localizacao")) return;

            int idUsuario = lerInteiro("ID do usuario: ");
            if (idUsuario == -1) return;

            Publicacao publicacao = new Publicacao(legenda, dataPublicacao, tipo, localizacao, idUsuario);
            publicacaoDAO.create(publicacao);
            System.out.println(" Publicacao criada com sucesso: " + publicacao);
        } catch (SQLException ex) {
            System.err.println(" Erro ao criar publicacao: " + ex.getMessage());
        }
    }

    private static void listarPublicacoes() throws SQLException {
        try {
            List<Publicacao> publicacoes = publicacaoDAO.findAll();
            if (publicacoes.isEmpty()) {
                System.out.println("  Nenhuma publicacao encontrada.");
            } else {
                System.out.println(" Total de publicacoes: " + publicacoes.size());
                publicacoes.forEach(System.out::println);
            }
        } catch (SQLException ex) {
            System.err.println(" Erro ao listar publicacoes: " + ex.getMessage());
        }
    }

    private static void buscarPublicacaoPorId() throws SQLException {
        try {
            int id = lerInteiro("ID da publicacao: ");
            if (id == -1) return;

            Publicacao publicacao = publicacaoDAO.findById(id);
            if (publicacao != null) {
                System.out.println(" " + publicacao);
            } else {
                System.err.println(" Publicacao com ID " + id + " não encontrada.");
            }
        } catch (SQLException ex) {
            System.err.println(" Erro ao buscar publicacao: " + ex.getMessage());
        }
    }

    private static void atualizarPublicacao() throws SQLException {
        try {
            int id = lerInteiro("ID da publicacao: ");
            if (id == -1) return;

            Publicacao publicacao = publicacaoDAO.findById(id);
            if (publicacao == null) {
                System.err.println(" Publicacao com ID " + id + " não encontrada.");
                return;
            }

            System.out.print("Legenda [" + publicacao.getLegenda() + "]: ");
            String legenda = scanner.nextLine();
            if (!legenda.isBlank()) publicacao.setLegenda(legenda);

            System.out.print("Tipo [" + publicacao.getTipo() + "]: ");
            String tipo = scanner.nextLine();
            if (!tipo.isBlank()) publicacao.setTipo(tipo);

            System.out.print("Localizacao [" + publicacao.getLocalizacao() + "]: ");
            String localizacao = scanner.nextLine();
            if (!localizacao.isBlank()) publicacao.setLocalizacao(localizacao);

            boolean updated = publicacaoDAO.update(publicacao);
            if (updated) {
                System.out.println(" Publicacao atualizada com sucesso (data definida como agora).");
            } else {
                System.err.println(" Falha ao atualizar publicacao.");
            }
        } catch (SQLException ex) {
            System.err.println(" Erro ao atualizar publicacao: " + ex.getMessage());
        }
    }

    private static void excluirPublicacao() throws SQLException {
        try {
            int id = lerInteiro("ID da publicacao: ");
            if (id == -1) return;

            boolean deleted = publicacaoDAO.delete(id);
            if (deleted) {
                System.out.println(" Publicacao excluída com sucesso.");
            } else {
                System.err.println(" Publicacao com ID " + id + " não encontrada ou não foi excluída.");
            }
        } catch (SQLException ex) {
            System.err.println(" Erro ao excluir publicacao: " + ex.getMessage());
        }
    }

    private static void menuMidia() throws SQLException {
        System.out.println("\n-- CRUD Midia --");
        System.out.println("1. Criar midia");
        System.out.println("2. Listar todas");
        System.out.println("3. Buscar por id");
        System.out.println("4. Atualizar midia");
        System.out.println("5. Excluir midia");
        System.out.println("0. Voltar");
        System.out.print("Opção: ");
        switch (scanner.nextLine().trim()) {
            case "1":
                criarMidia();
                break;
            case "2":
                listarMidias();
                break;
            case "3":
                buscarMidiaPorId();
                break;
            case "4":
                atualizarMidia();
                break;
            case "5":
                excluirMidia();
                break;
            case "0":
                break;
            default:
                System.out.println("Opção inválida.");
        }
    }

    private static void criarMidia() throws SQLException {
        try {
            System.out.println("-- Criar Midia --");
            System.out.print("Tipo (FOTO/VIDEO): ");
            String tipo = scanner.nextLine();
            if (!validarCampo(tipo, "tipo")) return;

            System.out.print("URL do arquivo: ");
            String urlArquivo = scanner.nextLine();
            if (!validarCampo(urlArquivo, "url do arquivo")) return;

            int idPublicacao = lerInteiro("ID da publicacao: ");
            if (idPublicacao == -1) return;

            Midia midia = new Midia(tipo, urlArquivo, idPublicacao);
            midiaDAO.create(midia);
            System.out.println(" Midia criada com sucesso: " + midia);
        } catch (SQLException ex) {
            System.err.println(" Erro ao criar midia: " + ex.getMessage());
        }
    }

    private static void listarMidias() throws SQLException {
        try {
            List<Midia> midias = midiaDAO.findAll();
            if (midias.isEmpty()) {
                System.out.println("  Nenhuma midia encontrada.");
            } else {
                System.out.println(" Total de midias: " + midias.size());
                midias.forEach(System.out::println);
            }
        } catch (SQLException ex) {
            System.err.println(" Erro ao listar midias: " + ex.getMessage());
        }
    }

    private static void buscarMidiaPorId() throws SQLException {
        try {
            int id = lerInteiro("ID da midia: ");
            if (id == -1) return;

            Midia midia = midiaDAO.findById(id);
            if (midia != null) {
                System.out.println(" " + midia);
            } else {
                System.err.println(" Midia com ID " + id + " não encontrada.");
            }
        } catch (SQLException ex) {
            System.err.println(" Erro ao buscar midia: " + ex.getMessage());
        }
    }

    private static void atualizarMidia() throws SQLException {
        try {
            int id = lerInteiro("ID da midia: ");
            if (id == -1) return;

            Midia midia = midiaDAO.findById(id);
            if (midia == null) {
                System.err.println(" Midia com ID " + id + " não encontrada.");
                return;
            }

            System.out.print("Tipo [" + midia.getTipo() + "]: ");
            String tipo = scanner.nextLine();
            if (!tipo.isBlank()) midia.setTipo(tipo);

            System.out.print("URL do arquivo [" + midia.getUrlArquivo() + "]: ");
            String urlArquivo = scanner.nextLine();
            if (!urlArquivo.isBlank()) midia.setUrlArquivo(urlArquivo);

            boolean updated = midiaDAO.update(midia);
            if (updated) {
                System.out.println(" Midia atualizada com sucesso.");
            } else {
                System.err.println(" Falha ao atualizar midia.");
            }
        } catch (SQLException ex) {
            System.err.println(" Erro ao atualizar midia: " + ex.getMessage());
        }
    }

    private static void excluirMidia() throws SQLException {
        try {
            int id = lerInteiro("ID da midia: ");
            if (id == -1) return;

            boolean deleted = midiaDAO.delete(id);
            if (deleted) {
                System.out.println(" Midia excluída com sucesso.");
            } else {
                System.err.println(" Midia com ID " + id + " não encontrada ou não foi excluída.");
            }
        } catch (SQLException ex) {
            System.err.println(" Erro ao excluir midia: " + ex.getMessage());
        }
    }

    private static void menuCurtida() throws SQLException {
        System.out.println("\n-- CRUD Curtida --");
        System.out.println("1. Criar curtida");
        System.out.println("2. Listar todas");
        System.out.println("3. Buscar por id");
        System.out.println("4. Excluir curtida");
        System.out.println("0. Voltar");
        System.out.print("Opção: ");
        switch (scanner.nextLine().trim()) {
            case "1":
                criarCurtida();
                break;
            case "2":
                listarCurtidas();
                break;
            case "3":
                buscarCurtidaPorId();
                break;
            case "4":
                excluirCurtida();
                break;
            case "0":
                break;
            default:
                System.out.println("Opção inválida.");
        }
    }

    private static void criarCurtida() throws SQLException {
        try {
            System.out.println("-- Criar Curtida --");
            LocalDateTime dataCurtida = LocalDateTime.now();
            System.out.println("Data curtida definida como: " + dataCurtida.format(DATE_TIME_FORMATTER));

            int idUsuario = lerInteiro("ID do usuario: ");
            if (idUsuario == -1) return;

            int idPublicacao = lerInteiro("ID da publicacao: ");
            if (idPublicacao == -1) return;

            Curtida curtida = new Curtida(dataCurtida, idUsuario, idPublicacao);
            curtidaDAO.create(curtida);
            System.out.println(" Curtida criada com sucesso: " + curtida);
        } catch (SQLException ex) {
            System.err.println(" Erro ao criar curtida: " + ex.getMessage());
        }
    }

    private static void listarCurtidas() throws SQLException {
        try {
            List<Curtida> curtidas = curtidaDAO.findAll();
            if (curtidas.isEmpty()) {
                System.out.println("  Nenhuma curtida encontrada.");
            } else {
                System.out.println(" Total de curtidas: " + curtidas.size());
                curtidas.forEach(System.out::println);
            }
        } catch (SQLException ex) {
            System.err.println(" Erro ao listar curtidas: " + ex.getMessage());
        }
    }

    private static void buscarCurtidaPorId() throws SQLException {
        try {
            int id = lerInteiro("ID da curtida: ");
            if (id == -1) return;

            Curtida curtida = curtidaDAO.findById(id);
            if (curtida != null) {
                System.out.println(" " + curtida);
            } else {
                System.err.println(" Curtida com ID " + id + " não encontrada.");
            }
        } catch (SQLException ex) {
            System.err.println(" Erro ao buscar curtida: " + ex.getMessage());
        }
    }

    

    private static void excluirCurtida() throws SQLException {
        try {
            int id = lerInteiro("ID da curtida: ");
            if (id == -1) return;

            boolean deleted = curtidaDAO.delete(id);
            if (deleted) {
                System.out.println(" Curtida excluída com sucesso.");
            } else {
                System.err.println(" Curtida com ID " + id + " não encontrada ou não foi excluída.");
            }
        } catch (SQLException ex) {
            System.err.println(" Erro ao excluir curtida: " + ex.getMessage());
        }
    }
}
