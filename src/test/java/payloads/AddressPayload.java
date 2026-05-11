package payloads;

import pojo.AddressPojo;

public class AddressPayload {

    public static AddressPojo addAddressPayload() {

        AddressPojo address =
        new AddressPojo();

        address.setAddressId(0);

        address.setBuildingInfo("12A");

        address.setCity("Chennai");

        address.setCountry("India");

        address.setLandmark("Near Bus Stop");

        address.setName("Harish");

        address.setPhone("9876543210");

        address.setPincode("600001");

        address.setState("Tamil Nadu");

        address.setStreetInfo("Anna Nagar");

        address.setType("HOME");

        return address;
    }
}