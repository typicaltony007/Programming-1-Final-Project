package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@EqualsAndHashCode
@Getter
@Setter
public class Address {
    private int streetNo;
    private String street;
    private String city;
    private Province province;
    private String postalCode;

    public enum Province {
        AB, BC, MB, NB, NL, NT,NS, NU, ON, QC, SK, YT
    }

    public Address(int streetNo, String street, String city, Province province, String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.streetNo = streetNo;
            this.street = street;
            this.city = city;
            this.province = province;
            this.postalCode = postalCode.toUpperCase();
        } else {
            this.streetNo = 0;
            this.street = null;
            this.city = null;
            this.province = null;
            this.postalCode = null;
        }
    }

    /**
     * Checks if the postal code is valid
     * It has to have 6 characters of which 3 are numbers and 3 are letters
     * They have to be in this specific order where C is a letter and D is a number
     * CDCDCD
     * @param postalCode The original postal code
     * @return Returns true if the postal code is valid, false otherwise
     */
    private static boolean isPostalCodeValid(String postalCode) {
        if (postalCode == null || postalCode.length() != 6) {
            return false;
        }

        int validCount = 0;

        for (int i = 0; i < postalCode.length(); i++) {
            if (i % 2 == 0 && Character.isLetter(postalCode.charAt(i))) {
                validCount++;
            } else if (i % 2 == 1 && Character.isDigit(postalCode.charAt(i))) {
                validCount++;
            }
        }

        return validCount == 6;
    }

}
