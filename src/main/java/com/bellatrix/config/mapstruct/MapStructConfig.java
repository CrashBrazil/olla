package com.bellatrix.config.mapstruct;


import com.bellatrix.resourceserver.entity.User;
import com.bellatrix.resourceserver.entity.dto.UserDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@Mapper(componentModel = "spring")
public abstract class MapStructConfig {
    public static final MapStructConfig INSTACE = Mappers.getMapper(MapStructConfig.class);

    public abstract User userDtoToUser(UserDto userDto);
}
