public class ReminderNote extends personlanote {
    private String deadline;

    public ReminderNote(String heading, String description, String deadline) {
        super(heading, description);
        this.deadline = deadline;
    }
    public String getDeadline() {
        return deadline;
    }
    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }
    @Override
    public String getDetails() {
        return "Category: Reminder Note\n"
             + "Heading: " + getHeading() + "\n"
             + "Description: " + getDescription() + "\n"
             + "Deadline: " + deadline + "\n"
             + "----------------------------------------\n";
    }
}
