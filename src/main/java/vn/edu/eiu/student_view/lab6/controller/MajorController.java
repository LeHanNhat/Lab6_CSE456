package vn.edu.eiu.student_view.lab6.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import vn.edu.eiu.student_view.lab6.entity.Major;
import vn.edu.eiu.student_view.lab6.service.MajorService;

@Controller
@RequestMapping("/majors")
public class MajorController {

    @Autowired
    private MajorService majorService;

    @GetMapping
    public String listMajors(Model model) {
        model.addAttribute("majors", majorService.getAllMajors());
        return "majors/index"; // assumes templates/majors/list.html
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("major", new Major());
        return "majors/create"; // assumes templates/majors/form.html
    }

    @PostMapping("/save")
    public String saveMajor(@ModelAttribute Major major) {
        majorService.saveMajor(major);
        return "redirect:/majors";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("major", majorService.getMajorById(id));
        return "majors/create";
    }

    @GetMapping("/delete/{id}")
    public String deleteMajor(@PathVariable Long id) {
        majorService.deleteMajor(id);
        return "redirect:/majors";
    }
}