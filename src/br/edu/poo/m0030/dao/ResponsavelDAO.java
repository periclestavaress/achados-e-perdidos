package br.edu.poo.m0030.dao;

import br.edu.poo.m0030.database.Conexao;
import br.edu.poo.m0030.model.Responsavel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ResponsavelDAO {

    // CADASTRAR RESPONSÁVEL
    public boolean cadastrar(Responsavel responsavel) {

        String sql = "INSERT INTO responsavel (nome, telefone, email) VALUES (?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, responsavel.getNome());
            stmt.setString(2, responsavel.getTelefone());
            stmt.setString(3, responsavel.getEmail());

            stmt.executeUpdate();

            System.out.println("Responsável cadastrado com sucesso!");
            return true;

        } catch (SQLException erro) {
            System.out.println("Erro ao cadastrar: " + erro.getMessage());
            return false;
        }
    }

    // LISTAR RESPONSÁVEIS
    public List<Responsavel> listar() {

        List<Responsavel> responsaveis = new ArrayList<>();

        String sql = "SELECT * FROM responsavel";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) {

                Responsavel responsavel = new Responsavel(
                        resultado.getInt("id"),
                        resultado.getString("nome"),
                        resultado.getString("telefone"),
                        resultado.getString("email")
                );

                responsaveis.add(responsavel);
            }

        } catch (SQLException erro) {
            System.out.println("Erro ao listar responsáveis: " + erro.getMessage());
        }

        return responsaveis;
    }

    // ATUALIZAR RESPONSÁVEL
    public boolean atualizar(Responsavel responsavel) {

        String sql = "UPDATE responsavel SET nome = ?, telefone = ?, email = ? WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, responsavel.getNome());
            stmt.setString(2, responsavel.getTelefone());
            stmt.setString(3, responsavel.getEmail());
            stmt.setInt(4, responsavel.getId());

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Responsável atualizado com sucesso!");
                return true;
            } else {
                System.out.println("Responsável não encontrado.");
                return false;
            }

        } catch (SQLException erro) {
            System.out.println("Erro ao atualizar: " + erro.getMessage());
            return false;
        }
    }

    // EXCLUIR RESPONSÁVEL
    public boolean excluir(int id) {

        String sql = "DELETE FROM responsavel WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Responsável excluído com sucesso!");
                return true;
            } else {
                System.out.println("Responsável não encontrado.");
                return false;
            }

        } catch (SQLException erro) {
            System.out.println("Erro ao excluir: " + erro.getMessage());
            return false;
        }
    }
}