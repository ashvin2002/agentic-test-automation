import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class ApplicationFormSteps {

    private final ApplicationFormPage applicationFormPage;

    public ApplicationFormSteps(ApplicationFormPage applicationFormPage) {
        this.applicationFormPage = applicationFormPage;
    }

    @Given("the user enters {string} into the required information field")
    public void theUserEntersIntoTheRequiredInformationField(String text) {
        applicationFormPage.enterRequiredInformation(text);
    }

    @When("the user submits the application")
    public void theUserSubmitsTheApplication() {
        applicationFormPage.submitApplication();
    }
}