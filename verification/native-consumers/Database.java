// SPDX-License-Identifier: Apache-2.0
package verification;

import java.sql.DriverManager;
import java.util.Properties;

public class Database {
    public static void main(String[] args) throws Exception {
        var url = System.getenv("WRAPPER_POSTGRES_URL");
        if (url == null || !url.startsWith("jdbc:postgresql://127.0.0.1:")) {
            throw new IllegalArgumentException("Set WRAPPER_POSTGRES_URL to the disposable loopback database");
        }
        var credentials = new Properties();
        credentials.setProperty("user", System.getenv("WRAPPER_POSTGRES_USER"));
        credentials.setProperty("password", System.getenv("WRAPPER_POSTGRES_PASSWORD"));
        if (!DriverManager.getDriver(url).getClass().getModule().getName().equals("org.postgresql.jdbc")) {
            throw new AssertionError("PostgreSQL driver provider");
        }
        try (var connection = DriverManager.getConnection(url, credentials);
             var statement = connection.createStatement()) {
            connection.setAutoCommit(false);
            statement.execute("create temporary table wrapper_probe (id integer primary key, label text)");
            try (var insert = connection.prepareStatement("insert into wrapper_probe values (?, ?)")) {
                insert.setInt(1, 42);
                insert.setString(2, "native consumer");
                if (insert.executeUpdate() != 1) throw new AssertionError("insert");
            }
            try (var rows = statement.executeQuery("select id, label from wrapper_probe")) {
                if (!rows.next() || rows.getInt(1) != 42 || !"native consumer".equals(rows.getString(2)) || rows.next()) {
                    throw new AssertionError("round trip");
                }
            }
            connection.rollback();
            try (var rows = statement.executeQuery("select to_regclass('pg_temp.wrapper_probe') is null")) {
                if (!rows.next() || !rows.getBoolean(1)) throw new AssertionError("rollback");
            }
        }
        System.out.println("postgres OK");
    }
}
