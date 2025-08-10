package org.example;

import java.util.List;

class Category {

    String name;
    List<String> keywords;
    List<SubCategory> subCategories;
    String response;

    public Category(String name, List<String> keywords, List<SubCategory> subCategories, String response) {
        this.name = name;
        this.keywords = keywords;
        this.subCategories = subCategories;
        this.response = response;
    }


    public List<SubCategory> getSubCategories(){
        return subCategories;
    }

    public List<String> getKeywords() {
        return keywords;
    }

    String getResponse(){
        return this.response;
    }
}
