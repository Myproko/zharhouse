package com.zharhouse;

import java.util.Comparator;
import java.util.List;

public class YearEstimate {

    public static String statistics(List<Collectible> list) {

        if (list == null || list.isEmpty()) {
            return "Нет данных для анализа";
        }

        try {

            // ===== САМЫЙ НОВЫЙ =====

            Collectible newest = list.stream()
                    .max(Comparator.comparingInt(Collectible::getYearAsInt))
                    .orElse(null);

            // ===== САМЫЙ СТАРЫЙ =====

            Collectible oldest = list.stream()
                    .min(Comparator.comparingInt(Collectible::getYearAsInt))
                    .orElse(null);

            // ===== СТАТИСТИКА СОСТОЯНИЙ =====

            int excellent = 0;
            int restored = 0;
            int notRestored = 0;
            int unknown = 0;

            for (Collectible c : list) {

                String condition =
                        c.getCondition().toLowerCase();

                switch (condition) {

                    case "отличное" -> excellent++;

                    case "отреставрировано" -> restored++;

                    case "не отреставрировано" -> notRestored++;

                    default -> unknown++;
                }
            }

            // ===== КОЛИЧЕСТВО =====

            int size = list.size();

            // ===== ТИПЫ КОЛЛЕКЦИЙ =====

            long paintings = list.stream()
                    .filter(c -> c.getType().equals("Картина"))
                    .count();

            long minerals = list.stream()
                    .filter(c -> c.getType().equals("Минерал"))
                    .count();

            long memorabilia = list.stream()
                    .filter(c -> c.getType().equals("Памятные_вещи"))
                    .count();

            long sculptures = list.stream()
                    .filter(c -> c.getType().equals("Скульптура"))
                    .count();

            // ===== ТЕКСТ СТАТИСТИКИ =====

            return """
                    
                    ===== СТАТИСТИКА КОЛЛЕКЦИИ =====
                    
                    Всего объектов: %d
                    
                    
                    ===== КАТЕГОРИИ =====
                    
                    Картины: %d
                    Минералы: %d
                    Памятные вещи: %d
                    Скульптуры: %d
                    
                    
                    ===== СОСТОЯНИЕ =====
                    
                    Отличное: %d
                    Отреставрировано: %d
                    Не отреставрировано: %d
                    Неизвестно: %d
                    
                    
                    ===== ДАТЫ =====
                    
                    Самый новый объект:
                    %s
                    
                    
                    Самый старый объект:
                    %s
                    
                    """.formatted(

                    size,

                    paintings,
                    minerals,
                    memorabilia,
                    sculptures,

                    excellent,
                    restored,
                    notRestored,
                    unknown,

                    newest,
                    oldest
            );

        } catch (Exception e) {

            return "Ошибка при расчёте статистики: "
                    + e.getMessage();
        }
    }

    // ===== СОРТИРОВКА ПО ГОДУ =====

    public static void sortByYear(List<Collectible> list) {

        list.sort(
                Comparator.comparingInt(
                        Collectible::getYearAsInt
                )
        );
    }

    // ===== СОРТИРОВКА ПО ТИПУ =====

    public static void sortByType(List<Collectible> list) {

        list.sort(
                Comparator.comparing(
                        Collectible::getType
                )
        );
    }
}




