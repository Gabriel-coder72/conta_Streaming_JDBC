package JDBC_1Pratica.atividade7_contaStreaming._streaming;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class CadastroUsuarios {

    // Banco de dados focado em streaming
    private static final String URL = "jdbc:mysql://localhost:3306/streaming_db";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // Coloque a senha do seu MySQL

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // 1. Lendo os dados da Conta do Usuário
        System.out.println("=== CADASTRO DE CONTAS (STREAMING) ===");

        System.out.print("Digite o nome completo do usuário: ");
        String nome = teclado.nextLine();

        System.out.print("Digite o e-mail: ");
        String email = teclado.nextLine();

        System.out.print("Digite a senha da conta: ");
        String senha = teclado.nextLine();

        System.out.print("Digite o tipo de plano (Basic, Standard, Premium): ");
        String plano = teclado.nextLine();

        // Declarando o telefone (conn) e o mensageiro (stmt) fora do try
        Connection conn = null;
        Statement stmt = null;

        try {
            // 2. Abrindo a linha de telefone com o banco
            conn = DriverManager.getConnection(URL, USER, PASSWORD);

            // 3. Criando o nosso mensageiro
            stmt = conn.createStatement();

            // 4. Montando a String SQL (Cuidado com as aspas simples, pois todos aqui são TEXTOS!)
            String sql = "INSERT INTO Usuarios (nome, email, senha, plano) VALUES ("
                    + "'" + nome + "', "
                    + "'" + email + "', "
                    + "'" + senha + "', "
                    + "'" + plano + "')";

            // 5. Mandando o mensageiro entregar o comando
            int linhasAfetadas = stmt.executeUpdate(sql);

            if (linhasAfetadas > 0) {
                System.out.println("\n Sucesso: A conta de '" + nome + "' foi criada com sucesso!");
            }

        } catch (SQLException e) {
            System.err.println("\n Erro no banco de dados: " + e.getMessage());
        } finally {
            // 6. Fechando as conexões passo a passo
            try {
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                System.err.println("Erro ao fechar conexões: " + e.getMessage());
            }
            teclado.close();
        }
    }
}