package com.test.dao;

import org.example.dao.PessoaDao;
import org.example.model.Pessoa;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class PessoaDAOTest {
    private Connection conexao;
    private PessoaDao pessoaDao;

    //Executa Antes de Cada Teste
    @Before
    public void configurarBanco() throws Exception{
        conexao = DriverManager.getConnection(
                "jdbc:h2:mem:testePessoas;DB_CLOSE_DELAY=-1",
                "sa",
                ""
        );

        Statement stmt = conexao.createStatement();
        stmt.execute(
                "CREATE TABLE pessoa(" +
                        "cpf VARCHAR(11) PRIMARY KEY, " +
                        "nome VARCHAR(100) NOT NULL, " +
                        "idade INT NOT NULL)"
        );

        stmt.close();

        //Inserindo Três Registros
        String sql = "INSERT INTO pessoa (cpf,nome,idade) " +
                "VALUES(?, ?, ?)";

        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setString(1, "11111111111");
            ps.setString(2, "João");
            ps.setInt(3, 27);
            ps.executeUpdate();

            ps.setString(1, "22222222222");
            ps.setString(2, "Maria");
            ps.setInt(3, 16);
            ps.executeUpdate();

            ps.setString(1, "33333333333");
            ps.setString(2, "Pedro");
            ps.setInt(3, 18);
            ps.executeUpdate();
        }
        //Instanciando Pessoa Dao
        pessoaDao = new PessoaDao();
    }

    @Test
    public void deveRetornarSomentePessoasMaioresDe18() throws Exception{
        List<Pessoa> resultado = pessoaDao.listarMaioresDe18(conexao);

        //verificando a quantidade de registros
        assertEquals(1,resultado.size());

        assertEquals("João",resultado.get(0).getNome());
        assertEquals(27,resultado.get(0).getIdade());

        assertTrue(resultado.get(0).getIdade() > 18);
    }

    @After
    public void fecharBanco() throws Exception{
        if (conexao != null){
            conexao.close();
        }
    }
}
