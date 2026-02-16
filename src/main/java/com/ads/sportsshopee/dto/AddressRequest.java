
package com.ads.sportsshopee.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddressRequest {
    private String doorNo;
    private String street;
    private String city;
    private Integer pincode;
}
