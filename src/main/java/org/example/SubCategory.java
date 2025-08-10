package org.example;
import java.util.List;

public  class SubCategory {

    String name;
    String response;
    List<String> keywords;

    SubCategory(String name,List<String> keywords,String response){
        this.name=name;
        this.keywords=keywords;
        this.response=response;
    }

    String getResponse(){
        return this.response;
    }

    List<String> getKeys(){
        return keywords;
    }
}
