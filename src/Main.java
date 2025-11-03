import java.io.File;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int fileCounter = 0;

        while (true) {
            System.out.println("Введите путь к файлу:");
            String path = new Scanner(System.in).nextLine();

            File file = new File(path);
            boolean fileExists = file.exists();
            boolean isDirectory = file.isDirectory();

            if (!fileExists) {
                System.out.println("Указанный файл не существует.");
                continue;
            } else if (isDirectory) {
                System.out.println("Указанный путь является путем к папке, а не к файлу.");
                continue;
            } else {
                System.out.println("Путь указан верно");
                fileCounter++;
                System.out.println("Это файл номер " + fileCounter);
            }
        }
    }
}


/*
public class Main {
    public static void main(String[] args) {
        System.out.println("Случайное число от 0 до 1: " + Math.random());
    }
}
