import com.microsoft.sqlserver.jdbc.SQLServerDataSource;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;

public class PozivanjeProcedure {
    public static void main(String[] args)  {
        DataSource dataSource = createDataSource();

        String imeKupca = dohvatiImeKupca(1);
        System.out.println("Ime: " + imeKupca);


//      KOD ZA BAZU:
//        CREATE PROC DohvatiImeKupca @kupacID INT, @kupacIme NVARCHAR(100) OUTPUT
//                AS
//        BEGIN
//        SELECT @kupacIme=Ime from Kupac WHERE IDKupac=@kupacID;
//        END
    }

    public static String dohvatiImeKupca(int id) {

        try (Connection connection = createDataSource().getConnection()) {
            System.out.println("Uspješno ste spojeni na bazu!");
            CallableStatement cs = connection.prepareCall("{call DohvatiImeKupca(?,?)}");
            cs.setInt(1, id);
            cs.registerOutParameter(2, Types.NVARCHAR);
            cs.executeUpdate();

            return cs.getString(2);

        } catch (SQLException e) {
            System.err.println("Greška pri spajanju na bazu!");
            e.printStackTrace();
            throw new RuntimeException(e.getMessage());
        }


    }

    private static DataSource createDataSource()
    {
        SQLServerDataSource ds = new SQLServerDataSource();
        ds.setServerName("localhost");
        ds.setDatabaseName("AdventureWorksOBP");
        ds.setUser("sa");
        ds.setPassword("SQL");
        ds.setEncrypt(false);
        return ds;

    }

}

