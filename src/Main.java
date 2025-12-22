import java.io.*;
import java.util.Scanner;

class LineTooLongException extends RuntimeException {
    public LineTooLongException(String message) {
        super(message);
    }
}

public class Main {
    private String path;

    public Main() {
    }

    public static void main(String[] args) {
        int fileCounter = 0;

        try {
            String path;
            while (true) {
                System.out.println("Введите путь к файлу:");
                path = new Scanner(System.in).nextLine();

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

                    try {
                        FileReader fileReader = new FileReader(path);
                        BufferedReader reader = new BufferedReader(fileReader);
                        String line;
                        int lineCount = 0;
                        int maxLineLength = 0;
                        int minLineLength = Integer.MAX_VALUE;

                        while ((line = reader.readLine()) != null) {
                            lineCount++;
                            int length = line.length();

                            if (length > 1024) {
                                throw new LineTooLongException("Строка " + lineCount + " превышает допустимую длину в 1024 символа (текущая длина: " + length + ")");
                            }

                            maxLineLength = Math.max(maxLineLength, length);
                            minLineLength = Math.min(minLineLength, length);
                        }

                        reader.close();

                        if (lineCount == 0) {
                            minLineLength = 0;
                        }

                        System.out.println("Общее количество строк в файле: " + lineCount);
                        System.out.println("Длина самой длинной строки в файле: " + maxLineLength);
                        System.out.println("Длина самой короткой строки в файле: " + minLineLength);

                    } catch (LineTooLongException ex) {
                        System.out.println("Ошибка: " + ex.getMessage());
                        throw ex;
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}



/*
public class Main {
    public static void main(String[] args) {
        System.out.println("Случайное число от 0 до 1: " + Math.random());
    }
}
*/