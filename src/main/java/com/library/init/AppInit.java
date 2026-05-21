package com.library.init;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

import com.library.model.User;
import com.library.repository.UserRepository;

import org.mindrot.jbcrypt.BCrypt;

@WebListener
public class AppInit implements ServletContextListener {

    public void contextInitialized(ServletContextEvent sce) {

        UserRepository repo = new UserRepository();

        if(!repo.isAdminExists()) {

            User admin = new User();

            admin.setName("Admin");
            admin.setEmail("admin@gmail.com");

            String hash =
                    BCrypt.hashpw("123456", BCrypt.gensalt());

            admin.setPassword(hash);
            admin.setRole("ADMIN");

            repo.register(admin);

            System.out.println("ADMIN CREATED!");
        }
    }

    public void contextDestroyed(ServletContextEvent sce) {
        // nothing
    }
}