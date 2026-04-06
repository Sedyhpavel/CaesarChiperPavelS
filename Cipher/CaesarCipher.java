package Cipher;

import Alphabets.RuAlphabet;

public class CaesarCipher {//шифрование по методу Г.Ю.Цезаря
    private final RuAlphabet ruAlphabet;//сразу вкладываем сюда алфавит, с которым хотим работать

    public CaesarCipher(RuAlphabet ruAlphabet) {
        this.ruAlphabet = ruAlphabet;
    }//передаем в конструкторе наш алфавит


    /** Алгоритм шифрования
     *
     * @param text
     * @param key
     * @return
     */
    public String encrypt (String text, int key) {//метод шифрования будет принимать текст, который будем считывать с файла
        // и наш кей - значение, насколько будем сдвигаться в нашем файле
        String result = "";//резуьтирующая строка
        int alphabetSize = ruAlphabet.getSize();//размер алфавита. Выносим переменную для удобства

        for (int i = 0; i < text.length(); i++) {//итерируемся по нашей строке
            char ch =  Character.toLowerCase(text.charAt(i));//получаем каждый наш символ. При этом преобразовываем их к нижнему регистру.

            int indexOriginalChar = ruAlphabet.getIndexByChar(ch);//получаем индекс по символу (понадобится в дальнейшем при шифровке)

            int newIndexChar = (indexOriginalChar + key) % alphabetSize;//индекс нового символа = (позиция бувы оригинала + наш сдвиг) и %(размер алфавита)
            if (newIndexChar < 0) {//если число отрицательное, т.е. наш новый индекс меньше, чем ноль (т.е. сдвиг больше, чем оригинальная позиция)
                newIndexChar = newIndexChar + alphabetSize;//тогда заплюсовываем нашему новому значению alphabetSize
            }//далее необходимо найти по нашему индексу наш новый символ
            //используем свою отдельную переменную с размером алфавита ruAlphabet
            char newChar = ruAlphabet.getCharByIndex(newIndexChar);//используем здесь свой метод getCharByIndex из RuAlphabet
            result = result + newChar;//склеиваем строку нашим новым значением
        }
        return result;
    }

    /** Алгоритм дешифрования
     *
     * @param text
     * @param key
     * @return
     */
    public String decrypt (String text, int key) {//метод дешифрования
        String result = "";
        int alphabetSize = ruAlphabet.getSize();

        for (int i = 0; i < text.length(); i++) {
            char ch =  Character.toLowerCase(text.charAt(i));

            int indexOriginalChar = ruAlphabet.getIndexByChar(ch);

            int newIndexChar = (indexOriginalChar - key) % alphabetSize;//алгоритм полностью как выше, только отнимаем ключ (сдвиг)
            if (newIndexChar < 0) {
                newIndexChar = newIndexChar + alphabetSize;
            }
            char newChar = ruAlphabet.getCharByIndex(newIndexChar);
            result = result + newChar;
        }
        return result;
    }
}

