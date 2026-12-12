package src.task_3;
import java.util.*;
import java.util.function.*;

public class Task3 {
  // ==================== 3.1 Функция ====================
    
    public  <T, P> List<P> map(List<T> list, Function<T, P> function) {
        List<P> result = new ArrayList<>();
        for (T item : list) {
            result.add(function.apply(item));
        }
        return result;
    }

    // ==================== 3.2 Фильтр ====================
    
    public  <T> List<T> filter(List<T> list, Predicate<T> predicate) {
        List<T> result = new ArrayList<>();
        for (T item : list) {
            if (predicate.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    // ==================== 3.3 Сокращение ====================
    
    public  <T> T reduce(List<T> list, BinaryOperator<T> operator, T identity) {
        T result = identity;
        for (T item : list) {
            result = operator.apply(result, item);
        }
        return result;
    }

    // ==================== 3.4 Коллекционирование ====================
    
    public <T, P> P collect(List<T> list,
                                   Supplier<P> supplier,
                                   BiConsumer<P, T> accumulator) {
        P result = supplier.get();
        for (T item : list) {
            accumulator.accept(result, item);
        }
        return result;
    }
}
