package st2apr.workshop.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import st2apr.workshop.model.Programmer;
import st2apr.workshop.service.ProgrammerService;

@RestController
public class ProgrammerController {
    private final ProgrammerService programmerService;

    public ProgrammerController(ProgrammerService programmerService) {

        this.programmerService = programmerService;
    }

    @GetMapping("/programmers")
    public List<Programmer> getProgrammers() {

        return programmerService.getAllProgrammers();
    }

    @GetMapping("/programmers/{id}")
    public Programmer getOneProgrammer(@PathVariable Long id) {
        return programmerService.getOneProgrammer(id);
    }

    @DeleteMapping("/programmers/{id}")
    public void deleteProgrammer(@PathVariable Long id) {
        programmerService.deleteProgrammer(id);
    }

    @PostMapping("/programmers")
    public Programmer addProgrammer(@RequestBody Programmer programmer) {
        return programmerService.addProgrammer(programmer);
    }

    @PutMapping("/programmers/{id}")
    public Programmer updateProgrammer(@PathVariable Long id, @RequestBody Programmer programmer) {
        return programmerService.updateProgrammer(id, programmer);
    }

}
