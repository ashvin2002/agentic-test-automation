import org.assertj.swing.core.AbstractContainerFixture;
import org.assertj.swing.core.GenericType;
import org.assertj.swing.fixture.JButtonFixture;
import org.assertj.swing.fixture.JTextFieldFixture;

public class CertificateOfCompliancePage {

    private final AbstractContainerFixture<GenericType> </> window;

    private static final String COMPANY_NAME_FIELD = "Company Name";
    private static final String CERTIFICATE_NUMBER_FIELD = "Certificate Number";
    private static final String ISSUE_DATE_FIELD = "Certificate Issue Date";
    private static final String EXPIRY_DATE_FIELD = "Certificate Expiry Date";
    private static final String PRINT_BUTTON = "Print";
    private static final String CLOSE_BUTTON = "Close";

    public CertificateOfCompliancePage(AbstractContainerFixture<GenericType> </> window) {
        this.window = window;
    }

    public CertificateOfCompliancePage enterCompanyName(String companyName) {
        window.textBox(COMPANY_NAME_FIELD).enterText(companyName);
        return this;
    }

    public CertificateOfCompliancePage enterCertificateNumber(String certificateNumber) {
        window.textBox(CERTIFICATE_NUMBER_FIELD).enterText(certificateNumber);
        return this;
    }

    public CertificateOfCompliancePage enterValidityPeriod(String issueDate, String expiryDate) {
        window.textBox(ISSUE_DATE_FIELD).enterText(issueDate);
        window.textBox(EXPIRY_DATE_FIELD).enterText(expiryDate);
        return this;
    }

    public CertificateOfCompliancePage printCertificate() {
        window.button(PRINT_BUTTON).click();
        return this;
    }

    public void closeCertificateForm() {
        window.button(CLOSE_BUTTON).click();
    }
}