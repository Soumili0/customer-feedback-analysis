class Feedback {
    private String text;
    private int rating;
    private String category;

    public Feedback(String text, int rating) {
        this.text = text;
        this.rating = rating;
        this.category = categorize(rating);
    }

    private String categorize(int rating) {
        if (rating >= 4) return "Positive";
        else if (rating == 3) return "Neutral";
        else return "Negative";
    }

    public String getText() { return text; }
    public int getRating() { return rating; }
    public String getCategory() { return category; }

    @Override
    public String toString() {
        return text + "," + rating + "," + category;
    }
}