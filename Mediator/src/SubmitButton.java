public class SubmitButton extends FormComponent {
    public SubmitButton(OrderFormMediator mediator) {
        super(mediator);
    }

    public void click() {
        mediator.notify(this, "submit");
    }
}
