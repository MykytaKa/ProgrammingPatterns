public abstract class BaseEntityUpdater<T, D> {
    protected final ValidationRulesTable validationTable;

    public BaseEntityUpdater(ValidationRulesTable validationTable) {
        this.validationTable = validationTable;
    }

    public final ApiResponse update(Long id, D incomingDto) {
        T entity = findEntity(id);
        if (entity == null) {
            return buildErrorResponse(404, "Not Found");
        }

        D preparedDto = beforeValidation(entity, incomingDto);

        if (!validate(preparedDto)) {
            onValidationFailure(id, preparedDto);
            return buildErrorResponse(400, "Validation Failed");
        }

        T savedEntity = save(entity, preparedDto);
        ApiResponse response = buildSuccessResponse(200, "OK");
        customizeResponse(response, savedEntity);

        return response;
    }

    protected abstract T findEntity(Long id);
    protected abstract boolean validate(D dto);
    protected abstract T save(T entity, D dto);

    protected ApiResponse buildSuccessResponse(int code, String status) {
        return new ApiResponse(code, status);
    }

    protected ApiResponse buildErrorResponse(int code, String status) {
        return new ApiResponse(code, status);
    }

    protected D beforeValidation(T entity, D dto) {
        return dto;
    }

    protected void onValidationFailure(Long id, D dto) { }

    protected void customizeResponse(ApiResponse response, T entity) { }
}