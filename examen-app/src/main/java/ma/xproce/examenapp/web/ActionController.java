package ma.xproce.examenapp.web;

import ma.xproce.examenapp.dao.entities.Action;
import ma.xproce.examenapp.dao.entities.Don;
import ma.xproce.examenapp.service.IActionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@Controller
public class ActionController {
    @Autowired
    private IActionService actionService;

    @GetMapping("/")
    public String home() {
        return "redirect:/actions";
    }

    @GetMapping("/actions")
    public String listeActions(Model model) {
        List<Action> actions = actionService.getAllActions();
        model.addAttribute("actions", actions);
        return "actions";
    }

    @GetMapping("/actions/new")
    public String nouvelleActionForm(Model model) {
        model.addAttribute("action", new Action());
        return "actionForm";
    }

    @PostMapping("/actions/save")
    public String enregistrerAction(@ModelAttribute Action action) {
        actionService.enregistrerAction(action);
        return "redirect:/actions";
    }

    @GetMapping("/actions/edit")
    public String editAction(@RequestParam Long id, Model model) {
        Action action = actionService.getActionById(id);
        model.addAttribute("action", action);
        return "actionForm";
    }

    @GetMapping("/actions/delete")
    public String deleteAction(@RequestParam Long id) {
        actionService.supprimerAction(id);
        return "redirect:/actions";
    }

    @GetMapping("/consulterDons")
    public String consulterDons(@RequestParam Long actionId, Model model) {
        Action action = actionService.getActionById(actionId);
        List<Don> dons = actionService.consulterDons(actionId);
        double montantTotal = 0;
        for (Don don : dons) {
            if (don.getMontant() != null) {
                montantTotal = montantTotal + don.getMontant();
            }
        }
        model.addAttribute("action", action);
        model.addAttribute("dons", dons);
        model.addAttribute("montantTotal", montantTotal);
        return "donsAction";
    }

    @GetMapping("/dons/new")
    public String nouveauDonForm(@RequestParam Long actionId, Model model) {
        Action action = actionService.getActionById(actionId);
        model.addAttribute("action", action);
        model.addAttribute("don", new Don());
        return "donForm";
    }

    @PostMapping("/dons/save")
    public String enregistrerDon(@RequestParam Long actionId, @ModelAttribute Don don) {
        actionService.enregistrerDon(actionId, don);
        return "redirect:/consulterDons?actionId=" + actionId;
    }

    @GetMapping("/dons/delete")
    public String deleteDon(@RequestParam Long id, @RequestParam Long actionId) {
        actionService.supprimerDon(id);
        return "redirect:/consulterDons?actionId=" + actionId;
    }
}
