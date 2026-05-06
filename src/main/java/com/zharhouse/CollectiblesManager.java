package com.zharhouse;

import java.io.InputStream;
import java.util.*;

public class CollectiblesManager {

    private List<Collectible> objectList;

    public CollectiblesManager() {
        objectList = new ArrayList<>();
    }

    public List<Collectible> getAllCollectibles() {
        return objectList;
    }

    public void addCollectible(Collectible c) {
        objectList.add(c);
    }

    public void loadFromCSV(String fileName) {
        try {
            // ✅ читаем из resources (ВАЖНО для веба)
            InputStream input = getClass().getClassLoader().getResourceAsStream(fileName);

            if (input == null) {
                System.out.println("❌ Файл не найден: " + fileName);
                return;
            }

            Scanner scanner = new Scanner(input, "UTF-8");

            // пропускаем заголовок
            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }

            int lineNumber = 1;

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();

                if (line.isEmpty()) continue;

                // сохраняет пустые значения
                String[] data = line.split(",", -1);

                String type = data[0].trim();
                int id = parseIntSafe(data[1]);
                String image = data[2].trim();
                String title = data[3].trim();
                String objectType = data[4].trim();
                String year = data[5].trim();
                String condition = data[6].trim();
                String owner = data[7].trim();

                // защита от пустых значений
                if (condition.isEmpty()) condition = "неизвестно";
                if (owner.isEmpty()) owner = "неизвестно";
                if (year.isEmpty()) year = "0";

                Collectible collectible = null;

                switch (type) {

                    case "Картина":
                        collectible = new Painting(
                                type,
                                id,
                                image,
                                title,
                                year,
                                condition,
                                owner
                        );
                        break;

                    case "Минерал":
                        collectible = new Mineral(
                                type,
                                id,
                                image,
                                objectType,
                                year,
                                condition,
                                owner
                        );
                        break;

                    case "Памятные_вещи":
                        collectible = new Memorabilia(
                                type,
                                id,
                                image,
                                objectType,
                                year,
                                condition,
                                owner
                        );
                        break;

                    case "Скульптура":
                        collectible = new Sculpture(
                                type,
                                id,
                                image,
                                objectType,
                                year,
                                condition,
                                owner
                        );
                        break;

                    default:
                        System.out.println("❗ Неизвестный тип: " + type + " (строка " + lineNumber + ")");
                        break;
                }

                if (collectible != null) {
                    addCollectible(collectible);
                }

                lineNumber++;
            }

            scanner.close();

        } catch (Exception e) {
            System.out.println("❌ Ошибка загрузки CSV: " + e.getMessage());
        }
    }

    private int parseIntSafe(String value) {
        try {
            if (value == null || value.isEmpty()) return 0;
            return Integer.parseInt(value.trim());
        } catch (Exception e) {
            return 0;
        }
    }

    public void sortByID() {
        objectList.sort(Comparator.comparingInt(Collectible::getID));
    }
}










