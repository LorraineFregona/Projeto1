package dao;

import java.util.List;
import model.Cliente;

public interface ClienteDAO {
    void salvar(Cliente cliente) throws DAOException;
    void atualizar(Cliente cliente) throws DAOException;
    void excluir(String cpf) throws DAOException;
    Cliente buscarPorCpf(String cpf) throws DAOException;
    List<Cliente> buscarTodos() throws DAOException;
}