package com.transport.transportcompany.serviceContracts.crud;

import com.transport.transportcompany.common.Result;

public interface GetByIdOperation<Response, ID> {
    public Result<Response> getById(ID id);
}
