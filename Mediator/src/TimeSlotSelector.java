import java.util.List;

public class TimeSlotSelector extends FormComponent {
    private List<String> availableSlots;
    private String selectedSlot;

    public TimeSlotSelector(OrderFormMediator mediator) {
        super(mediator);
    }

    public void updateAvailableSlots(List<String> slots) {
        this.availableSlots = slots;
    }

    public void selectSlot(String slot) {
        this.selectedSlot = slot;
        mediator.notify(this, "slotSelected");
    }

    public List<String> getAvailableSlots() {
        return availableSlots;
    }
}