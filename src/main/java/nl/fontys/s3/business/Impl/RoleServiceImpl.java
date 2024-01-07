package nl.fontys.s3.business.Impl;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import nl.fontys.s3.business.Interfaces.RoleService;
import nl.fontys.s3.persistence.Interfaces.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleRepository roleRepository;

    @Override
    @Transactional
    public void deleteRolesByUserId(Long userId) {
        roleRepository.deleteByUserId(userId);
    }
}
