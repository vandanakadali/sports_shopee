
package com.ads.sportsshopee.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerResponse {
    private Long id;
    private String name;
    private String email;
    private String contactNo;
    private AddressResponse address;
    private Long userId;
}
