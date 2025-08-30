package org.example;

import org.json.JSONObject;
import org.json.JSONArray;

import java.util.*;

import java.io.IOException;

import java.nio.file.Files;
import java.nio.file.Path;


public class Main {
    public static void main(String[] args) {

        userInterface();
    }

    private static void userInterface() {

        JSONArray listOfQuestions = randomQuestion(fetchQuestionsFromFile());
        Scanner sc                = new Scanner(System.in);
        int score                 = 0;

        for (int i = 0; i < 5; i++) {

            System.out.println("Question Number: " +  i + 1);

            JSONObject question = listOfQuestions.getJSONObject(i);
            System.out.println(question.getString("question"));

            System.out.println("Options: ");
            JSONArray options = question.getJSONArray("choices");
            int k = 1;
            for (Object option: options) {
                System.out.println(k + " " + option.toString());
                k++;
            }

            System.out.println("Your choice: ");
            int choice = sc.nextInt();
            if (choice == question.getInt("answerIndex"))
            {
                score++;
            }

            System.out.println();
        }

        System.out.println("Final Score: " + score);
    }

    private static JSONArray fetchQuestionsFromFile() {

        Path pathToFile =
                Path.of("C:\\Users\\mishr\\IdeaProjects\\JavaQuizGame\\src\\main\\resources\\questions.json");

        JSONArray jsonListOfQuestions = new JSONArray();
        try {
            String fileData = Files.readString(pathToFile);

            JSONObject jsonObject = new JSONObject(fileData);
            jsonListOfQuestions = jsonObject.getJSONArray("QuestionList");

        }
        catch (Exception error) {
            error.printStackTrace();
        }
        return jsonListOfQuestions;

    }

    private static JSONArray randomQuestion(JSONArray listOfQuestions) {
        return randomQuestion(5, listOfQuestions);
    }
    private static JSONArray randomQuestion(int numberOfQuestions, JSONArray listOfQuestions) {
        int [] checkRandom          = new int[listOfQuestions.length()];
        JSONArray finalQuestionList = new JSONArray();
        Random random               = new Random();

        for (int i = 0; i < numberOfQuestions; i++) {
            int randomIdentifier = random.nextInt(0, listOfQuestions.length());
            if (checkRandom[randomIdentifier] == 0) {
                checkRandom[randomIdentifier] = 1;
                finalQuestionList.put(listOfQuestions.get(randomIdentifier));
            }
            else {
                i--;
                continue;
            }
        }
        return finalQuestionList;
    }
}

