package service.impl;

import converter.RoleMapper;
import dto.request.role.RoleCreateRequest;
import dto.response.role.RoleResponse;
import entity.RoleEntity;
import lombok.RequiredArgsConstructor;
import repository.RoleRepository;
import service.RoleService;

import javax.management.relation.Role;
import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor

public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    @Override
    public List<Role> getAllRoles() {

        return roleRepository.findAll();
    }

    @Override
    public RoleResponse getRoleById(int id) {
        return null;
    }

    @Override
    public RoleResponse createRole(RoleCreateRequest request) {
        RoleEntity r = new RoleEntity();
        r.setName(request.getName());
        r.setCode(request.getCode());
        return RoleMapper.toResDTO(r);
    }
}
