package vn.demo.quanlyvanban.service.mapper;

import org.mapstruct.*;
import vn.demo.quanlyvanban.domain.TepDinhKem;
import vn.demo.quanlyvanban.domain.VanBan;
import vn.demo.quanlyvanban.service.dto.TepDinhKemDTO;
import vn.demo.quanlyvanban.service.dto.VanBanDTO;

/**
 * Mapper for the entity {@link TepDinhKem} and its DTO {@link TepDinhKemDTO}.
 */
@Mapper(componentModel = "spring")
public interface TepDinhKemMapper extends EntityMapper<TepDinhKemDTO, TepDinhKem> {
    @Mapping(target = "vanBan", source = "vanBan", qualifiedByName = "vanBanTrichYeu")
    TepDinhKemDTO toDto(TepDinhKem s);

    @Named("vanBanTrichYeu")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "trichYeu", source = "trichYeu")
    VanBanDTO toDtoVanBanTrichYeu(VanBan vanBan);
}
