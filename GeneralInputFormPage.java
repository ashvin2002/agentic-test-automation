public class AdultEnrolmentPage extends AbstractContainerFixture {
    private static final String RESIDENT_TYPE_LABEL = "Resident Type";
    private static final String ADDRESS_TYPE_LABEL = "Address Type";
    private static final String ENROLMENT_TYPE_LABEL = "Enrolment Type";
    private static final String HEAD_OF_FAMILY_UID_LABEL = "Head of Family UID";
    private static final String BIOMETRIC_EXCEPTION_LABEL = "Biometric Exception";
    private static final String BIRTH_PROOF_LABEL = "Birth Proof Availability";
    private static final String WHITELISTED_STATUS_LABEL = "Whitelisted Enrolment";
    private static final String LINKED_ENROLMENT_ID_LABEL = "Linked Enrolment ID";
    private static final String MOBILE_NUMBER_LABEL = "Mobile Number";
    private static final String EMAIL_ID_LABEL = "Email ID";

    public AdultEnrolmentPage selectResidentType(String residentType) {
        return selectFromComboBox(RESIDENT_TYPE_LABEL, residentType);
    }

    public AdultEnrolmentPage chooseAddressType(String addressType) {
        return selectFromComboBox(ADDRESS_TYPE_LABEL, addressType);
    }

    public AdultEnrolmentPage specifyEnrolmentType(String enrolmentType) {
        return selectFromComboBox(ENROLMENT_TYPE_LABEL, enrolmentType);
    }

    public AdultEnrolmentPage enterHeadOfFamilyUID(String uid) {
        return enterText(HEAD_OF_FAMILY_UID_LABEL, uid);
    }

    public AdultEnrolmentPage confirmBiometricExceptionStatus(boolean status) {
        return clickButton(BIOMETRIC_EXCEPTION_LABEL, status);
    }

    public AdultEnrolmentPage confirmBirthProofAvailability(boolean status) {
        return clickButton(BIRTH_PROOF_LABEL, status);
    }

    public AdultEnrolmentPage indicateWhitelistedEnrolmentStatus(boolean status) {
        return clickButton(WHITELISTED_STATUS_LABEL, status);
    }

    public AdultEnrolmentPage enterLinkedEnrolmentID(String linkedID) {
        return enterText(LINKED_ENROLMENT_ID_LABEL, linkedID);
    }

    public AdultEnrolmentPage provideResidentContactInformation(String mobileNumber, String emailID) {
        return enterText(MOBILE_NUMBER_LABEL, mobileNumber)
                .then(enterText(EMAIL_ID_LABEL, emailID));
    }
}