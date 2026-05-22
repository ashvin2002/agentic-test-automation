public class OperationModeSelectionSteps {

    private final OperationModeSelectionPage page;

    public OperationModeSelectionSteps(OperationModeSelectionPage page) {
        this.page = page;
    }

    public void selectOperationMode(String mode) {
        page.selectOperationMode(mode);
    }

    public void chooseUniversalClient() {
        page.chooseUniversalClient();
    }

    public void chooseECMP() {
        page.chooseECMP();
    }
}