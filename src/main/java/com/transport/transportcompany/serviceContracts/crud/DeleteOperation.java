package com.transport.transportcompany.serviceContracts.crud;

import com.transport.transportcompany.common.Result;

public interface DeleteOperation<ID> {
    Result<Void> delete(ID id);
}
