package com.transport.transportcompany.common.error;

import com.transport.transportcompany.common.Error;

public final class VehicleErrors {

    private VehicleErrors() {}

    public static final Error NOT_FOUND = Error.notFound(
            "VehicleNotFound",
            "Vehicle was not found."
    );

    public static final Error VEHICLE_ALREADY_ASSIGNED = Error.conflict(
            "VehicleAlreadyAssigned",
            "The vehicle has already been assigned."
    );

    public static final Error VEHICLE_HAS_NO_ASSIGNED_EMPLOYEE = Error.conflict(
            "VehicleHasNoAssignedEmployee",
            "The vehicle has no assigned employee."
    );

    public static final Error VEHICLE_INSUFFICIENT_QUALIFICATIONS =
            Error.conflict(
                    "VehicleInsufficientQualifications",
                    "The vehicle does not meet the qualification "
                            + "requirements of the transportation service."
            );

    public static final Error REGISTRATION_NUMBER_EXISTS =
            Error.conflict(
                    "RegistrationNumberAlreadyExists",
                    "Registration number already exists."
            );

    public static final Error VEHICLE_ASSIGNED_VEHICLE_TYPE =
            Error.conflict(
                    "VehicleAlreadyAssignedThatType",
                    "Vehicle is already that type."
            );
}
