package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {

    /*
    Паттерн "Прототип"
    1) Создаем прототип объектов
    2) Создаем абстрактный метод для клонирования в прототипе - обязываем переопределить клонирование объектов
    3) Создаем классы с конкретными объектами и расширяем прототип
    4) Определяем алгоритм клонирования объекта - задача вернуть новый объект с такими же параметрами
    5) Теперь на основе уже существующих объектов можно клонировать новые объекты и модифицировать их
    ДЗ:
    1) Вдумчиво переписать
    2) Добавить несколько фигур: треугольник, пирамида и т.д.
    3) Не читать про паттерн на сайте
     */
    public static void main(String[] args) throws CloneNotSupportedException {

      Cat cat = new Cat(9, "Pysya");

      Cat cat1 = (Cat) cat.clone();

      cat.setName("Marsik");



      System.out.println(cat1.getName());

      System.out.println(cat);

      Circle originalCircle = new Circle();
      originalCircle.x = 10;
      originalCircle.y = 20;
      originalCircle.radius = 5;
      originalCircle.color = "Синий";


      Circle copiedCircle = (Circle) originalCircle.clone();

      copiedCircle.x = 100;
      copiedCircle.color = "Зеленый";

      System.out.println("Оригинальный круг: " + originalCircle);
      System.out.println("Скопированный круг: " + copiedCircle);


    }


}