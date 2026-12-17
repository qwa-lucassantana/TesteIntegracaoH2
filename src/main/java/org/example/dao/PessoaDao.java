package org.example.dao;

import org.example.model.Pessoa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PessoaDao {
    public List<Pessoa>listarMaioresDe18(Connection conexao) throws SQLException {
        List<Pessoa> pessoas = new ArrayList<Pessoa>();
        String querySql = "SELECT cpf,nome,idade "+
                "FROM pessoa "+
                "WHERE idade > ?";
        try (PreparedStatement ps = conexao.prepareStatement(querySql)){
            ps.setInt(1,18);
            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    Pessoa pessoa = new Pessoa(
                            rs.getString("cpf"),
                            rs.getString("nome"),
                            rs.getInt("idade")
                    );

                    pessoas.add(pessoa);
                }
            }
        }
        return pessoas;
    }
}
