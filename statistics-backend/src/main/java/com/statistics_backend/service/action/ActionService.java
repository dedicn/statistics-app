package com.statistics_backend.service.action;

import com.statistics_backend.dto.ActionRequest;
import com.statistics_backend.model.Action;

public interface ActionService {

    Action save(Action actionRequest);

    void delete(String actionId);
}
