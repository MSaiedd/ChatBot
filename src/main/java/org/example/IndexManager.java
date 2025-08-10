package org.example;

import java.util.HashMap;
import java.util.List;

public class IndexManager {
    private final HashMap<String, SubCategory> keywordIndex = new HashMap<>();

    public IndexManager(List<Category> allCategories) {
        buildIndex(allCategories);
    }

    private void buildIndex(List<Category> allCategories) {
        for (Category cat : allCategories) {
            for (SubCategory sub : cat.getSubCategories()) {
                for (String kw : sub.getKeys()) {
                    keywordIndex.put(kw.toLowerCase(), sub);
                }
            }
        }
    }

    public SubCategory findSubcategory(String keyword) {
        return keywordIndex.get(keyword.toLowerCase());
    }
}
