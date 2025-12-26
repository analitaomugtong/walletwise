package test;

import dao.UserDAO;
import model.User;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserAuthenticationTest {

    @Test
     void validLogin(){
         User u = UserDAO.login("admin@walletwise.com","admin123");
        assertNotNull(u);
    }

    @Test
void invalidLogin(){
    User u = UserDAO.login("wrong@mail.com","xxxx");
    assertNull(u);
}
}
