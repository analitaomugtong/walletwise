package test;

import dao.TransactionDAO;
import dao.UserDAO;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CashTransferTest {
static {
    System.setProperty("env","test");
}
   @Test
void transferUpdatesTwoUsers(){
    int from = 1;
int to = 2;

// reset balances
UserDAO.updateBalance(from, -UserDAO.getBalance(from) + 1000);
UserDAO.updateBalance(to,   -UserDAO.getBalance(to)   + 500);

double fromOld = UserDAO.getBalance(from);
double toOld   = UserDAO.getBalance(to);

TransactionDAO.sendMoney(from,"E-WALLET",UserDAO.getPhoneById(to),200);

double fromNew = UserDAO.getBalance(from);
double toNew   = UserDAO.getBalance(to);

assertEquals(fromOld-200,fromNew);
assertEquals(toOld+200,toNew);


}

}