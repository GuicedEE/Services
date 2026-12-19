// SPDX-License-Identifier: Apache-2.0
package verification;

import java.sql.DriverManager;

public class SqlServer {
    public static void main(String[] args) throws Exception {
        String url = System.getenv("WRAPPER_SQLSERVER_URL");
        if (!DriverManager.getDriver(url).getClass().getModule().getName().equals("com.microsoft.sqlserver.jdbc")) {
            throw new AssertionError("SQL Server JDBC provider missing");
        }
        try (var conn = DriverManager.getConnection(url, "sa", System.getenv("MSSQL_SA_PASSWORD"));
             var statement = conn.createStatement()) {
            conn.setAutoCommit(false);
            statement.execute("CREATE TABLE #wrapper_probe (id int, label nvarchar(20))");
            try (var insert = conn.prepareStatement("INSERT INTO #wrapper_probe VALUES (?, ?)")) {
                insert.setInt(1, 42);
                insert.setString(2, "notebook");
                if (insert.executeUpdate() != 1) throw new AssertionError("insert count");
            }
            try (var rows = statement.executeQuery("SELECT id, label FROM #wrapper_probe")) {
                if (!rows.next() || rows.getInt(1) != 42 || !"notebook".equals(rows.getString(2)) || rows.next()) {
                    throw new AssertionError("SQL Server row mismatch");
                }
            }
            conn.rollback();
            try (var check = statement.executeQuery("SELECT OBJECT_ID('tempdb..#wrapper_probe')")) {
                if (!check.next() || check.getObject(1) != null) throw new AssertionError("Rollback left the table");
            }
        }
        System.out.println("sqlserver OK");
    }
}
