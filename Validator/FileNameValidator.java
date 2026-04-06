package Validator;

import Exceptions.FileProcessorException;

import java.nio.file.*;
import java.util.List;
import java.util.regex.Pattern;

public class FileNameValidator {//отдельный класс, который проверяет файлы и папки куда можно писать и откуда можно читать
    private static final List<String> FORBIDDEN_DIR_FILES = List.of(".bash_history",
            ".bash_profile",//проверяет, что это не системная папка, не Windows2, не скрытые файлы
            ".bashrc",//если файл совпадет с названием от сюда, то мы обработаем и выкинем исключение
            "etc",
            "proc",
            "System32",
            "Windows");


    /** Проверяет путь для чтения: существует ли файл,
     * является ли путь файлом, есть ли разрешение на чтение файла
     * @param fileName
     */
    public void validateForReading (String fileName) {
        Path path = validatePath(fileName);//вызываем наш validatePath, проверяем что все разрешено

        if (!Files.exists(path)) {// 1- проверяем, что это файл
            throw new FileProcessorException("Файл по данному пути не найден: " + fileName);//если не можем считать, то кидаем исключение текстом
        }

        if (Files.isDirectory(path)) {// 2 - проверяем, что файл существует
            throw new FileProcessorException("Указана директория, а не файл: " + fileName);
        }

        if (!Files.isReadable(path)) {// 3 - проверяем, что есть разрешение на чтение
            throw new FileProcessorException("Нет разрешения на чтение файла: " + fileName);
        }
    }

    /** Проверяет путь для записи: существует ли файл,
     * если существует - является файлом, есть ли разрешения на запись в файл
     * @param fileName
     */
    public void validateForWriting(String fileName) {
        Path path = validatePath(fileName);

        if (Files.exists(path)) {
            if (Files.isDirectory(path)) {// 1- сначала проверяем, что существует наш файл для записи
                throw new FileProcessorException("Нельзя писать в директорию: " + fileName);
            }
            if (!Files.isWritable(path)) {// 2- проверяем, что есть права на запись
                throw new FileProcessorException("Нет разрешения на запись в файл " + fileName);
            }
        }
    }

    /** Проверяет путь на допустимые директории и файл
     *
     * @param filename
     * @return
     */
    public Path validatePath(String filename) {//используем этот метод для валидации пути для записи и чтения файла
        String stringSeparator = Pattern.quote(FileSystems.getDefault().getSeparator());
        for (String str : filename.split(stringSeparator)) {//делим наш путь по разделителю операционной системы
            if (FORBIDDEN_DIR_FILES.contains(str)) {//берем это значение и проверяем есть ли оно в папках
                throw new FileProcessorException("Введенный путь содержит запрещенный фрагмент " + str);//не отлавливает, а просто кидает исключение
            }
        }
        try {//если цикл for-each прошел и мы понимае, что папка является не системной или какой-то другой
            return Path.of(filename);//тогда создаем файл Path
        } catch (InvalidPathException ex) {
            throw new FileProcessorException("Недопустимый путь " + filename, ex);//отправляем сообщение об ошибке и сам Exception, который возник
        }
    }
}
