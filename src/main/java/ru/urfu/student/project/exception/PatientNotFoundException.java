package ru.urfu.student.project.exception;

/**
 * Проверяемое исключение: пациент с таким именем не найден в реестре оценок.
 * Наследуется от Exception, поэтому вызывающий код обязан обработать его
 * либо объявить в сигнатуре метода через throws.
 */
public class PatientNotFoundException extends Exception {

    public PatientNotFoundException(String message) {
        super(message);
    }
}