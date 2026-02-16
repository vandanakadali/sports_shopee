
package com.ads.sportsshopee.mapper;

import com.ads.sportsshopee.entity.*;
import com.ads.sportsshopee.dto.*;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    @Mapping(target = "address.doorNo", source = "address.doorNo")
    @Mapping(target = "address.street", source = "address.street")
    @Mapping(target = "address.city", source = "address.city")
    @Mapping(target = "address.pincode", source = "address.pincode")
    Customer toEntity(CustomerRequest req);

    @Mapping(target = "address.id", source = "address.id")
    CustomerResponse toDto(Customer customer);
}
