
package restaurant;

import java.io.*;

public class DataStorage {

    private static final String DATA_FOLDER = "data";

    public static void saveData(Object data, String fileName) {

        File folder = new File(DATA_FOLDER);

        if (!folder.exists()) {
            folder.mkdirs();
        }

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new FileOutputStream(
                                     DATA_FOLDER + "/" + fileName))) {

            output.writeObject(data);

            System.out.println(fileName + " saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    public static Object loadData(String fileName) {

        File file = new File(DATA_FOLDER + "/" + fileName);

        if (!file.exists()) {
            return null;
        }

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             new FileInputStream(file))) {

            return input.readObject();

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage());
            return null;
        }
    }
}
