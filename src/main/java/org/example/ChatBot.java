package org.example;

import java.util.List;

public class ChatBot {

    private final List<Category> serviceCategories;
    private final String defaultResponse;
    //private final IndexManager indexManager;

    public ChatBot(List<Category> serviceCategories) {
        this.serviceCategories = serviceCategories;
      //  this.indexManager = indexManager;
        this.defaultResponse = "I'm sorry, I can't assist with that. You can ask about 'Billing' or 'Network Issues'.";
    }

    public String processUserInput(String userInput) {
        String cleanedInput = userInput.toLowerCase().trim();

        if (cleanedInput.isEmpty()) {
            return "Please ask a question.";
        }


        //thats will be good for wingle inputs (but if we will apply it we can do it using fuzz matching or - ngram matching)
        //SubCategory matchedSub = indexManager.findSubcategory(input);


        // Priority 1: Check for a specific subcategory keyword match
        for (Category category : serviceCategories) {
            for (SubCategory subcategory : category.getSubCategories()) {
                for (String keyword : subcategory.getKeys()) {
                    if (cleanedInput.contains(keyword)) {
                        return subcategory.getResponse();
                    }
                }
            }
        }

        // Priority 2: Check for a general category keyword match
        for (Category category : serviceCategories) {
            for (String keyword : category.getKeywords()) {
                if (cleanedInput.contains(keyword)) {
                    return category.getResponse();
                }
            }
        }

        // Default response if no match is found
        return defaultResponse;
    }
}
