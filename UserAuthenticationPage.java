import org.assertj.swing.fixture.AbstractContainerFixture;
import org.assertj.swing.fixture.JLabelFixture;
import org.assertj.swing.fixture.JTextFieldFixture;
import org.assertj.swing.fixture.JComboBoxFixture;
import org.assertj.swing.fixture.JCheckBoxFixture;
import org.assertj.swing.fixture.JButtonFixture;

public class ApplicationFormPage {

    private final AbstractContainerFixture<javax.swing.JPanel> panel;

    private static final String FIRST_NAME_TEXT = "First Name";
    private static final String LAST_NAME_TEXT = "Last Name";
    private static final String EMAIL_TEXT = "Email";
    private static final String COUNTRY_COMBO = "Country";
    private static final String MALE_CHECKBOX = "Male";
    private static final String FEMALE_CHECKBOX = "Female";
    private static final String TERMS_CHECKBOX = "I agree to the Terms and Conditions";
    private static final String SUBMIT_BUTTON = "Submit";

    public ApplicationFormPage(AbstractContainerFixture<javax.swing.JPanel> panel) {
        this.panel = panel;
    }

    public ApplicationFormPage enterPersonalDetails(String firstName, String lastName, String email) {
        panel.textBox(FIRST_NAME_TEXT).enterText(firstName);
        panel.textBox(LAST_NAME_TEXT).enterText(lastName);
        panel.textBox(EMAIL_TEXT).enterText(email);
        return this;
    }

    public ApplicationFormPage selectCountry(String country) {
        panel.comboBox(COUNTRY_COMBO).selectItem(country);
        return this;
    }

    public ApplicationFormPage selectGender(String gender) {
        if ("Male".equalsIgnoreCase(gender)) {
            panel.checkBox(MALE_CHECKBOX).check();
        } else if ("Female".equalsIgnoreCase(gender)) {
            panel.checkBox(FEMALE_CHECKBOX).check();
        }
        return this;
    }

    public ApplicationFormPage agreeToTerms() {
        panel.checkBox(TERMS_CHECKBOX).check();
        return this;
    }

    public void submitApplication() {
        panel.button(SUBMIT_BUTTON).click();
    }
}