package ma.xproce.examenapp.service;

import ma.xproce.examenapp.dao.entities.Action;
import ma.xproce.examenapp.dao.entities.Don;
import java.util.List;

public interface IActionService {
    void enregistrerAction(Action action);
    List<Don> consulterDons(Long actionId);
    Action getActionById(Long actionId);
    List<Action> getAllActions();
    void supprimerAction(Long actionId);
    void enregistrerDon(Long actionId, Don don);
    void supprimerDon(Long donId);
}
