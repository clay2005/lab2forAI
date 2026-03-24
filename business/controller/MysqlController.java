package com.ruoyi.business.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;



@RestController
@RequestMapping("/business/mysql")
public class MysqlController {
    @Value("hospital_info")
    String dbName;
    @Value("root")
    String dbUser;
    @Value("1234")
    String dbPass;
    @Value("D:/backup/database_backup.sql")
    String backupPath;

    @GetMapping("/backup")
    public void backup() {
        try {
            String command = "\"C:\\Program Files\\MySQL\\MySQL Server 8.0\\bin\\mysqldump.exe\" -u" + dbUser + " -p" + dbPass + " --databases " + dbName + " -r " + backupPath;
            Process process = Runtime.getRuntime().exec(command);
            int processComplete = process.waitFor();
            if (processComplete == 0) {
                System.out.println("Backup created successfully.");
            } else {
                System.out.println("Could not create the backup.");
            }
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }



    @GetMapping("/reset")
    public void reset() {
        try {
            String command = "\"C:\\Program Files\\MySQL\\MySQL Server 8.0\\bin\\mysql.exe\" -u" + dbUser + " -p" + dbPass + " " + dbName + " -e \"source " + backupPath + "\"";
            Process process = Runtime.getRuntime().exec(command);
            int processComplete = process.waitFor();
            if (processComplete == 0) {
                System.out.println("Restore completed successfully.");
            } else {
                System.out.println("Could not restore the backup.");
            }
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }


}
