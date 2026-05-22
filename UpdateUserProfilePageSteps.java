import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class CertificateOfComplianceSteps {

    private final CertificateOfCompliancePage certificateOfCompliancePage;

    public CertificateOfComplianceSteps(CertificateOfCompliancePage certificateOfCompliancePage) {
        this.certificateOfCompliancePage = certificateOfCompliancePage;
    }

    @Given("the user enters the company name as {string}")
    public void theUserEntersTheCompanyNameAs(String companyName) {
        certificateOfCompliancePage.enterCompanyName(companyName);
    }

    @Given("the user enters the certificate number as {string}")
    public void theUserEntersTheCertificateNumberAs(String certificateNumber) {
        certificateOfCompliancePage.enterCertificateNumber(certificateNumber);
    }

    @Given("the user enters the validity period from {string} to {string}")
    public void theUserEntersTheValidityPeriodFromTo(String issueDate, String expiryDate) {
        certificateOfCompliancePage.enterValidityPeriod(issueDate, expiryDate);
    }

    @When("the user prints the certificate")
    public void theUserPrintsTheCertificate() {
        certificateOfCompliancePage.printCertificate();
    }

    @Then("the user closes the certificate form")
    public void theUserClosesTheCertificateForm() {
        certificateOfCompliancePage.closeCertificateForm();
    }
}