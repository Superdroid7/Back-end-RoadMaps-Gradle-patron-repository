package roadmap.config;

import io.github.cdimascio.dotenv.Dotenv;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();

    private static final String URL = dotenv.get("DB_URL", "jdbc:postgresql://ep-lively-band-a84vm4jt-pooler.eastus2.azure.neon.tech/neondb?sslmode=require&channelBinding=require");
    private static final String USER = dotenv.get("DB_USER", "neondb_owner");
    private static final String PASSWORD = dotenv.get("DB_PASSWORD", "npg_46QRlWSZGpNE");

    public static Connection getConnection() {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("¡Conectado exitosamente a la base de datos!");
        } catch (SQLException e) {
            System.out.println("Error al conectarse: " + e.getMessage());
        }
        return connection;
    }
}