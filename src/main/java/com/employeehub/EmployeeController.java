package com.employeehub;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.web.csrf.CsrfToken;
import java.util.List;
@RestController
@RequestMapping("/api")
public class EmployeeController {
 private final EmployeeRepository repo;
 public EmployeeController(EmployeeRepository repo){this.repo=repo;}
 public record Input(@NotBlank @Size(max=100) String name,@NotBlank @Email @Size(max=254) String email,@NotBlank @Size(max=100) String department,@NotBlank @Size(max=100) String title){}
 @GetMapping("/csrf") public CsrfToken csrf(CsrfToken token){return token;}
 @GetMapping("/employees") public List<Employee> list(){return repo.findAll();}
 @PostMapping("/employees") @ResponseStatus(HttpStatus.CREATED)
 public Employee create(@Valid @RequestBody Input input){return save(new Employee(),input);}
 @PutMapping("/employees/{id}") public Employee update(@PathVariable Long id,@Valid @RequestBody Input input){return save(find(id),input);}
 @DeleteMapping("/employees/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
 public void delete(@PathVariable Long id){repo.delete(find(id));}
 private Employee find(Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Employee not found"));}
 private Employee save(Employee e,Input i){
 e.name=i.name().trim();e.email=i.email().trim().toLowerCase(java.util.Locale.ROOT);e.department=i.department().trim();e.title=i.title().trim();
 try{return repo.saveAndFlush(e);}catch(DataIntegrityViolationException ex){throw new ResponseStatusException(HttpStatus.CONFLICT,"Employee email already exists");}
 }
}