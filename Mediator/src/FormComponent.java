public abstract class FormComponent {
    protected OrderFormMediator mediator;
    protected boolean enabled = true;
    protected boolean visible = true;
    protected boolean required = false;

    public FormComponent(OrderFormMediator mediator) {
        this.mediator = mediator;
    }

    public void setMediator(OrderFormMediator mediator) {
        this.mediator = mediator;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public void setRequired(boolean required) {
        this.required = required;
    }

    public boolean isEnabled() { return enabled; }
    public boolean isVisible() { return visible; }
    public boolean isRequired() { return required; }
}
