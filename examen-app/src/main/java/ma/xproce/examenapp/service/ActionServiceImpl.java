package ma.xproce.examenapp.service;

import ma.xproce.examenapp.dao.entities.Action;
import ma.xproce.examenapp.dao.entities.Don;
import ma.xproce.examenapp.dao.repositories.ActionRepository;
import ma.xproce.examenapp.dao.repositories.DonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ActionServiceImpl implements IActionService {
    @Autowired
    private ActionRepository actionRepository;
    @Autowired
    private DonRepository donRepository;

    @Override
    public void enregistrerAction(Action action) {
        actionRepository.save(action);
    }

    @Override
    public List<Don> consulterDons(Long actionId) {
        Action action = actionRepository.findById(actionId).orElse(null);
        if (action == null) {
            return new ArrayList<>();
        }
        return new ArrayList<>(action.getDons());
    }

    @Override
    public Action getActionById(Long actionId) {
        return actionRepository.findById(actionId).orElse(null);
    }

    @Override
    public List<Action> getAllActions() {
        return actionRepository.findAll();
    }

    @Override
    public void supprimerAction(Long actionId) {
        actionRepository.deleteById(actionId);
    }

    @Override
    public void enregistrerDon(Long actionId, Don don) {
        Action action = actionRepository.findById(actionId).orElse(null);
        if (action != null) {
            don.setAction(action);
            donRepository.save(don);
        }
    }

    @Override
    public void supprimerDon(Long donId) {
        donRepository.deleteById(donId);
    }
}
