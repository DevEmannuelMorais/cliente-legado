package br.com.estudo.dao;

import br.com.estudo.factory.ConexaoFactory;
import br.com.estudo.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    private final ConexaoFactory conexaoFactory = new ConexaoFactory();

    public List<Cliente> listarClientes() throws Exception {
        final String sql = "SELECT ID, NOME, CPF, STATUS FROM CLIENTE ORDER BY ID";

        try (
                Connection connection = conexaoFactory.obterConexao();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()
        ) {
            final List<Cliente> clientes = new ArrayList<Cliente>();

            while (resultSet.next()) {
                clientes.add(montarCliente(resultSet));
            }

            return clientes;
        } catch (Exception exception) {
            throw new Exception("Erro ao listar clientes no banco de dados.", exception);
        }
    }

    public Cliente buscarClientePorId(final Long id) throws Exception {
        final String sql = "SELECT ID, NOME, CPF, STATUS FROM CLIENTE WHERE ID = ?";

        try (
                Connection connection = conexaoFactory.obterConexao();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setLong(1, id.longValue());

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return montarCliente(resultSet);
                }

                return null;
            }
        } catch (Exception exception) {
            throw new Exception("Erro ao buscar cliente no banco de dados.", exception);
        }
    }

    public void inserirCliente(final Cliente cliente) throws Exception {
        final String sql = "INSERT INTO CLIENTE (NOME, CPF, STATUS) VALUES (?, ?, ?)";

        try (
                Connection connection = conexaoFactory.obterConexao();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, cliente.getNome());
            statement.setString(2, cliente.getCpf());
            statement.setString(3, cliente.getStatus());

            statement.executeUpdate();
        } catch (Exception exception) {
            throw new Exception("Erro ao inserir cliente no banco de dados.", exception);
        }
    }

    public void atualizarCliente(final Cliente cliente) throws Exception {
        final String sql = "UPDATE CLIENTE SET NOME = ?, CPF = ?, STATUS = ? WHERE ID = ?";

        try (
                Connection connection = conexaoFactory.obterConexao();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, cliente.getNome());
            statement.setString(2, cliente.getCpf());
            statement.setString(3, cliente.getStatus());
            statement.setLong(4, cliente.getId().longValue());

            statement.executeUpdate();
        } catch (Exception exception) {
            throw new Exception("Erro ao atualizar cliente no banco de dados.", exception);
        }
    }

    public void excluirCliente(final Long id) throws Exception {
        final String sql = "DELETE FROM CLIENTE WHERE ID = ?";

        try (
                Connection connection = conexaoFactory.obterConexao();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setLong(1, id.longValue());

            statement.executeUpdate();
        } catch (Exception exception) {
            throw new Exception("Erro ao excluir cliente no banco de dados.", exception);
        }
    }

    private Cliente montarCliente(final ResultSet resultSet) throws Exception {
        final Cliente cliente = new Cliente();

        cliente.setId(resultSet.getLong("ID"));
        cliente.setNome(resultSet.getString("NOME"));
        cliente.setCpf(resultSet.getString("CPF"));
        cliente.setStatus(resultSet.getString("STATUS"));

        return cliente;
    }
}