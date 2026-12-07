package com.transport.transportcompany.serviceContracts.crud;

import com.transport.transportcompany.common.Result;

public interface CreateOperation<Request, Response> {
    Result<Response> create(Request request);
}
