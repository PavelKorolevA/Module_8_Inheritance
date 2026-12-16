package middle.task.one;

public class ResearchPaper extends Material {
    public ResearchPaper(String title) {
        super(title);
    }

    @Override
    public String getType() {
        return "Научный труд";
    }
}
