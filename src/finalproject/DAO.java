package finalproject;

import java.sql.SQLException;
import java.util.List;

public interface DAO<T> {

    int create(T t) throws SQLException;

    List<T> read() throws SQLException;

    int update(T t) throws SQLException;

    int delete(T t) throws SQLException;
}