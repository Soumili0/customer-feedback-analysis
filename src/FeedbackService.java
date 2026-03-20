import java.io.*;
import java.util.*;

class FeedbackService {
    private List<Feedback> feedbackList = new ArrayList<>();
    private final String FILE_NAME = "feedback_data.txt";

    public FeedbackService() {
        loadFromFile();
    }

    public void addFeedback(String text, int rating) {
        if (text == null || text.trim().isEmpty()) {
            System.out.println("Feedback cannot be empty!");
            return;
        }
        if (rating < 1 || rating > 5) {
            System.out.println("Rating must be between 1 and 5!");
            return;
        }

        Feedback fb = new Feedback(text, rating);
        feedbackList.add(fb);
        saveToFile(fb);
        System.out.println("Feedback added successfully!");
    }

    public void showSummary() {
        if (feedbackList.isEmpty()) {
            System.out.println("No feedback available.");
            return;
        }

        int total = feedbackList.size();
        int sum = 0;
        int pos = 0, neu = 0, neg = 0;

        for (Feedback fb : feedbackList) {
            sum += fb.getRating();
            switch (fb.getCategory()) {
                case "Positive": pos++; break;
                case "Neutral": neu++; break;
                case "Negative": neg++; break;
            }
        }

        double avg = (double) sum / total;

        System.out.println("\n----- Summary Report -----");
        System.out.println("Total Feedback: " + total);
        System.out.println("Average Rating: " + avg);
        System.out.println("Positive: " + pos);
        System.out.println("Neutral: " + neu);
        System.out.println("Negative: " + neg);
    }

    private void saveToFile(Feedback fb) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(fb.toString());
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    private void loadFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String text = parts[0];
                    int rating = Integer.parseInt(parts[1]);
                    feedbackList.add(new Feedback(text, rating));
                }
            }
        } catch (IOException e) {
            
        }
    }
}