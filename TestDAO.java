// package src.main.java;

import org.postgresql.ds.PGSimpleDataSource;
import javax.sql.DataSource;

public class TestDAO {
    public static void main(String[] args) throws Exception {
        PGSimpleDataSource ds = new PGSimpleDataSource();
        ds.setUrl("jdbc:postgresql://localhost/books");
        ds.setUser("u");
        ds.setPassword("p");

        BookDAO dao = new BookDAO(ds);
        System.out.println(dao.findAll());
        System.out.println(dao.findByGenre("Software"));
    }
}