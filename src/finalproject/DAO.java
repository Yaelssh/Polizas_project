package finalproject;

import java.sql.SQLException;
import java.util.List;

public interface DAO<T> {

    int create(T obj) throws SQLException;

    List<T> read() throws SQLException;

    int update(T obj) throws SQLException;

    int delete(T obj) throws SQLException;
}
