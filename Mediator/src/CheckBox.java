public class CheckBox extends FormComponent {
    private boolean checked;

    public CheckBox(OrderFormMediator mediator) {
        super(mediator);
    }

    public void setChecked(boolean checked) {
        this.checked = checked;
        mediator.notify(this, "checkChanged");
    }

    public boolean isChecked() {
        return checked;
    }
}
