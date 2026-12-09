package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@EqualsAndHashCode
public class Address {
    private int streetNo;
    private String street;
    private String city;
    private Province province;
    private String postalCode;

    public enum Province {
        AB, BC, MB, NB, NL, NS, ON, PE, QC, SK
    }

    /**
     * Returns true if the postal code has length of 6 and Is CDCDCD (C = character, D = digit)
     * else returns false.
     * @param postalCode the postalCode
     * @return true if postal code has length of 6 and is alternating between character and
     * digit else returns false
     */
    public static boolean isPostalCodeValid(String postalCode) {
        if (postalCode == null || postalCode.length() != 6) {
            return false;
        }

        int index = 0;
        for (char chars : postalCode.toCharArray()) {
            if (index % 2 == 0 && !Character.isLetter(chars)) {
                return false;
            }
            if (index % 2 == 1 && !Character.isDigit(chars)) {
                return false;
            }
            index++;
        }

        return true;
    }

    public Address(int streetNo, String street, String city, Province province, String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.streetNo = streetNo;
            this.street = street;
            this.province = province;
            this.city = city;
            this.postalCode = postalCode.toUpperCase();
        } else {
            this.streetNo = 0;
            this.street = null;
            this.province = null;
            this.city = null;
            this.postalCode = null;
        }
    }

    public void setPostalCode(String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.postalCode = postalCode.toUpperCase();
        }
    }
}
