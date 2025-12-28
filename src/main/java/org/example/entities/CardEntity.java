package org.example.entities;

import org.example.entities.enums.Category;
import org.example.entities.enums.Styles;

public class CardEntity {

    private Long Id;
    private String image;
    private String name;
    private String description;
    private Styles style;
    private Integer atkPoint;
    private Integer defPoint;
    private Category category;

    public CardEntity(Long id, String image, String name, String description,
                      Styles style, Integer atkPoint, Integer defPoint, Category category) {
        Id = id;
        this.image = image;
        this.name = name;
        this.description = description;
        this.style = style;
        this.atkPoint = atkPoint;
        this.defPoint = defPoint;
        this.category = category;
    }

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Styles getStyle() {
        return style;
    }

    public void setStyle(Styles style) {
        this.style = style;
    }

    public Integer getAtkPoint() {
        return atkPoint;
    }

    public void setAtkPoint(Integer atkPoint) {
        this.atkPoint = atkPoint;
    }

    public Integer getDefPoint() {
        return defPoint;
    }

    public void setDefPoint(Integer defPoint) {
        this.defPoint = defPoint;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

}
