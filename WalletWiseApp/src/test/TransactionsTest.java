package test;

import dao.TransactionDAO;
import org.junit.jupiter.api.Test;
import java.sql.ResultSet;
import static org.junit.jupiter.api.Assertions.*;

public class TransactionsTest {
static {
    System.setProperty("env","test");
}
    @Test
    void transactionsNotEmpty() {
        ResultSet rs = TransactionDAO.getUserTransactions(1, "All");
        assertNotNull(rs);
    }
}
