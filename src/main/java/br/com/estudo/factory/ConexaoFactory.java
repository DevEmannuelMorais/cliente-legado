package br.com.estudo.factory;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class ConexaoFactory {

    private static final String JNDI_JBOSS = "java:/jdbc/ClienteDS";
    private static final String JNDI_TOMCAT = "java:comp/env/jdbc/ClienteDS";

    public Connection obterConexao() throws Exception {
        final DataSource dataSource = obterDataSource();

        try {
            return dataSource.getConnection();
        } catch (SQLException exception) {
            throw new Exception("Erro ao obter conexão com o banco de dados.", exception);
        }
    }

    private DataSource obterDataSource() throws Exception {
        try {
            final Context context = new InitialContext();

            return (DataSource) context.lookup(JNDI_JBOSS);
        } catch (NamingException exception) {
            return obterDataSourceTomcat(exception);
        }
    }

    private DataSource obterDataSourceTomcat(final NamingException namingException) throws Exception {
        try {
            final Context context = new InitialContext();

            return (DataSource) context.lookup(JNDI_TOMCAT);
        } catch (NamingException exception) {
            throw new Exception("Datasource não encontrada no JBoss/WildFly nem no Tomcat.", namingException);
        }
    }
}