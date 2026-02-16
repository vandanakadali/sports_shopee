package com.ads.sportsshopee.mapper;

import com.ads.sportsshopee.dto.AddressRequest;
import com.ads.sportsshopee.dto.AddressResponse;
import com.ads.sportsshopee.dto.CustomerRequest;
import com.ads.sportsshopee.dto.CustomerResponse;
import com.ads.sportsshopee.entity.Address;
import com.ads.sportsshopee.entity.Customer;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-16T14:37:22+0530",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.18 (Microsoft)"
)
@Component
public class CustomerMapperImpl implements CustomerMapper {

    @Override
    public Customer toEntity(CustomerRequest req) {
        if ( req == null ) {
            return null;
        }

        Customer.CustomerBuilder customer = Customer.builder();

        customer.address( addressRequestToAddress( req.getAddress() ) );
        customer.name( req.getName() );
        customer.email( req.getEmail() );
        customer.contactNo( req.getContactNo() );
        customer.dob( req.getDob() );

        return customer.build();
    }

    @Override
    public CustomerResponse toDto(Customer customer) {
        if ( customer == null ) {
            return null;
        }

        CustomerResponse.CustomerResponseBuilder customerResponse = CustomerResponse.builder();

        customerResponse.address( addressToAddressResponse( customer.getAddress() ) );
        customerResponse.id( customer.getId() );
        customerResponse.name( customer.getName() );
        customerResponse.email( customer.getEmail() );
        customerResponse.contactNo( customer.getContactNo() );

        return customerResponse.build();
    }

    protected Address addressRequestToAddress(AddressRequest addressRequest) {
        if ( addressRequest == null ) {
            return null;
        }

        Address.AddressBuilder address = Address.builder();

        address.doorNo( addressRequest.getDoorNo() );
        address.street( addressRequest.getStreet() );
        address.city( addressRequest.getCity() );
        address.pincode( addressRequest.getPincode() );

        return address.build();
    }

    protected AddressResponse addressToAddressResponse(Address address) {
        if ( address == null ) {
            return null;
        }

        AddressResponse.AddressResponseBuilder addressResponse = AddressResponse.builder();

        addressResponse.id( address.getId() );
        addressResponse.doorNo( address.getDoorNo() );
        addressResponse.street( address.getStreet() );
        addressResponse.city( address.getCity() );
        addressResponse.pincode( address.getPincode() );

        return addressResponse.build();
    }
}
