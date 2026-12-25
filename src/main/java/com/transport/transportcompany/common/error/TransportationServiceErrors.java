package com.transport.transportcompany.common.error;

import com.transport.transportcompany.common.Error;

public final class TransportationServiceErrors {

    private TransportationServiceErrors() {}

    public static final Error NOT_FOUND = Error.notFound(
            "TransportationServiceNotFound",
            "Transportation service was not found."
    );


    public static final Error EMPLOYEE_INSUFFICIENT_QUALIFICATIONS =
            Error.conflict(
                    "EmployeeInsufficientQualifications",
                    "The employee does not meet the qualification "
                            + "requirements of the transportation service."
            );
}
