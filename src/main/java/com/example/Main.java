package com.example;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
            new Student("Алиса", Arrays.asList(
                new Book("Если все кошки в мире исчезнут", 224, 2025),
                new Book("В начале было Слово — в конце будет Цифра", 464, 2025),
                new Book("Ходоровски и Мёбиус представляют: Инкал. Психовселенная", 128, 2025),
                new Book("Тревожные люди", 416, 2020),
                new Book("Там, где раки поют", 416, 2020)
            )),
            new Student("Виталик", Arrays.asList(
                new Book("Refactoring", 450, 2012),
                new Book("Clean Architecture", 432, 2017),
                new Book("Effective Java", 416, 2018),
                new Book("Head First Java", 720, 2003),
                new Book("The Mythical Man-Month", 322, 1975)
            )),
            new Student("Настя", Arrays.asList(
                new Book("Черная риторика: Власть и магия слова", 256, 2019),
                new Book("Как разговаривать с кем угодно, когда угодно и где угодно", 224, 2019),
                new Book("Бегущий за ветром", 416, 2016),
                new Book("Гуйюань Тянься: Восхождение фениксов", 704, 2024),
                new Book("Кавамура Гэнки: Если все кошки в мире исчезнут (покет)", 224, 2025)
            ))
        );

        students.stream()
            .peek(System.out::println)
            .flatMap(student -> student.getBooks().stream())
            .sorted(Comparator.comparingInt(Book::getPages))
            .distinct()
            .filter(book -> book.getYear() > 2000)
            .limit(3)
            .map(Book::getYear)
            .findFirst()
            .ifPresentOrElse(
                year -> System.out.println("Год выпуска книги: " + year),
                () -> System.out.println("Книга не найдена")
            );
    }
}