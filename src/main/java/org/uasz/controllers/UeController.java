package org.uasz.controllers;

import org.springframework.boot.Banner;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.uasz.entities.Ue;
import org.uasz.enums.Departement;
import org.uasz.services.UeService;

@Controller
@RequestMapping("/ue")
public class UeController {

    private UeService ueService;

    public UeController(UeService ueService) {
        this.ueService = ueService;
    }

    @RequestMapping("/index")
    public String index(Model model){
        model.addAttribute("ues", ueService.getAll());
        return "ue-list";
    }

    @RequestMapping(value = "/detail")
    public String detail(Long id, Model model){
        Ue ue = ueService.getById(id);
        model.addAttribute("ue", ue);
        return "ue-detail";
    }

    @RequestMapping("/create")
    public String create(Model model){
        model.addAttribute("ue", new Ue());
        model.addAttribute("departements", Departement.values());
        return "ue-create";
    }

    @RequestMapping("/save")
    public String save(Ue ue){
        ueService.add(ue);
        return "redirect:/ue/index";
    }

    @RequestMapping("/edit")
    public String edit(Long id, Model model){
        Ue ue = ueService.getById(id);
        model.addAttribute("ue", ue);
        model.addAttribute("departements", Departement.values());
        return "ue-edit";
    }

    @RequestMapping("/update")
    public String update(Ue ue){
        ueService.update(ue.getId(), ue);
        return "redirect:/ue/index";
    }

    @RequestMapping("/delete")
    public String delete(Long id){
        ueService.delete(id);
        return "redirect:/ue/index";
    }


}
