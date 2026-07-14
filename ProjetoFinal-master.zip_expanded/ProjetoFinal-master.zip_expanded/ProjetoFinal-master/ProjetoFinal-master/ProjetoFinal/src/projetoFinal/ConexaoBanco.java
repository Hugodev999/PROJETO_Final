package projetoFinal;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBanco {
    // Altere "projeto_final" para o nome exato do database que você criou no XAMPP/Navegador
    private static final String BANCO = "projeto_final"; 
    private static final String USUARIO = "root";
    private static final String SENHA = ""; // No XAMPP o padrão é vazio
    
    private static final String URL = "jdbc:mysql://localhost:3306/" + BANCO + "?useTimezone=true&serverTimezone=UTC&useSSL=false";

    public static Connection conectar() {
        try {
            // O Java Moderno (com o JAR adicionado no Build Path) carrega o driver de forma inteligente
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (SQLException e) {
            System.err.println("Erro crítico ao conectar ao banco de dados: " + e.getMessage());
        }
        return null;
    }
}