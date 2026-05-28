package com.example.firstapplication.data;

public class CardItem {
    private String title;
    private String description;
    private String tags;
    private int imageResId;

    public CardItem(String title, String description, String tags, int imageResId) {
        this.title = title;
        this.description = description;
        this.tags = tags;
        this.imageResId = imageResId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getTags() {
        return tags;
    }

    public int getImageResId() {
        return imageResId;
    }
}
