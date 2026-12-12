package src;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

import src.task_1.*;
import src.task_2.*;
import src.task_3.*;
import src.add.*;

public class Main {




  public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
  
  printMenu();
  try {
    int taskNumber = sc.nextInt();
    selectTask(taskNumber);
  }
  catch(IllegalArgumentException e) {
    System.out.println(e);
  }
   
  
    
  }









  public static void printMenu() {
    System.out.println("1)Создайте сущность Хранилище, которая обладает следующими характеристиками:\n" + //
            "• Может хранить один произвольный объект в один момент времени.\n" + //
            "• Хранилище неизменяемо.\n" + //
            "• Объект кладется в Хранилище при его создании. В качестве объекта может быть\n" + //
            "сохранено также и значение null.\n" + //
            "• Хранилище может вернуть ссылку на Объект.\n" + //
            "• Если вместо объекта хранится null, необходимо вернуть какое-либо альтернативное\n" + //
            "значение.\n" + //
            "• Метод получения значения должен работать с тем типом данных, который был указан во\n" + //
            "время создания объекта");
System.out.println("2)Измените сущность Линия из задачи 2.6.3, таким образом, чтобы\n" + //
    "• При создании её объекта можно было точно указать тип точки, на которой расположена\n" + //
    "линия: двухмерная или трехмерная (из задачи 2.3.5).\n" + //
    "• Методы получения и установки значения Точки также могли работать с типом указанным\n" + //
    "при создании объекта.\n" + //
    "• Граница стирания не может быть хуже двумерной точки.\n" + //
    "Создайте и выведите на экран произвольную линию в трехмерном пространстве.");
System.out.println("3)Создайте метод, принимающий Линию из задачи 3.1.5 (с любой допустимой параметризацией)\n" + //
    "сдвигающей точку начала на 10 единиц по оси X. Например, если X был 5, то должен стать 15, если\n" + //
    "X был -7, то должен стать -17.");
System.out.println("4)Разработайте такой метод, который будет принимать список значений типа T, и объект имеющий\n" + //
    "единственный метод apply. Данный метод надо применить к каждому элементу списка, и вернуть\n" + //
    "новый список значений типа P, при этом типы T и P могут совпадать, а могут не совпадать.");
System.out.println("5)Разработайте такой метод, который будет принимать список значений типа T и объект имеющий\n" + //
    "единственный метод test (принимает T и возвращает boolean). Верните новый список типа T, из\n" + //
    "которого удалены все значения не прошедшие проверку условием.");
System.out.println("6)Разработайте такой метод, который будет принимать список значений типа T и способ с помощью\n" + //
    "которого список значений можно свести к одному значению типа T, которое и возвращается из\n" + //
    "метода.");
System.out.println("7)Разработайте такой метод, который будет возвращать коллекцию типа P со значениями типа T.\n" + //
    "Данный метод будет принимать:\n" + //
    "1. Список исходных значений\n" + //
    "2. Способ создания результирующей коллекции\n" + //
    "3. Способ передачи значений исходного списка в результирующую коллекцию.");

System.out.println("-->");
  }
  public static void selectTask(int taskNumber) {
    Task3 task_3 = new Task3() ;
    List<String> strings = Arrays.asList("qwerty", "asdfg", "zx");
    List<Integer> numbers = Arrays.asList(1, -3, 7);
    List<int[]> arrays = Arrays.asList(
                new int[]{1, 5, 3},
                new int[]{10, 2, 8},
                new int[]{-4, -1, -7}
        );

    switch (taskNumber) {
      case 0:
        break ; 
        
      case 1:
        System.out.println("Задача 1");

        
        

        

        
        Storage<Integer> s1 = new Storage<>(null, 0);
        System.out.println(s1.toString());
      
        

        
        Storage<Integer> s2 = new Storage<>(99, -1);
        System.out.println(s2.toString());

        
        Storage<String> s3 = new Storage<>(null, "default");
        System.out.println(s3.toString());

        
        Storage<String> s4 = new Storage<>("hello", "hello world");
        System.out.println(s4.toString());

       

        
        break;
      case 2:
        
        Point3D p1 = new Point3D(1.0, 2.0, 3.0);
        Point3D p2 = new Point3D(4.0, 5.0, 6.0);
        GenericLine<Point3D> line3D = new GenericLine<>(p1, p2, Point3D.class);

        System.out.println("Трехмерная линия: " + line3D);

        
        Point3D newStart = new Point3D(10.0, 20.0, 30.0);
        line3D.setStart(newStart);
        System.out.println("После изменения начала: " + line3D);

        Point p2d1 = new Point(0.0, 0.0);
        Point p2d2 = new Point(10.0, 10.0);
        GenericLine<Point> line2D = new GenericLine<>(p2d1, p2d2 , Point.class);
        System.out.println("Двумерная линия: " + line2D);

        
        break;
      case 3:
        
        GenericLine<Point> line2D_task3 = new GenericLine<>(
                new Point(5, 3), new Point(20, 3), Point.class);
        System.out.println("До сдвига (2D):    " + line2D_task3);
        line2D_task3.shiftStartX(line2D_task3);
        System.out.println("После сдвига (2D): " + line2D_task3); // x: 15

        // 3D линия
        GenericLine<Point3D> line3D_task3 = new GenericLine<>(
                new Point3D(-7, 2, 5), new Point3D(10, 2, 5), Point3D.class);
        System.out.println("До сдвига (3D):    " + line3D_task3);
        line3D_task3.shiftStartX(line3D_task3);
        System.out.println("После сдвига (3D): " + line3D_task3); // x: 3


        break;
      case 4 :
        
        // 1. Список строк -> список длин строк
        
        List<Integer> lengths = task_3.map(strings, String::length);
        System.out.println("Длины строк: " + lengths); // [6, 5, 2]

        // 2. Список чисел -> модули чисел
        
        List<Integer> absNumbers = task_3.map(numbers, Math::abs);
        System.out.println("Модули чисел: " + absNumbers); // [1, 3, 7]

        // 3. Список массивов -> список максимумов каждого массива
        
        List<Integer> maxValues = task_3.map(arrays, arr -> Arrays.stream(arr).max().getAsInt());
        System.out.println("Максимумы массивов: " + maxValues); // [5, 10, -1]
        break;
      case 5:
        // 1. Строки длиной >= 3
        List<String> filteredStrings = task_3.filter(strings, s -> s.length() >= 3);
        System.out.println("Строки длиной >= 3: " + filteredStrings); // [qwerty, asdfg]

        // 2. Положительные элементы
        List<Integer> positive = task_3.filter(numbers, n -> n > 0);
        System.out.println("Положительные: " + positive); // [1, 7]

        // 3. Массивы без положительных элементов
        List<int[]> noPositiveArrays = task_3.filter(arrays, arr ->
                Arrays.stream(arr).noneMatch(x -> x > 0));
        System.out.println("Массивы без положительных: " +
                noPositiveArrays.stream().map(Arrays::toString).toList()); // [[-4, -1, -7]]
        break;
      case 6:
        // 1. Строки -> одна большая строка
        String concatenated = task_3.reduce(strings, (a, b) -> a + b, "");
        System.out.println("Конкатенация строк: " + concatenated); // qwertyasdfgzx

        // 2. Сумма чисел
        Integer sum = task_3.reduce(numbers, Integer::sum, 0);
        System.out.println("Сумма чисел: " + sum); // 5

        // 3. Список списков -> общее количество элементов
        List<List<Integer>> listOfLists = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5),
                Arrays.asList(6, 7, 8, 9)
        );
        // Вариант через map + reduce (в одно действие через map + sum)
        Integer totalCount = task_3.reduce(
                task_3.map(listOfLists, List::size),
                Integer::sum,
                0
        );
        System.out.println("Общее количество элементов: " + totalCount); // 9

        // Демонстрация безопасности при пустом списке
        List<String> empty = Collections.emptyList();
        String safeResult = task_3.reduce(empty, (a, b) -> a + b, "");
        System.out.println("Пустой список (безопасно): '" + safeResult + "'");
        break;
      case 7 : 
        // 1. Разбить числа на положительные и отрицательные (два подсписка)
        Map<String, List<Integer>> partitioned = task_3.collect(
                numbers,
                HashMap::new,
                (map, n) -> {
                    String key = n >= 0 ? "positive" : "negative";
                    map.computeIfAbsent(key, k -> new ArrayList<>()).add(n);
                }
        );
        System.out.println("Разбиение чисел: " + partitioned);
        // {positive=[1, 7], negative=[-3]}

        // 2. Разбить строки по длине
        List<String> words = Arrays.asList("qwerty", "asdfg", "zx", "qw");
        Map<Integer, List<String>> byLength = task_3.collect(
                words,
                HashMap::new,
                (map, s) -> map.computeIfAbsent(s.length(), k -> new ArrayList<>()).add(s)
        );
        System.out.println("Разбиение строк по длине: " + byLength);
        // {2=[zx, qw], 5=[asdfg], 6=[qwerty]}

        // 3. Набор без дубликатов (Set)
        List<String> withDuplicates = Arrays.asList("qwerty", "asdfg", "qwerty", "qw");
        Set<String> uniqueSet = task_3.collect(
                withDuplicates,
                HashSet::new,
                Set::add
        );
        System.out.println("Уникальные значения: " + uniqueSet);
        // [qwerty, asdfg, qw]
        break ;
      default:
        System.out.println("Неверный номер задачи");
    }
  }
}
