public enum Operation {//Сделан с целью минимизации изменений при добавлении новых операций
    EXIT(0,"exit"/*()-> System.out.println("Operation 1")*/),
    ENCRYPTION(1, "Зашифровать файл"/*()-> System.out.println("Operation 2")*/),
    DECRYPTION(2, "Разшифровать файл"/*()-> System.out.println("Operation 3")*/);
    //BRUTEFORSE(3, "Попробовать взломать файл методом полного перебора"/*()-> System.out.println("Operation 4")*/);

    private final int number;//номер операции
    private final String description;//описание операции
    //private final Runnable runnable;//

    Operation(int number,String description /*Runnable runnable*/){
        this.number=number;
        this.description=description;
        //this.runnable=runnable;
    }

    public int getNumber() {
        return number;
    }
    public String getDescription(){
        return description;
    }

    public static Operation getByNumber(int number){
        for(Operation operation : values()){
            if(operation.getNumber() == number){
                return operation;
            }
        }
        //если пользователь ввел недопустимый номер операции, то бросаем свое исключение
        throw new IllegalArgumentException("Номер операции указан неверно");
    }
}
