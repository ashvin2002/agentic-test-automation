import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class LoginSteps {

    private final LoginPage loginPage;

    public LoginSteps(LoginPage loginPage) {
        this.loginPage = loginPage;
    }

    @Given("the user enters username {string} and password {string}")
    public void theUserEntersUsernameAndPassword(String username, String password) {
        loginPage.enterCredentials(username, password);
    }

    @When("the user selects the remember me option")
    public void theUserSelectsTheRememberMeOption() {
        loginPage.selectRememberMe();
    }

    @When("the user submits the login form")
    public void theUserSubmitsTheLoginForm() {
        loginPage.submitLogin();
    }

    @When("the user requests a password recovery")
    public void theUserRequestsAPasswordRecovery() {
        loginPage.requestPasswordRecovery();
    }
}