package br.com.estudo.service;

import br.com.estudo.dao.ClienteDAO;
import br.com.estudo.model.Cliente;

import java.util.List;

public class ClienteService {

    private final ClienteDAO clienteDAO = new ClienteDAO();

    public List<Cliente> listarClientes() throws Exception {
        return clienteDAO.listarClientes();
    }

    public Cliente buscarClientePorId(final Long id) throws Exception {
        return clienteDAO.buscarClientePorId(id);
    }

    public void salvarCliente(final Cliente cliente) throws Exception {
        if (cliente.getId() == null) {
            clienteDAO.inserirCliente(cliente);

            return;
        }

        clienteDAO.atualizarCliente(cliente);
    }

    public void excluirCliente(final Long id) throws Exception {
        clienteDAO.excluirCliente(id);
    }
}