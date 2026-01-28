package service;

import dto.request.role.RoleCreateRequest;
import dto.response.role.RoleResponse;

import javax.management.relation.Role;
import java.util.List;

public interface RoleService {
    List<Role> getAllRoles();
    RoleResponse getRoleById(int id);
    RoleResponse createRole(RoleCreateRequest request);
}
