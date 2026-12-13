package ru.urfu.student.project.exception;

/**
 * Непроверяемое исключение: рассчитанный ИМТ выходит за биологически возможные
 * пределы, что свидетельствует о некорректных исходных данных (вес или рост).
 * Наследуется от RuntimeException, поэтому обработка не обязательна,
 * но может быть выполнена в подходящем месте программы.
 */
public class BiologicallyImpossibleBMIException extends RuntimeException {

    public BiologicallyImpossibleBMIException(String message) {
        super(message);
    }
}