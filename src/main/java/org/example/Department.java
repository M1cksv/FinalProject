package org.example;
import util.Util;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@ToString
@EqualsAndHashCode
@Getter
public class Department {
    private static int nextId = 1;
    private String departmentId;
    private String departmentName;

    /**
     * Checks whether the department name is valid (must have characters or spaces only)
     * @param departmentName the department name
     * @return true if the department name only has characters or spaces, else false
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null || departmentName.isBlank()) {
            return false;
        }

        for (char chars : departmentName.toCharArray()){
            if (!Character.isLetter(chars) && chars != ' ') {
                return false;
            }
        }

        return true;
    }

    public void setDepartmentName(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = Util.toTitleCase(departmentName);
        }
    }

    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = Util.toTitleCase(departmentName);
            this.departmentId = String.format("D%02d", nextId++);
        } else {
            this.departmentName = null;
            this.departmentId = null;
        }
    }
}
