package com.demoECommerce.Amazon.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.demoECommerce.Amazon.entity.Role;
import com.demoECommerce.Amazon.service.RoleService;

import lombok.Data;
import lombok.Getter;
@Controller
@RequestMapping("/Role")
@Data

public class RoleController {

    @Autowired
    private RoleService roleService;

    // Show Add Role Page
    @GetMapping("/addRole")
    public String showAddRolePage(Model model) {

        model.addAttribute("role", new Role());

        return "addRole";
    }

    // Save Role
    @PostMapping("/saveRole")
    public String saveRole(@ModelAttribute Role role) {

        roleService.saveRole(role);

        return "redirect:/Role/allRoles";
    }

    // Show All Roles
    @GetMapping("/allRoles")
    public String showAllRoles(Model model) {

        model.addAttribute("roles", roleService.getAllRoles());

        return "roles";
    }

}