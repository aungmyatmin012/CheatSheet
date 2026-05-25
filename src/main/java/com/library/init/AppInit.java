package com.library.init;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

import com.library.repository.UserRepository;

@WebListener
public class AppInit implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        UserRepository repo = new UserRepository();

        // App စတင်ချိန်မှာ default admin account ကိုရှိ/မရှိစစ်ပြီးလိုအပ်ရင်ပြင်ဆင်ပေးမယ်
        repo.ensureDefaultAdmin("Admin2", "admin2@gmail.com", "Admin@20262");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        // Clean up မလိုအပ်သေး
    }
}
