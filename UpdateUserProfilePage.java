import org.assertj.swing.fixture.AbstractContainerFixture;
import org.assertj.swing.fixture.JButtonFixture;
import org.assertj.swing.fixture.JTextFieldFixture;

public class ApplicationFormPage {

    private final AbstractContainerFixture<javax.swing.JPanel> panel;

    private static final String INPUT_FIELD_NAME = "Input Field";
    private static final String SUBMIT_BUTTON_NAME = "Submit";

    public ApplicationFormPage(AbstractContainerFixture<javax.swing.JPanel> panel) {
        this.panel = panel;
    }

    public ApplicationFormPage enterRequiredInformation(String text) {
        JTextFieldFixture inputField = panel.textBox(INPUT_FIELD_NAME);
        inputField.deleteText();
        inputField.enterText(text);
        return this;
    }

    public ApplicationFormPage submitApplication() {
        JButtonFixture submitButton = panel.button(SUBMIT_BUTTON_NAME);
        submitButton.click();
        return this;
    }
}