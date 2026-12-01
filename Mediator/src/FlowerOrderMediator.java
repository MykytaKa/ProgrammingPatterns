import java.time.LocalDate;
import java.util.List;

public class FlowerOrderMediator implements OrderFormMediator {
    private CheckBox selfPickupCheckBox;
    private DatePicker deliveryDatePicker;
    private TimeSlotSelector deliveryTimeSelector;
    private TextField deliveryAddressField;
    private CheckBox otherRecipientCheckBox;
    private TextField recipientNameField;
    private TextField recipientPhoneField;
    private SubmitButton submitButton;

    // Реєстрація компонентів у посереднику
    public void registerComponents(
            CheckBox selfPickupCheckBox,
            DatePicker deliveryDatePicker,
            TimeSlotSelector deliveryTimeSelector,
            TextField deliveryAddressField,
            CheckBox otherRecipientCheckBox,
            TextField recipientNameField,
            TextField recipientPhoneField,
            SubmitButton submitButton) {
        this.selfPickupCheckBox = selfPickupCheckBox;
        this.deliveryDatePicker = deliveryDatePicker;
        this.deliveryTimeSelector = deliveryTimeSelector;
        this.deliveryAddressField = deliveryAddressField;
        this.otherRecipientCheckBox = otherRecipientCheckBox;
        this.recipientNameField = recipientNameField;
        this.recipientPhoneField = recipientPhoneField;
        this.submitButton = submitButton;
    }

    @Override
    public void notify(FormComponent sender, String event) {
        if (sender == deliveryDatePicker && "dateSelected".equals(event)) {
            handleDateChange(deliveryDatePicker.getSelectedDate());
        } else if (sender == otherRecipientCheckBox && "checkChanged".equals(event)) {
            handleOtherRecipientToggle(otherRecipientCheckBox.isChecked());
        } else if (sender == selfPickupCheckBox && "checkChanged".equals(event)) {
            handleSelfPickupToggle(selfPickupCheckBox.isChecked());
        } else if (sender == submitButton && "submit".equals(event)) {
            validateAndSubmit();
        }
    }

    private void handleDateChange(LocalDate date) {
        List<String> slots = fetchTimeSlotsForDate(date);
        deliveryTimeSelector.updateAvailableSlots(slots);
    }

    private List<String> fetchTimeSlotsForDate(LocalDate date) {
        return List.of("09:00 - 12:00", "12:00 - 15:00", "15:00 - 18:00");
    }

    private void handleOtherRecipientToggle(boolean isOtherRecipient) {
        recipientNameField.setVisible(isOtherRecipient);
        recipientNameField.setRequired(isOtherRecipient);

        recipientPhoneField.setVisible(isOtherRecipient);
        recipientPhoneField.setRequired(isOtherRecipient);
    }

    private void handleSelfPickupToggle(boolean isSelfPickup) {
        boolean isDeliveryActive = !isSelfPickup;

        deliveryDatePicker.setEnabled(isDeliveryActive);
        deliveryTimeSelector.setEnabled(isDeliveryActive);
        deliveryAddressField.setEnabled(isDeliveryActive);
        otherRecipientCheckBox.setEnabled(isDeliveryActive);

        if (isSelfPickup) {
            recipientNameField.setEnabled(false);
            recipientNameField.setRequired(false);
            recipientPhoneField.setEnabled(false);
            recipientPhoneField.setRequired(false);
        } else {
            boolean isOther = otherRecipientCheckBox.isChecked();
            recipientNameField.setEnabled(true);
            recipientNameField.setRequired(isOther);
            recipientPhoneField.setEnabled(true);
            recipientPhoneField.setRequired(isOther);
        }
    }

    private boolean validateAndSubmit() {
        return true;
    }
}