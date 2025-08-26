package dao;

import java.util.ArrayList;
import java.util.List;
import model.Cliente;
import model.Endereco;

public class ClienteDAOImpl implements ClienteDAO {
    // Simulando um banco de dados em memória
    private List<Cliente> clientes = new ArrayList<>();
    
    public ClienteDAOImpl() {
        // Dados iniciais para teste
        clientes.add(new Cliente(
            "João Silva", 
            "123.456.789-00", 
            "(11) 99999-9999", 
            new Endereco("100", "01234-567", "Rua das Flores", "Centro", "São Paulo", "SP")
        ));
    }
    
    @Override
    public void salvar(Cliente cliente) throws DAOException {
        try {
            // Verificar se já existe um cliente com o mesmo CPF
            for (int i = 0; i < clientes.size(); i++) {
                if (clientes.get(i).getCpf().equals(cliente.getCpf())) {
                    throw new DAOException("Já existe um cliente com este CPF");
                }
            }
            clientes.add(cliente);
        } catch (Exception e) {
            throw new DAOException("Erro ao salvar cliente: " + e.getMessage(), e);
        }
    }
    
    @Override
    public void atualizar(Cliente cliente) throws DAOException {
        try {
            boolean encontrado = false;
            for (int i = 0; i < clientes.size(); i++) {
                if (clientes.get(i).getCpf().equals(cliente.getCpf())) {
                    clientes.set(i, cliente);
                    encontrado = true;
                    break;
                }
            }
            if (!encontrado) {
                throw new DAOException("Cliente não encontrado para atualização");
            }
        } catch (Exception e) {
            throw new DAOException("Erro ao atualizar cliente: " + e.getMessage(), e);
        }
    }
    
    @Override
    public void excluir(String cpf) throws DAOException {
        try {
            boolean removido = clientes.removeIf(cliente -> cliente.getCpf().equals(cpf));
            if (!removido) {
                throw new DAOException("Cliente não encontrado para exclusão");
            }
        } catch (Exception e) {
            throw new DAOException("Erro ao excluir cliente: " + e.getMessage(), e);
        }
    }
    
    @Override
    public Cliente buscarPorCpf(String cpf) throws DAOException {
        try {
            for (Cliente cliente : clientes) {
                if (cliente.getCpf().equals(cpf)) {
                    return cliente;
                }
            }
            return null;
        } catch (Exception e) {
            throw new DAOException("Erro ao buscar cliente por CPF: " + e.getMessage(), e);
        }
    }
    
    @Override
    public List<Cliente> buscarTodos() throws DAOException {
        try {
            return new ArrayList<>(clientes);
        } catch (Exception e) {
            throw new DAOException("Erro ao buscar todos os clientes: " + e.getMessage(), e);
        }
    }
}