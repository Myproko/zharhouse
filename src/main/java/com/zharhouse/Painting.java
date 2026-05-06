package com.zharhouse;

public class Painting extends Collectible {

    private String title;

    public Painting(String collectibleType,
                    int id,
                    String image,
                    String title,
                    String yearOfOrigin,
                    String conditionDescription,
                    String ownerName) {

        super(collectibleType, id, image, yearOfOrigin, conditionDescription, ownerName);
        this.title = title;
    }

    // ===== GET =====

    public String getTitle() {
        return title;
    }

    // ===== DISPLAY =====

    @Override
    public String displayCollectible() {
        return super.toString() +
                ", Название: " + title;
    }

    // ===== CSV =====

    @Override
    public String getCSVHeader() {
        return "ТипКоллекции,id,изображение,название,типОбъекта,годСоздания,состояние,владелец";
    }

    @Override
    public String toCSVRow() {
        return collectibleType + "," +
                id + "," +
                image + "," +
                title + "," +
                "" + "," +   // типОбъекта пустой
                yearOfOrigin + "," +
                conditionDescription + "," +
                ownerName;
    }
}





