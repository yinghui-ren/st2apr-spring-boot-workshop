package st2apr.workshop.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import st2apr.workshop.exception.ProgrammerNotFoundException;
import st2apr.workshop.model.Programmer;
import st2apr.workshop.repository.ProgrammerRepository;

@Service
public class ProgrammerService {
    private final ProgrammerRepository programmerRepository;

    public ProgrammerService(ProgrammerRepository programmerRepository) {
        this.programmerRepository = programmerRepository;
    }

    public List<Programmer> getAllProgrammers() {

        return programmerRepository.findAll();
    }
    public Programmer getOneProgrammer(Long id) {
        return findProgrammer(id);
    }

    public void deleteProgrammer(Long id) {
        programmerRepository.delete(findProgrammer(id));
    }

    public Programmer addProgrammer(Programmer programmer) {
        programmer.setId(null);
        return programmerRepository.save(programmer);
    }

    @Transactional
    public Programmer updateProgrammer(Long id, Programmer updatedProgrammer) {
        Programmer programmer = findProgrammer(id);
        programmer.setLastName(updatedProgrammer.getLastName());
        programmer.setFirstName(updatedProgrammer.getFirstName());
        programmer.setAddress(updatedProgrammer.getAddress());
        programmer.setExpertiseLanguage(updatedProgrammer.getExpertiseLanguage());
        programmer.setFavoriteBook(updatedProgrammer.getFavoriteBook());
        programmer.setSalary(updatedProgrammer.getSalary());
        return programmerRepository.save(programmer);
    }

    private Programmer findProgrammer(Long id) {
        return programmerRepository.findById(id)
                .orElseThrow(() -> new ProgrammerNotFoundException(id));
    }
}
