import java.time.LocalDate;

public class DatePicker extends FormComponent {
    private LocalDate selectedDate;

    public DatePicker(OrderFormMediator mediator) {
        super(mediator);
    }

    public void selectDate(LocalDate date) {
        this.selectedDate = date;
        mediator.notify(this, "dateSelected");
    }

    public LocalDate getSelectedDate() {
        return selectedDate;
    }
}
