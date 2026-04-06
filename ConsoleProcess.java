import java.nio.file.InvalidPathException;
import java.util.Scanner;

import Cipher.CaesarCipher;
import Exceptions.FileProcessorException;

public class ConsoleProcess {//implements Dialogue
    private static final String WELCOME_MESSAGE =
            """
                    **********************
                    ** Добро пожаловать **
                    **********************
                    """;
    private  static final String OPERATION_PATTERN = "%d - %s";//номер операции и ее текстовое описание
    private  static final String TRY_AGAIN_COMMAND = "Ещё раз";

    private final Scanner in;
    private final CaesarService caesarService;

    public ConsoleProcess(){
        in = new Scanner(System.in);
        caesarService = new CaesarService();
    }

    //@Override
    public void start(){
        showMenu();//показали меню
        Operation operation = readOperation();//получили нужную операцию
        processOperation(operation);//выполняем нужную операцию
    }

    private void showMenu(){
        System.out.println(WELCOME_MESSAGE);
        System.out.println("Выберите следующий вариант, чтобы продолжить");
        for(Operation operation : Operation.values()){
            String message = String.format(OPERATION_PATTERN, operation.getNumber(), operation.getDescription());
            System.out.println(message);
        }
    }

    private Operation readOperation(){//метод возвращает наш ENUM.
        boolean shouldTryAgain = false;
        do{//цикл пытается узнать у пользователя какую операцию нам сейчас выполнять
            try{
                int option = readInt();
                return Operation.getByNumber(option);//пытаемся по номеру операции получить саму операцию
            } catch(IllegalArgumentException | FileProcessorException ex){//обрабатываем здесь также ошибку не верного номера операции
                System.out.println("Номер операции указан неправильно.");
                System.out.println("Причина:" + ex.getMessage());
                System.out.println("Введите причину, чтобы попробовать снова, или что-то другое для выхода.");//если введена ерунда - переспрашиваем что делать
                String input = readString();
                if(TRY_AGAIN_COMMAND.equalsIgnoreCase(input)){//по умолчанию операция выхода
                    shouldTryAgain = true;
                }
            }
        } while (shouldTryAgain);
        return Operation.EXIT;
    }

    private void processOperation(Operation operation){
        switch (operation){//в зависимости от операции выполняем разную логику
            case EXIT -> processExit();//Выход
            case ENCRYPTION -> processEncryptionOperation();//шифрование
            case DECRYPTION -> processDecryptionOperation();//дешифрование
        }
    }

    private void processEncryptionOperation(){
        System.out.println("Введите имя файла, содержащего нужный вам текст:");
        String inputFilename = readString();
        System.out.println("Введите имя файла, в который нужно сохранить результат:");
        String outputFilename = readString();
        System.out.println("Введите ключ шифрования:");
        int key = readInt();

        try{
            caesarService.encrypt(inputFilename,outputFilename,key, true);//только тут делаем обработку ошибки
            System.out.println("Готово!");
        } catch (FileProcessorException | InvalidPathException ex){// и ловим этот эксепшн
            System.err.println("Произошла ошибка. Причина: " + ex.getMessage());
        }
    }

    private void processDecryptionOperation(){
        System.out.println("Введите имя файла, содержащего зашифрованный текст:");
        String inputFilename = readString();
        System.out.println("Введите имя файла, которое будет использовано для сохранения результата:");
        String outputFilename = readString();
        System.out.println("Введите ключ:");
        int key = readInt();

        try{
            caesarService.decrypt(inputFilename, outputFilename, key, false);//только тут делаем обработку ошибки
            System.out.println("Готово!");
        } catch (FileProcessorException | InvalidPathException ex){// и ловим этот эксепшн
            System.err.println("Произошла ошибка. Причина: " + ex.getMessage());
        }
    }

    private void processExit(){
        System.out.println("До свидания!");
    }
    private int readInt(){//метод сделан вместо нескольких сканнеров. Считывает строку и пытается преобразовать ее в строку
        String input = in.nextLine();
        try{
            return Integer.parseInt(input);//считываю строку и пытаюсь ее преобразовать в строку
        } catch (NumberFormatException ex){
            throw new FileProcessorException("Значение целого числа указано неправильно.", ex);
        }//если не получается, то создаю свой экссепшн для того, чтобы дальш его поймать выше в readOperation()
    }

    private String readString(){
        return in.nextLine();
    }
}
