package vn.demo.quanlyvanban.service.mapper;

import org.mapstruct.*;
import vn.demo.quanlyvanban.domain.User;
import vn.demo.quanlyvanban.domain.VanBan;
import vn.demo.quanlyvanban.service.dto.UserDTO;
import vn.demo.quanlyvanban.service.dto.VanBanDTO;

/**
 * Mapper for the entity {@link VanBan} and its DTO {@link VanBanDTO}.
 */
@Mapper(componentModel = "spring")
public interface VanBanMapper extends EntityMapper<VanBanDTO, VanBan> {
    @Mapping(target = "nguoiTao", source = "nguoiTao", qualifiedByName = "userLogin")
    @Mapping(target = "nguoiPhuTrach", source = "nguoiPhuTrach", qualifiedByName = "userLogin")
    @Mapping(target = "vanBanDenDuocTraLoi", source = "vanBanDenDuocTraLoi", qualifiedByName = "vanBanTrichYeu")
    VanBanDTO toDto(VanBan s);

    @Named("userLogin")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "login", source = "login")
    UserDTO toDtoUserLogin(User user);

    @Named("vanBanTrichYeu")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "trichYeu", source = "trichYeu")
    VanBanDTO toDtoVanBanTrichYeu(VanBan vanBan);
}
