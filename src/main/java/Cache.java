package cache;

import java.util.LinkedList;
import java.util.List;

public class Cache<T> {

    private int maxSize;    // максимальное количество элементов
    private List<T> items;  // список элементов

    // Конструктор
    public Cache(int maxSize) {
        this.maxSize = maxSize;
        this.items = new LinkedList<>();
    }

    // Добавление элемента
    public void add(T item) {
        items.add(item);

        // если превышен размер — удаляем самый старый
        if (items.size() > maxSize) {
            items.remove(0);
        }
    }

    // Удаление элемента
    public boolean remove(T item) {
        return items.remove(item);
    }

    // Проверка существования элемента
    public boolean exists(T item) {
        return items.contains(item);
    }

    // Получить первый (самый старый) элемент
    public T getFirst() {
        if (items.isEmpty()) {
            return null;
        }
        return items.get(0);
    }

    // Получить последний (самый новый) элемент
    public T getLast() {
        if (items.isEmpty()) {
            return null;
        }
        return items.get(items.size() - 1);
    }

    // Получить элемент по индексу
    public T getItemByIndex(int index) {
        if (index < 0 || index >= items.size()) {
            return null;
        }
        return items.get(index);
    }
}

