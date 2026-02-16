
package com.ads.sportsshopee.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddressResponse {
    private Long id;
    private String doorNo;
    private String street;
    private String city;
    private Integer pincode;
}
