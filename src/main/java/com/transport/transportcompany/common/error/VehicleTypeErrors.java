package com.transport.transportcompany.common.error;

import com.transport.transportcompany.common.Error;

public final class VehicleTypeErrors {
    private VehicleTypeErrors(){}

    public static final Error NOT_FOUND = Error.notFound(
            "VehicleTypeNotFound",
            "Vehicle type was not found."
        );
}
