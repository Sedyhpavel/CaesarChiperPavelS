import Exceptions.FileProcessorException;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.List;

public class FileProcessor {// класс, который будет работать с самым низким уровнем - нашими файлами

    public List<String> readFile (String fileName) throws FileProcessorException {//метод возвращает
        //лист (список) с нашими строками, т.е. обрабатывает большие файлы
        //метод построчно считывает, постоянно обращается к нашему ресурсу
        try {
            Path path = Path.of(fileName);//получаем путь
            return Files.readAllLines(path);//метод накапливает данные в оперативке, надо его оптимизировать
        } catch (IOException | InvalidPathException ex) {//прокидываем исключение выше и используем там
            throw new FileProcessorException(ex.getMessage(), ex);
        }
    }

    public BufferedWriter openWriter(String fileName) {//буфферезированный поток ввода. При закрытии
        //ресурса метод накопит все строки и запишет их в файл. Метод openWriter будет открывать BufferedWriter,
        //в котором мы дальше где-то в цикле мы будем декодировать наши данные построчно и потом как накопили
        //записываем одним обращением, одним открытием к файлу наш весь накопившийся в конце буфер
        try {
            Path path = Path.of(fileName);
            return Files.newBufferedWriter(path, StandardCharsets.UTF_8);
        } catch (IOException | InvalidPathException ex) {//т.к. Path.of кидает InvalidPathException, то мы его тут поймаем
            throw new FileProcessorException(ex.getMessage(), ex);
        }
    }
}
