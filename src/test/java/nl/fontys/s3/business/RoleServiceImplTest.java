package nl.fontys.s3.business;



import nl.fontys.s3.business.Impl.RoleServiceImpl;
import nl.fontys.s3.persistence.Interfaces.RoleRepository;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class RoleServiceImplTest {
    RoleRepository roleRepository = mock(RoleRepository.class);
    RoleServiceImpl roleServiceImpl = new RoleServiceImpl(roleRepository);


    @Test
    public void delete_DeleteRoleSuccessfully()
    {
        //arrange
        Long validUserId = 1L;

        //act
        roleServiceImpl.deleteRolesByUserId(validUserId);

        //assert
        verify(roleRepository).deleteByUserId(validUserId);
    }
}
