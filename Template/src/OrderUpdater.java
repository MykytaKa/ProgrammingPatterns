public class OrderUpdater extends BaseEntityUpdater<Order, OrderDto> {
    private final JsonConverter jsonConverter;

    public OrderUpdater(ValidationRulesTable validationTable, JsonConverter jsonConverter) {
        super(validationTable);
        this.jsonConverter = jsonConverter;
    }

    @Override
    protected Order findEntity(Long id) {
        return new Order(id, "NEW", 1500.0);
    }

    @Override
    protected boolean validate(OrderDto dto) {
        return validationTable.validateFields("Order", dto.toFieldMap());
    }

    @Override
    protected Order save(Order entity, OrderDto dto) {
        if (dto.status != null) entity.setStatus(dto.status);
        return entity;
    }

    @Override
    protected void customizeResponse(ApiResponse response, Order entity) {
        String json = jsonConverter.toJson(entity);
        response.setPayloadJson(json);
    }
}