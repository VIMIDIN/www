// src/FlyweightExample.java
import java.util.Arrays;

// Легковес — хранит внутреннее состояние (intrinsic)
class Flyweight {
    private final int row;
    public Flyweight(int row) {
        this.row = row;
        System.out.println("Создан Flyweight с row = " + this.row);
    }
    // Метод использует внешнее состояние (extrinsic) - col
    public void report(int col) {
        System.out.print(" [" + row + "," + col + "]");
    }
}

// Фабрика легковесов — кеширует объекты Flyweight
class Factory {
    private final Flyweight[] pool;

    public Factory(int maxRows) {
        // создаём кеш размером maxRows (можно использовать Map для более гибкого случая)
        pool = new Flyweight[maxRows];
    }

    public Flyweight getFlyweight(int row) {
        if (row < 0 || row >= pool.length) {
            throw new IllegalArgumentException("row out of range: " + row);
        }
        if (pool[row] == null) {
            pool[row] = new Flyweight(row);
        }
        return pool[row];
    }
}

// Тест / клиентский код
public class FlyweightExample {
    public static void main(String[] args) {
        int rows = 5;
        Factory theFactory = new Factory(rows);

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < rows; j++) {
                // Получаем один и тот же объект Flyweight для фиксированного i (row)
                theFactory.getFlyweight(i).report(j);
            }
            System.out.println();
        }
    }
}

