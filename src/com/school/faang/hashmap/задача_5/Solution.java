package com.school.faang.hashmap.задача_5;

import java.util.HashMap;
import java.util.Map;

public class Solution {
    public static void main(String[] args) {
        String sentence = ("Сановитый, жирный Бык Маллиган возник из лестничного Жирный проема, " +
                "неся в руках ЖИРНЫЙ чашку с пеной, на которой накрест лежали зеркальце и бритва. " +
                "Желтый жирный халат его, враспояску, слегка вздымался жирный за ним на мягком утреннем жирный ветерке.")
                .toLowerCase()
                .replaceAll("[^a-zA-Zа-яА-Я ]", "");

        Map<String, Integer> wordCount = new HashMap<>();

        for (String word : sentence.split(" ")) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            if (entry.getValue() > 5) {
                System.out.println("Слово " + entry.getKey() + " повторяется " + entry.getValue() + " раз");
            }
        }
    }
}
