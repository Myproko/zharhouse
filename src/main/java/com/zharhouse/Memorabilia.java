package com.zharhouse;

public class Memorabilia extends Collectible {

    private String objectType;

    public Memorabilia(String collectibleType,
                       int id,
                       String image,
                       String objectType,
                       String yearOfOrigin,
                       String conditionDescription,
                       String ownerName) {

        super(collectibleType, id, image, yearOfOrigin, conditionDescription, ownerName);
        this.objectType = objectType;
    }

    // ===== GET =====

    public String getObjectType() {
        return objectType;
    }

    // ===== DISPLAY =====

    @Override
    public String displayCollectible() {
        return super.toString() +
                ", Тип объекта: " + objectType;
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
                "" + "," +              // название пустое
                objectType + "," +
                yearOfOrigin + "," +
                conditionDescription + "," +
                ownerName;
    }
}