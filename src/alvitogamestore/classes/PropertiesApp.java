package alvitogamestore.classes;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesApp {
    public static void main(String[] args) {
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream("application.properties"));

            String host = properties.getProperty("database.host");
            String port = properties.getProperty("database.port");
            String username = properties.getProperty("database.username");
            String password = properties.getProperty("database.password");

            System.out.println(host);
            System.out.println(port);
            System.out.println(username);
            System.out.println(password);
        } catch (FileNotFoundException exception) {
            System.out.println("File not found " + exception.getMessage());
        } catch (IOException exception) {
            System.out.println("Something goes wrong in load data " + exception.getMessage());
        }

        try {
            Properties properties = new Properties();
            properties.put("name.first", "Muhammad");
            properties.put("name.middle", "Alvito");
            properties.put("name.last", "Madisyahputra");

            properties.store(new FileOutputStream("name.properties"), "Konfigurasi Nama");
        } catch (FileNotFoundException exception) {
            System.out.println("Error when creating file properties " + exception.getMessage());
        } catch (IOException e) {
            System.out.println("Error when saving properties " + e.getMessage());
        }
    }
}
