package br.com.estudo.factory;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class ConexaoFactory {

    private static final String DATASOURCE_JNDI = "java:/jdbc/ClienteDS";
//    private static final String DATASOURCE_JNDI = "java:comp/env/jdbc/ClienteDS";

    public Connection obterConexao() throws Exception {
        try {
            final Context context = new InitialContext();
            final DataSource dataSource = (DataSource) context.lookup(DATASOURCE_JNDI);

            return dataSource.getConnection();
        } catch (NamingException exception) {
            throw new Exception("Datasource não encontrada no servidor de aplicação.", exception);
        } catch (SQLException exception) {
            throw new Exception("Erro ao obter conexão com o banco de dados.", exception);
        }
    }
}