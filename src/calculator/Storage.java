/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculator;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class Storage {
    private final Path file;

    public Storage() {
        String home = System.getProperty("user.home");
        file = Path.of(home, ".todoapp_tasks.dat");
    }

    @SuppressWarnings("unchecked")
    public ArrayList<Task> load() {
        try {
            if (Files.exists(file)) {
                FileInputStream fis = new FileInputStream(file.toFile());
                ObjectInputStream ois = new ObjectInputStream(fis);
                Object obj = ois.readObject();
                ois.close();
                if (obj instanceof ArrayList) {
                    return (ArrayList<Task>) obj;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    public void save(ArrayList<Task> tasks) {
        try {
            FileOutputStream fos = new FileOutputStream(file.toFile());
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(tasks);
            oos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

