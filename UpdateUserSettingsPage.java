import org.assertj.swing.fixture.AbstractContainerFixture;
import org.assertj.swing.fixture.JButtonFixture;
import org.assertj.swing.fixture.JComboBoxFixture;
import org.assertj.swing.fixture.JTextFieldFixture;

public class ProductOrderPage {

    private final AbstractContainerFixture<javax.swing.JPanel> panel;

    private static final String FIRST_NAME_FIELD = "First Name:";
    private static final String LAST_NAME_FIELD = "Last Name:";
    private static final String ADDRESS_FIELD = "Address:";
    private static final String CITY_FIELD = "City:";
    private static final String STATE_FIELD = "State:";
    private static final String ZIP_CODE_FIELD = "Zip Code:";
    private static final String ORDER_DATE_COMBO = "Order Date:";
    private static final String SHIPPING_METHOD_COMBO = "Shipping Method:";
    private static final String CC_PAYMENT = "Credit Card";
    private static final String PAYPAL_PAYMENT = "PayPal";
    private static final String BANK_TRANSFER_PAYMENT = "Bank Transfer";
    private static final String ADD_ITEM_BTN = "Add Item";
    private static final String REMOVE_ITEM_BTN = "Remove Item";
    private static final String SUBMIT_ORDER_BTN = "Submit Order";
    private static final String CANCEL_BTN = "Cancel";

    public ProductOrderPage(AbstractContainerFixture<javax.swing.JPanel> panel) {
        this.panel = panel;
    }

    public ProductOrderPage enterCustomerPersonalDetails(String firstName, String lastName) {
        panel.textBox(FIRST_NAME_FIELD).enterText(firstName);
        panel.textBox(LAST_NAME_FIELD).enterText(lastName);
        return this;
    }

    public ProductOrderPage enterShippingAddress(String address, String city, String state, String zipCode) {
        panel.textBox(ADDRESS_FIELD).enterText(address);
        panel.textBox(CITY_FIELD).enterText(city);
        panel.textBox(STATE_FIELD).enterText(state);
        panel.textBox(ZIP_CODE_FIELD).enterText(zipCode);
        return this;
    }

    public ProductOrderPage setOrderLogistics(String date, String shippingMethod) {
        panel.comboBox(ORDER_DATE_COMBO).selectItem(date);
        panel.comboBox(SHIPPING_METHOD_COMBO).selectItem(shippingMethod);
        return this;
    }

    public ProductOrderPage selectPaymentMethod(String paymentMethod) {
        panel.radioButton(paymentMethod).select();
        return this;
    }

    public ProductOrderPage addItem() {
        panel.button(ADD_ITEM_BTN).click();
        return this;
    }

    public ProductOrderPage removeItem() {
        panel.button(REMOVE_ITEM_BTN).click();
        return this;
    }

    public void submitOrder() {
        panel.button(SUBMIT_ORDER_BTN).click();
    }

    public void cancelOrder() {
        panel.button(CANCEL_BTN).click();
    }

    public void clickMenu(String menuName) {
        panel.menu(menuName).click();
    }
}