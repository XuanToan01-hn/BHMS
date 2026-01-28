package converter;

import dto.request.role.RoleCreateRequest;
import dto.response.role.RoleResponse;
import entity.RoleEntity;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class RoleMapper {

    public static RoleResponse toResDTO(RoleEntity entity) {
        if (entity == null) return null;

        return RoleResponse.builder()
                .code(entity.getCode())
                .name(entity.getName())
                .build();
    }

    public static RoleEntity toEntity(RoleCreateRequest dto) {
        if (dto == null) return null;

        return RoleEntity.builder()
                .code(dto.getCode())
                .name(dto.getName())
                .build();
    }


}
