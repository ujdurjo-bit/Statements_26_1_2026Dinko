import com.microsoft.sqlserver.jdbc.SQLServerDataSource;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Polaznik> popis = new ArrayList<>();
        popis.add(new Polaznik("Ana", "Anić"));
        popis.add(new Polaznik("Braco", "Buraz"));
        popis.add(new Polaznik("Dado", "Dadić"));
        popis.add(new Polaznik("Iva", "Ivić"));
        popis.add(new Polaznik("Perica", "Perić"));



        DataSource dataSource = createDataSource();
        try (Connection connection = dataSource.getConnection()) {
            System.out.println("Uspješno ste spojeni na bazu!");

            PreparedStatement stmt;
            stmt = connection.prepareStatement("INSERT INTO polaznik (ime, prezime) VALUES (?, ?)");

            for (Polaznik osoba : popis) {
                stmt.setString(1, osoba.getIme());
                stmt.setString(2, osoba.getPrezime());
                stmt.executeUpdate();

            }

        } catch (SQLException e) {
            System.err.println("Greška pri spajanju na bazu!");
            e.printStackTrace();
        }

    }



    private static DataSource createDataSource()
    {
        SQLServerDataSource ds = new SQLServerDataSource();
        ds.setServerName("localhost");
        ds.setDatabaseName("MojaPrvaBaza");
        ds.setUser("sa");
        ds.setPassword("SQL");
        ds.setEncrypt(false);
        return ds;

    }

}