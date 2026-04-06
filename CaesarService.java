import Alphabets.RuAlphabet;
import Cipher.CaesarCipher;
import Exceptions.FileProcessorException;
import Validator.FileNameValidator;

import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CaesarService {//класс сервиса, который будет собирать все три части во едино
    FileProcessor fileProcessor;
    FileNameValidator fileNameValidator;
    CaesarCipher caesarCipher;

    public CaesarService () {//конструктор
        //будем жестко привязываться, чтобы не запутаться и использовать внутри
        this.fileProcessor = new FileProcessor();
        this.fileNameValidator = new FileNameValidator();
        this.caesarCipher = new CaesarCipher(new RuAlphabet());
    }
    //в зависимости от сценария методы encrypt и decrypt вызывают приватный метод process
    public void encrypt(String inputFile, String outputFile, int key, boolean decryptFlag) {
        process(inputFile, outputFile, key, decryptFlag);//входной файл, файл куда записываем данные, наш ключ для шифровки/дешифровки,
        //флаг для выбора шифровка - true или дешифровка - false. Помогает избавиться от дублирования кода
    }

    public void decrypt(String inputFile, String outputFile, int key, boolean decryptFlag) {
        process(inputFile, outputFile, key, decryptFlag);
    }

    //валидируем наши входные, выходные значения
    private void process(String inputFile, String outputFile, int key, boolean decryptFlag) {//сделан приватным, чтобы никто его не видел из вне
        fileNameValidator.validateForReading(inputFile);//проверяем путь для чтения - существует ли файл
        // не забыть обработать исключение, которое мы будем сдесь прокидывать
        fileNameValidator.validateForWriting(outputFile);//проверяем наш записываемы файл, что он не является запрещенной директорией

        List<String> readLines = fileProcessor.readFile(inputFile);//файл возвращает лист с нашими строками
        List<String> resultList = new ArrayList<>();//список, в который мы запишем (сохраним) все наши строки, которые будем шифровать и дешифровать,
        //которые потом запишем в наш outputFile

        for (String string : readLines) {//итерируемся по нашему списку, который мы будем считывать с нашего файла, брать построчно
            //и отправлять в шифратор и дешифратор
            if (!decryptFlag) {//здесь как раз понадобится флаг, для вызова того или иного алгоритма
                resultList.add(caesarCipher.encrypt(string, key));//добавляем нашу строку в лист, проинициализированнный выше
            } else {
                resultList.add(caesarCipher.decrypt(string, key));
            }
        }
//записываем результат шифровки/ дешифровки в файл, который мы уже проверили
        try (BufferedWriter bufferedWriter = fileProcessor.openWriter(outputFile)) {
            for (String string : resultList) {//итерируемся по результирущей строке, в которой хранятся наши шифрованные/дешифрованные строки
                bufferedWriter.write(string);
                bufferedWriter.newLine();//добавляется новая строка, как разделитель, чтобы итоговый файл не склеился
            }
        } catch (IOException ex) {
            throw new FileProcessorException("Произошла ошибка записи в файл " + outputFile + ex);
        }
    }
}
