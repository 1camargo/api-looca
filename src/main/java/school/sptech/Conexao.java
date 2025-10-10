package com.github.britooo.looca.api.util;

import org.apache.commons.dbcp2.BasicDataSource;

import javax.sql.DataSource;


public class Conexao {

    private DataSource conexao;

    public Conexao() {

        BasicDataSource basicDataSource = new BasicDataSource();
        basicDataSource.setUrl("jdbc:mysql://localhost:3306/hardvision?useTimezone=true&serverTimezone=UTC");
        basicDataSource.setUsername("aluno");
        basicDataSource.setPassword("sptech");
        basicDataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");

        this.conexao = basicDataSource;
    }

    public DataSource getConexao() {
        return this.conexao;
    }
}