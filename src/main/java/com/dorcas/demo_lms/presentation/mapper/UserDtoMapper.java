package com.dorcas.demo_lms.presentation.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.dorcas.demo_lms.domain.model.User;
import com.dorcas.demo_lms.presentation.dto.UserCreateRequest;
import com.dorcas.demo_lms.presentation.dto.UserResponse;
import com.dorcas.demo_lms.presentation.dto.UserUpdateRequest;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserDtoMapper {

    @Mapping(target = "id", ignore = true)
    User toDomain(UserCreateRequest request);

    @Mapping(target = "id", ignore = true)
    User toDomain(UserUpdateRequest request);

    UserResponse toResponse(User domain);
}
