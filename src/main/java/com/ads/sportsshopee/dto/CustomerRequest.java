
package com.ads.sportsshopee.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerRequest {
    private String name;
    private String email;
    private String contactNo;
    private LocalDate dob;
    private AddressRequest address;
    private Long userId;
}
