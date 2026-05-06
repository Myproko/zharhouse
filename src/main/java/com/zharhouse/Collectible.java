package com.zharhouse;

public abstract class Collectible {

    protected String collectibleType;
    protected int id;
    protected String image;              // 🔥 добавили
    protected String yearOfOrigin;
    protected String conditionDescription;
    protected String ownerName;

    public Collectible(String collectibleType, int id, String image,
                       String yearOfOrigin, String conditionDescription, String ownerName) {

        this.collectibleType = collectibleType;
        this.id = id;
        this.image = image;
        this.yearOfOrigin = yearOfOrigin;
        this.conditionDescription = conditionDescription;
        this.ownerName = ownerName;
    }

    // ====== ГЕТТЕРЫ ======

    public int getID() {
        return id;
    }

    public String getImage() {
        return image;
    }

    public String getYearOfOrigin() {
        return yearOfOrigin;
    }

    public String getCondition() {
        return conditionDescription;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getType() {
        return collectibleType;
    }

    // ====== РАБОТА С ГОДОМ ======

    public int getYearAsInt() {
        try {
            if (yearOfOrigin == null || yearOfOrigin.isEmpty()) return 0;
            return Integer.parseInt(yearOfOrigin);
        } catch (Exception e) {
            return 0;
        }
    }

    // ====== SET ======

    public void setCondition(String conditionDescription) {
        this.conditionDescription = conditionDescription;
    }

    public void setImage(String image) {
        this.image = image;
    }

    // ====== ВЫВОД ======

    @Override
    public String toString() {
        return "Тип: " + collectibleType +
                ", ID: " + id +
                ", Год: " + yearOfOrigin +
                ", Состояние: " + conditionDescription +
                ", Владелец: " + ownerName;
    }

    public String toShortString() {
        return collectibleType + " | ID: " + id;
    }

    // ====== АБСТРАКТНЫЕ ======

    public abstract String displayCollectible();
    public abstract String toCSVRow();
    public abstract String getCSVHeader();
}

