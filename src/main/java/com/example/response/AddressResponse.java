package com.example.response;

import com.example.entity.Address;
import com.example.entity.Student;
import lombok.Data;

@Data
public class AddressResponse {

    private long id;

    private String street;

    private String city;

    private String studentFN;
    private String studentLN;
    private String studentEmail;

    public AddressResponse(Address address) {
        this.id = address.getId();
        this.street = address.getStreet();
        this.city = address.getCity();
        this.studentFN = address.getStudent().getFirstName();
        this.studentLN = address.getStudent().getLastName();
        this.studentEmail = address.getStudent().getEmail();

    }
}
