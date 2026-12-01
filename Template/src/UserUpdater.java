public class UserUpdater extends BaseEntityUpdater<User, UserDto> {
    public UserUpdater(ValidationRulesTable validationTable) {
        super(validationTable);
    }

    @Override
    protected User findEntity(Long id) {
        return new User(id, "Mykyta Kaliuzhnyi", "mykyta@gmail.com");
    }

    @Override
    protected UserDto beforeValidation(User entity, UserDto dto) {
        dto.email = null;
        return dto;
    }

    @Override
    protected boolean validate(UserDto dto) {
        return validationTable.validateFields("User", dto.toFieldMap());
    }

    @Override
    protected User save(User entity, UserDto dto) {
        if (dto.fullName != null) entity.setFullName(dto.fullName);
        return entity;
    }
}
