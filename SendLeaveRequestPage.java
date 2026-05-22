public class OperationModeSelectionPage extends AbstractContainerFixture {

    private static final String UNIVERSAL_CLIENT_RADIO_BUTTON = "Universal Client";
    private static final String ECMP_RADIO_BUTTON = "ECMP";

    public OperationModeSelectionPage selectOperationMode(String mode) {
        getRadioButton(mode).click();
        return this;
    }

    public OperationModeSelectionPage chooseUniversalClient() {
        return selectOperationMode(UNIVERSAL_CLIENT_RADIO_BUTTON);
    }

    public OperationModeSelectionPage chooseECMP() {
        return selectOperationMode(ECMP_RADIO_BUTTON);
    }
}