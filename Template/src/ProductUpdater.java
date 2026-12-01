public class ProductUpdater extends BaseEntityUpdater<Product, ProductDto> {
    private final MessengerService messengerService;

    public ProductUpdater(ValidationRulesTable validationTable, MessengerService messengerService) {
        super(validationTable);
        this.messengerService = messengerService;
    }

    @Override
    protected Product findEntity(Long id) {
        return new Product(id, "IPhone 15", 1200.0);
    }

    @Override
    protected boolean validate(ProductDto dto) {
        return validationTable.validateFields("Product", dto.toFieldMap());
    }

    @Override
    protected Product save(Product entity, ProductDto dto) {
        if (dto.name != null) entity.setName(dto.name);
        if (dto.price != null) entity.setPrice(dto.price);
        return entity;
    }

    @Override
    protected void onValidationFailure(Long id, ProductDto dto) {
        messengerService.notifyAdmin("Product ID=" + id + " didn't pass the validation.");
    }
}