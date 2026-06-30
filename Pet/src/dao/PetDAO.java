package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Pet;

public class PetDAO {

    public void inserir(Pet pet) {

        Connection con = Conexao.conectar();

        String sql = "INSERT INTO Pet VALUES (?, ?, ?, ?, ?)";

        try {

            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setInt(1, pet.getIdPet());
            stmt.setString(2, pet.getNome());
            stmt.setString(3, pet.getEspecie());
            stmt.setString(4, pet.getRaca());
            stmt.setInt(5, pet.getIdade());

            stmt.executeUpdate();

            System.out.println("Pet cadastrado com sucesso!");

            stmt.close();
            con.close();

        } catch (SQLException e) {

            System.out.println("Erro ao cadastrar o pet!");

        }

    }

    public void listar() {

        Connection con = Conexao.conectar();

        String sql = "SELECT * FROM Pet";

        try {

            PreparedStatement stmt = con.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                System.out.println("ID: " + rs.getInt("idPet"));
                System.out.println("Nome: " + rs.getString("nome"));
                System.out.println("Espécie: " + rs.getString("especie"));
                System.out.println("Raça: " + rs.getString("raca"));
                System.out.println("Idade: " + rs.getString("idade"));
                System.out.println("----------------------------");

            }

            rs.close();
            stmt.close();
            con.close();

        } catch (SQLException e) {

            System.out.println("Erro ao listar os pets!");

        }

    }

    public void buscar(int id) {

        Connection con = Conexao.conectar();

        String sql = "SELECT * FROM Pet WHERE idPet = ?";

        try {

            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                System.out.println("ID: " + rs.getInt("idPet"));
                System.out.println("Nome: " + rs.getString("nome"));
                System.out.println("Espécie: " + rs.getString("especie"));
                System.out.println("Raça: " + rs.getString("raca"));
                System.out.println("Idade: " + rs.getString("idade"));

            } else {

                System.out.println("Pet não encontrado.");

            }

            rs.close();
            stmt.close();
            con.close();

        } catch (SQLException e) {

            System.out.println("Erro ao buscar o pet!");

        }

    }

    public void remover(int id) {

        Connection con = Conexao.conectar();

        String sql = "DELETE FROM Pet WHERE idPet = ?";

        try {

            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setInt(1, id);

            stmt.executeUpdate();

            System.out.println("Pet removido com sucesso!");

            stmt.close();
            con.close();

        } catch (SQLException e) {

            System.out.println("Erro ao remover o pet!");

        }

    }

}