package Alphabets;

import Exceptions.AlphbetException;

import java.util.*;

public class RuAlphabet {//реализация алфавита, который мы используем в нашем шифраторе
    private static final Character[] RU_CHARACTERS = {
            'а','б','в','г','д','е','ё','ж','з','и','й','к','л','м','н','о','п','р','с','т',
            'у','ф','х','ц','ч','ш','щ','ъ','ы','ь','э','ю','я'
    };//используем только маленькие буквы и все символы, которые будут приходить с файла, мы их будем преобразовывать в нижний регистр

    private static final Character[] EN_CHARACTERS = {
            'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't',
            'u', 'v', 'w', 'x', 'y', 'z'
    };

    private static final Character[] SYMBOLS = {
            '.', ',', '«', '»', '"', '\'', ':', '-', '!', '?', ' '
    };//готовые символы, которые мы должны использовать и внести в наш алгоритм

    private final List<Character> characterList;
    private final Map<Character, Integer> characterIntegerMap;//ключом будет наш char, а вторым будет лежать наш индекс Integer

    public RuAlphabet() {//создаем конструктор в котором мы будем задавать свои правила создания
        this.characterList = new ArrayList<>();

        characterList.addAll(Arrays.asList(RU_CHARACTERS));//добавим русский алфавит в коллекцию лист characterList
        characterList.addAll(Arrays.asList(EN_CHARACTERS));//добавим английский алфавит в коллекцию лист characterList
        characterList.addAll(Arrays.asList(SYMBOLS));//добавим символы в коллекцию лист characterList

        characterIntegerMap = new HashMap<>();//проинициализируем также и нашу мапу
        for (int i = 0; i < this.characterList.size(); i++) {//будем проходить в цикле по нашему ранее созданному characterList
            characterIntegerMap.put(characterList.get(i), i);//здесь i - это позиция, где лежит моя та или иная буква в алфавите
        }
    }

    public int getSize() {
        return characterList.size();
    }//для работы с шифром Цезаря, нам необходим размер файла. Этот метод возвращает этот размер

    public Character getCharByIndex (int index) {//будем получать наш индекс
        if (index < 0 || index >= characterList.size()) {//проверяем, что индекс передан корректно и не выходит за пределы алфавита:
            //проверяем, что индекс не больше нашего алфавита и второе, что он не меньше нуля
            throw new AlphbetException("Некоррекный индекс символа " + index +
                    ".Допустимое значение для индекса от 0 до " + (characterList.size()-1));//второе сообщение выводим для пользователя, который
        }//может быть не в курсе что мы вообще хотим
        return characterList.get(index);//вернули наш символ по индексу
    }

    public int getIndexByChar(Character character) {
        //Integer integer = characterIntegerMap.get(character);
        if(!characterIntegerMap.containsKey(character)){//Обработка некорректных значений (так же как и выше)
            throw new AlphbetException("Invalid character. Char:" + character + ".");
        }
        return characterIntegerMap.get(character);
    }

}
