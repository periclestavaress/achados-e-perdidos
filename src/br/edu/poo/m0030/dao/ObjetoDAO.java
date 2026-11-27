package br.edu.poo.m0030.dao;

import br.edu.poo.m0030.database.Conexao;
import br.edu.poo.m0030.model.Objeto;
import br.edu.poo.m0030.model.Responsavel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ObjetoDAO {

    // CADASTRAR OBJETO
    public boolean cadastrar(Objeto objeto) {

        String sql = "INSERT INTO objeto (nome, descricao, categoria, local_encontrado, tipo, responsavel_id) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, objeto.getNome());
            stmt.setString(2, objeto.getDescricao());
            stmt.setString(3, objeto.getCategoria());
            stmt.setString(4, objeto.getLocalEncontrado());
            stmt.setString(5, objeto.getTipo());
            stmt.setInt(6, objeto.getResponsavel().getId());

            stmt.executeUpdate();

            System.out.println("Objeto cadastrado com sucesso!");
            return true;

        } catch (SQLException erro) {
            System.out.println("Erro ao cadastrar objeto: " + erro.getMessage());
            return false;
        }
    }

    // LISTAR OBJETOS
    public List<Objeto> listar() {

        List<Objeto> objetos = new ArrayList<>();

        String sql = """
                SELECT o.*, r.nome AS nome_responsavel,
                r.telefone, r.email
                FROM objeto o
                INNER JOIN responsavel r ON o.responsavel_id = r.id
                """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) {

                Responsavel responsavel = new Responsavel(
                        resultado.getInt("responsavel_id"),
                        resultado.getString("nome_responsavel"),
                        resultado.getString("telefone"),
                        resultado.getString("email")
                );

                Objeto objeto = new Objeto(
                        resultado.getInt("id"),
                        resultado.getString("nome"),
                        resultado.getString("descricao"),
                        resultado.getString("categoria"),
                        resultado.getString("local_encontrado"),
                        resultado.getString("tipo"),
                        responsavel
                );

                objetos.add(objeto);
            }

        } catch (SQLException erro) {
            System.out.println("Erro ao listar objetos: " + erro.getMessage());
        }

        return objetos;
    }

    // ATUALIZAR OBJETO
    public boolean atualizar(Objeto objeto) {

        String sql = "UPDATE objeto SET nome = ?, descricao = ?, categoria = ?, local_encontrado = ?, tipo = ?, responsavel_id = ? WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, objeto.getNome());
            stmt.setString(2, objeto.getDescricao());
            stmt.setString(3, objeto.getCategoria());
            stmt.setString(4, objeto.getLocalEncontrado());
            stmt.setString(5, objeto.getTipo());
            stmt.setInt(6, objeto.getResponsavel().getId());
            stmt.setInt(7, objeto.getId());

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Objeto atualizado com sucesso!");
                return true;
            } else {
                System.out.println("Objeto não encontrado.");
                return false;
            }

        } catch (SQLException erro) {
            System.out.println("Erro ao atualizar objeto: " + erro.getMessage());
            return false;
        }
    }

    // EXCLUIR OBJETO
    public boolean excluir(int id) {

        String sql = "DELETE FROM objeto WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Objeto excluído com sucesso!");
                return true;
            } else {
                System.out.println("Objeto não encontrado.");
                return false;
            }

        } catch (SQLException erro) {
            System.out.println("Erro ao excluir objeto: " + erro.getMessage());
            return false;
        }
    }
}