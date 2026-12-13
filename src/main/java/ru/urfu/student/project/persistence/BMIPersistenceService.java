package ru.urfu.student.project.persistence;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import ru.urfu.student.project.model.BMIAssessment;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Сервис персистентности оценок ИМТ в формате JSON.
 * Использует библиотеку Jackson (jackson-databind).
 *
 * Отвечает за:
 *  - чтение списка оценок из файла при запуске приложения;
 *  - запись обновлённого списка в файл после каждого изменения.
 *
 * Данные хранятся в файле bmi_data.json в рабочей директории приложения.
 */
public class BMIPersistenceService {

    private static final String FILE_NAME = "bmi_data.json";
    private final Path filePath;
    private final ObjectMapper objectMapper;

    public BMIPersistenceService() {
        this.filePath = Path.of(FILE_NAME);
        this.objectMapper = new ObjectMapper();
        this.objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    /**
     * Загружает список оценок из JSON-файла.
     * Если файл отсутствует, возвращает пустой список (первый запуск).
     */
    @SuppressWarnings("unchecked")
    public List<BMIAssessment> load() {
        if (!Files.exists(filePath)) {
            return new ArrayList<>();
        }
        try {
            File file = filePath.toFile();
            // Jackson поддерживает десериализацию записей (record) начиная с версии 2.12.
            // TypeReference нужен, чтобы сохранить информацию о типе элементов списка.
            List<BMIAssessment> list = objectMapper.readValue(file, new TypeReference<List<BMIAssessment>>() {});
            return list != null ? list : new ArrayList<>();
        } catch (IOException e) {
            System.err.println("Ошибка чтения файла данных: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Сохраняет список оценок в JSON-файл.
     * Вызывается после каждого изменения данных (добавления новой оценки).
     */
    public void save(List<BMIAssessment> assessments) {
        try {
            File file = filePath.toFile();
            objectMapper.writeValue(file, assessments);
            System.out.println("[Персистентность] Данные сохранены в файл: " + file.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Ошибка сохранения файла данных: " + e.getMessage());
        }
    }
}