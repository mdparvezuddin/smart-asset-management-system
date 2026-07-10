package com.example.demo.webcontroller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Employee;
import com.example.demo.service.DepartmentService;
import com.example.demo.service.EmployeeService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/ui/employees")
public class WebEmployeeController {

    private final EmployeeService employeeService;
    private final DepartmentService departmentService;

    public WebEmployeeController(EmployeeService employeeService,
                                 DepartmentService departmentService) {
        this.employeeService = employeeService;
        this.departmentService = departmentService;
    }

    @GetMapping
    public String listEmployees(Model model) {
        model.addAttribute("employees", employeeService.getAllEmployees());
        return "employee/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "employee/add";
    }

    @PostMapping("/add")
    public String addEmployee(
            @RequestParam Long departmentId,
            @Valid @ModelAttribute("employee") Employee employee,
            BindingResult result,
            Model model) {

        model.addAttribute("departments", departmentService.getAllDepartments());

        if (result.hasErrors()) {
            return "employee/add";
        }

        try {
            employeeService.createEmployee(employee, departmentId);
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "employee/add";
        }

        return "redirect:/ui/employees";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {

        Employee employee = employeeService.getEmployeeById(id);

        model.addAttribute("employee", employee);
        model.addAttribute("departments", departmentService.getAllDepartments());

        return "employee/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateEmployee(
            @PathVariable Long id,
            @RequestParam Long departmentId,
            @Valid @ModelAttribute("employee") Employee employee,
            BindingResult result,
            Model model) {

        model.addAttribute("departments", departmentService.getAllDepartments());

        if (result.hasErrors()) {
            return "employee/edit";
        }

        try {
            employeeService.updateEmployee(id, employee, departmentId);
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "employee/edit";
        }

        return "redirect:/ui/employees";
    }

    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id, Model model) {

        try {
            employeeService.deleteEmployee(id);
        } catch (Exception e) {
            model.addAttribute("employees", employeeService.getAllEmployees());
            model.addAttribute("errorMessage", "Cannot delete this employee because assignment or damage records are linked to it.");
            return "employee/list";
        }

        return "redirect:/ui/employees";
    }
}