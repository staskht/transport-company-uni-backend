package com.transport.transportcompany.common.error;

import com.transport.transportcompany.common.Error;

public final class EmployeeErrors {
    private EmployeeErrors() {}

    public static final Error NOT_FOUND = Error.notFound(
            "EmployeeNotFound",
            "Employee was not found."
    );

    public static final Error EMPLOYEE_ALREADY_ASSIGNED = Error.conflict(
                "EmployeeAlreadyAssigned",
                "The employee is already assigned to a vehicle."
    );

    public static Error EMPLOYEE_INSUFFICIENT_QUALIFICATIONS(String message){
        return Error.conflict(
                "EmployeeInsufficientQualifications",
                message
        );
    }

}
