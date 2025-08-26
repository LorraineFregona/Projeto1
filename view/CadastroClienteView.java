package view;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import dao.ClienteDAO;
import dao.ClienteDAOImpl;
import dao.DAOException;
import model.Cliente;
import model.Endereco;

@SuppressWarnings("unused")
public class CadastroClienteView extends JFrame {
    private ClienteDAO clienteDAO;
    private JTextField txtNome, txtCpf, txtTelefone;
    private JTextField txtNumero, txtCep, txtRua, txtBairro, txtCidade;
    private JComboBox<String> cmbEstado;
    private JList<String> lstClientes;
    private DefaultListModel<String> listModel;
    
    public CadastroClienteView() {
        clienteDAO = new ClienteDAOImpl();
        initializeUI();
        carregarClientes();
    }
    
    private void initializeUI() {
        setTitle("Sistema de Cadastro de Clientes");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Dados do Cliente"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Nome:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0;
        txtNome = new JTextField(20);
        formPanel.add(txtNome, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("CPF:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        txtCpf = new JTextField(20);
        formPanel.add(txtCpf, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Telefone:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        txtTelefone = new JTextField(20);
        formPanel.add(txtTelefone, gbc);
        
        JPanel enderecoPanel = new JPanel(new GridBagLayout());
        enderecoPanel.setBorder(BorderFactory.createTitledBorder("Endereço"));
        
        GridBagConstraints gbcEnd = new GridBagConstraints();
        gbcEnd.insets = new Insets(3, 3, 3, 3);
        gbcEnd.fill = GridBagConstraints.HORIZONTAL;
        
        gbcEnd.gridx = 0; gbcEnd.gridy = 0;
        enderecoPanel.add(new JLabel("N°:"), gbcEnd);
        gbcEnd.gridx = 1; gbcEnd.gridy = 0; gbcEnd.weightx = 1.0;
        txtNumero = new JTextField(5);
        enderecoPanel.add(txtNumero, gbcEnd);
        
        gbcEnd.gridx = 2; gbcEnd.gridy = 0;
        enderecoPanel.add(new JLabel("CEP:"), gbcEnd);
        gbcEnd.gridx = 3; gbcEnd.gridy = 0;
        txtCep = new JTextField(10);
        enderecoPanel.add(txtCep, gbcEnd);
        
        gbcEnd.gridx = 0; gbcEnd.gridy = 1;
        enderecoPanel.add(new JLabel("Rua:"), gbcEnd);
        gbcEnd.gridx = 1; gbcEnd.gridy = 1; gbcEnd.gridwidth = 3;
        txtRua = new JTextField(20);
        enderecoPanel.add(txtRua, gbcEnd);
        
        gbcEnd.gridx = 0; gbcEnd.gridy = 2;
        enderecoPanel.add(new JLabel("Bairro:"), gbcEnd);
        gbcEnd.gridx = 1; gbcEnd.gridy = 2; gbcEnd.gridwidth = 3;
        txtBairro = new JTextField(20);
        enderecoPanel.add(txtBairro, gbcEnd);
        
        gbcEnd.gridx = 0; gbcEnd.gridy = 3;
        enderecoPanel.add(new JLabel("Cidade:"), gbcEnd);
        gbcEnd.gridx = 1; gbcEnd.gridy = 3;
        txtCidade = new JTextField(15);
        enderecoPanel.add(txtCidade, gbcEnd);
        
        gbcEnd.gridx = 2; gbcEnd.gridy = 3;
        enderecoPanel.add(new JLabel("Estado:"), gbcEnd);
        gbcEnd.gridx = 3; gbcEnd.gridy = 3;
        String[] estados = {"AC", "AL", "AM", "AP", "BA", "CE", "DF", "ES", "GO", "MA", 
                        "MG", "MS", "MT", "PA", "PB", "PE", "PI", "PR", "RJ", "RN", 
                        "RO", "RR", "RS", "SC", "SE", "SP", "TO"};
        cmbEstado = new JComboBox<>(estados);
        enderecoPanel.add(cmbEstado, gbcEnd);
        
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        formPanel.add(enderecoPanel, gbc);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnSalvar = new JButton("Salvar");
        JButton btnLimpar = new JButton("Limpar campos");
        JButton btnExcluir = new JButton("Excluir");
        JButton btnAtualizar = new JButton("Atualizar");
        
        buttonPanel.add(btnSalvar);
        buttonPanel.add(btnLimpar);
        buttonPanel.add(btnExcluir);
        buttonPanel.add(btnAtualizar);
        
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);
        
        JPanel listPanel = new JPanel(new BorderLayout());
        listPanel.setBorder(BorderFactory.createTitledBorder("Clientes Cadastrados"));
        listModel = new DefaultListModel<>();
        lstClientes = new JList<>(listModel);
        lstClientes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(lstClientes);
        listPanel.add(scrollPane, BorderLayout.CENTER);
        
        mainPanel.add(formPanel, BorderLayout.NORTH);
        mainPanel.add(listPanel, BorderLayout.CENTER);
        
        add(mainPanel);
        
        btnSalvar.addActionListener(e -> salvarCliente());
        btnLimpar.addActionListener(e -> limparCampos());
        btnExcluir.addActionListener(e -> excluirCliente());
        btnAtualizar.addActionListener(e -> atualizarCliente());
        lstClientes.addListSelectionListener(e -> selecionarCliente());
    }
    
    private void salvarCliente() {
        try {
            Cliente cliente = criarClienteFromForm();
            clienteDAO.salvar(cliente);
            JOptionPane.showMessageDialog(this, "Cliente salvo com sucesso!");
            limparCampos();
            carregarClientes();
        } catch (DAOException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar cliente: " + ex.getMessage(), 
                                        "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void atualizarCliente() {
        try {
            Cliente cliente = criarClienteFromForm();
            clienteDAO.atualizar(cliente);
            JOptionPane.showMessageDialog(this, "Cliente atualizado com sucesso!");
            limparCampos();
            carregarClientes();
        } catch (DAOException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao atualizar cliente: " + ex.getMessage(), 
                                        "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void excluirCliente() {
        String cpf = txtCpf.getText().trim();
        if (cpf.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione um cliente para excluir", 
                                        "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Tem certeza que deseja excluir este cliente?", "Confirmação", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                clienteDAO.excluir(cpf);
                JOptionPane.showMessageDialog(this, "Cliente excluído com sucesso!");
                limparCampos();
                carregarClientes();
            } catch (DAOException ex) {
                JOptionPane.showMessageDialog(this, "Erro ao excluir cliente: " + ex.getMessage(), 
                                            "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void limparCampos() {
        txtNome.setText("");
        txtCpf.setText("");
        txtTelefone.setText("");
        txtNumero.setText("");
        txtCep.setText("");
        txtRua.setText("");
        txtBairro.setText("");
        txtCidade.setText("");
        cmbEstado.setSelectedIndex(0);
        lstClientes.clearSelection();
    }
    
    private void carregarClientes() {
        try {
            listModel.clear();
            List<Cliente> clientes = clienteDAO.buscarTodos();
            for (Cliente cliente : clientes) {
                listModel.addElement(cliente.toString());
            }
        } catch (DAOException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar clientes: " + ex.getMessage(), 
                                        "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void selecionarCliente() {
        int selectedIndex = lstClientes.getSelectedIndex();
        if (selectedIndex != -1) {
            try {
                String selectedValue = lstClientes.getSelectedValue();
                String cpf = selectedValue.split(" - ")[1];
                
                Cliente cliente = clienteDAO.buscarPorCpf(cpf);
                if (cliente != null) {
                    preencherFormComCliente(cliente);
                }
            } catch (DAOException ex) {
                JOptionPane.showMessageDialog(this, "Erro ao carregar cliente: " + ex.getMessage(), 
                                            "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private Cliente criarClienteFromForm() {
        Endereco endereco = new Endereco(
            txtNumero.getText().trim(),
            txtCep.getText().trim(),
            txtRua.getText().trim(),
            txtBairro.getText().trim(),
            txtCidade.getText().trim(),
            cmbEstado.getSelectedItem().toString()
        );
        
        return new Cliente(
            txtNome.getText().trim(),
            txtCpf.getText().trim(),
            txtTelefone.getText().trim(),
            endereco
        );
    }
    
    private void preencherFormComCliente(Cliente cliente) {
        txtNome.setText(cliente.getNome());
        txtCpf.setText(cliente.getCpf());
        txtTelefone.setText(cliente.getTelefone());
        
        Endereco endereco = cliente.getEndereco();
        txtNumero.setText(endereco.getNumero());
        txtCep.setText(endereco.getCep());
        txtRua.setText(endereco.getRua());
        txtBairro.setText(endereco.getBairro());
        txtCidade.setText(endereco.getCidade());
        cmbEstado.setSelectedItem(endereco.getEstado());
    }
}