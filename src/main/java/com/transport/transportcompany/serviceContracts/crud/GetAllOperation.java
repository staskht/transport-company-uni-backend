package com.transport.transportcompany.serviceContracts.crud;

import com.transport.transportcompany.common.Result;

import java.util.List;

public interface GetAllOperation<Response> {
    Result<List<Response>> getAll();
}
