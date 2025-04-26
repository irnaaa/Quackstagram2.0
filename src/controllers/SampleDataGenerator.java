package controllers;

public class SampleDataGenerator {
    public static String[][] createSampleData() {
        return new String[][] {
                { "User1", "Description for post 1", "Likes: 10", "path/to/image1.jpg" },
                { "User2", "Description for post 2", "Likes: 1", "path/to/image2.jpg" },
                { "User3", "Description for post 3", "Likes: 100", "path/to/image3.jpg" }
        };
    }
}

