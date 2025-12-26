package test;

import dao.UserDAO;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CheckBalanceTest {
static {
    System.setProperty("env","test");
}
    @Test
    void checkBalance() {
        double bal = UserDAO.getBalance(1);
        assertTrue(bal >= 0);
    }
}
