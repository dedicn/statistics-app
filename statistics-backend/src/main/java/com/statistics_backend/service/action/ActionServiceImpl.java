package com.statistics_backend.service.action;

import com.statistics_backend.model.Action;
import com.statistics_backend.repository.ActionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ActionServiceImpl implements ActionService {

    private final ActionRepository actionRepository;

    @Autowired
    public ActionServiceImpl(ActionRepository actionRepository) {
        this.actionRepository = actionRepository;
    }

    @Override
    public Action save(Action action) {
        return actionRepository.save(action);
    }

    @Override
    public void delete(String actionId) {
        if (!actionRepository.existsById(actionId)) {
            throw new IllegalArgumentException("Action with id " + actionId + " does not exist");
        }
        actionRepository.deleteById(actionId);
    }
}
