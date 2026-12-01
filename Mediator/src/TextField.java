public class TextField extends FormComponent {
    private String value;

    public TextField(OrderFormMediator mediator) {
        super(mediator);
    }

    public void setValue(String value) {
        this.value = value;
        mediator.notify(this, "textChanged");
    }

    public String getValue() {
        return value;
    }
}
