package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.example.util.Util;

@ToString
@EqualsAndHashCode
@Getter
public class Department {
    private String departmentId;
    @Setter
    private String departmentName;

    private static int nextId = 1;

    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentId = String.format("D%02d",nextId++);
            this.departmentName = Util.toTitleCase(departmentName);
        } else {
            this.departmentId = null;
            this.departmentName = null;
        }
    }

    /**
     * Checks if the department name is valid or not
     * The department name should only contain letters or space
     * @param departmentName The original department name
     * @return Returns true if the department name only has letters or space, false otherwise
     */
    private static boolean isDepartmentNameValid(String departmentName) {
        char[] chars = departmentName.toCharArray();

        for (char c : chars) {
            if (!Character.isSpaceChar(c) && !Character.isLetter(c)) {
                return false;
            }
        }

        return true;
    }
}
