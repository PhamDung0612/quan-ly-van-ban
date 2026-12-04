package vn.demo.quanlyvanban.service.mapper;

import org.mapstruct.*;
import vn.demo.quanlyvanban.domain.LichSuXuLy;
import vn.demo.quanlyvanban.domain.User;
import vn.demo.quanlyvanban.domain.VanBan;
import vn.demo.quanlyvanban.service.dto.LichSuXuLyDTO;
import vn.demo.quanlyvanban.service.dto.UserDTO;
import vn.demo.quanlyvanban.service.dto.VanBanDTO;

/**
 * Mapper for the entity {@link LichSuXuLy} and its DTO {@link LichSuXuLyDTO}.
 */
@Mapper(componentModel = "spring")
public interface LichSuXuLyMapper extends EntityMapper<LichSuXuLyDTO, LichSuXuLy> {
    @Mapping(target = "vanBan", source = "vanBan", qualifiedByName = "vanBanTrichYeu")
    @Mapping(target = "nguoiThucHien", source = "nguoiThucHien", qualifiedByName = "userLogin")
    LichSuXuLyDTO toDto(LichSuXuLy s);

    @Named("vanBanTrichYeu")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "trichYeu", source = "trichYeu")
    VanBanDTO toDtoVanBanTrichYeu(VanBan vanBan);

    @Named("userLogin")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "login", source = "login")
    UserDTO toDtoUserLogin(User user);
}
