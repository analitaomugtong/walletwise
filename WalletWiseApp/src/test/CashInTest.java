package test;

import dao.UserDAO;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CashInTest {

    static {
    System.setProperty("env","test");
}
    @Test
     void depositIncreasesBalance(){
        int userId = 1;

        double oldBal = UserDAO.getBalance(userId);
        UserDAO.updateBalance(userId, 100);
        double newBal = UserDAO.getBalance(userId);

        assertEquals(oldBal + 100, newBal);
    }
}
