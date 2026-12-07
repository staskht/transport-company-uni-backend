package com.transport.transportcompany.serviceContracts.crud;

import com.transport.transportcompany.common.Result;

public interface UpdateOperation<Response, ID, Request> {
    Result<Response> update(ID id, Request request);
}
