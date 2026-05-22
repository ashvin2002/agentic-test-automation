public class AdultEnrolmentSteps {

    private AdultEnrolmentPage adultEnrolmentPage;

    public AdultEnrolmentSteps(AdultEnrolmentPage adultEnrolmentPage) {
        this.adultEnrolmentPage = adultEnrolmentPage;
    }

    public AdultEnrolmentSteps selectResidentType(String residentType) {
        return adultEnrolmentPage.selectResidentType(residentType);
    }

    public AdultEnrolmentSteps chooseAddressType(String addressType) {
        return adultEnrolmentPage.chooseAddressType(addressType);
    }

    public AdultEnrolmentSteps specifyEnrolmentType(String enrolmentType) {
        return adultEnrolmentPage.specifyEnrolmentType(enrolmentType);
    }

    public AdultEnrolmentSteps enterHeadOfFamilyUID(String uid) {
        return adultEnrolmentPage.enterHeadOfFamilyUID(uid);
    }

    public AdultEnrolmentSteps confirmBiometricExceptionStatus(boolean status) {
        return adultEnrolmentPage.confirmBiometricExceptionStatus(status);
    }

    public AdultEnrolmentSteps confirmBirthProofAvailability(boolean status) {
        return adultEnrolmentPage.confirmBirthProofAvailability(status);
    }

    public AdultEnrolmentSteps indicateWhitelistedEnrolmentStatus(boolean status) {
        return adultEnrolmentPage.indicateWhitelistedEnrolmentStatus(status);
    }

    public AdultEnrolmentSteps enterLinkedEnrolmentID(String linkedID) {
        return adultEnrolmentPage.enterLinkedEnrolmentID(linkedID);
    }

    public AdultEnrolmentSteps provideResidentContactInformation(String mobileNumber, String emailID) {
        return adultEnrolmentPage.provideResidentContactInformation(mobileNumber, emailID);
    }
}