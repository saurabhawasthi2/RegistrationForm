package com.Registration.Controller;

import com.Registration.Dao.UserDaoService;
import com.Registration.Entity.User;
import com.Registration.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class LogInController {

    @Autowired
    private UserService userService;

    @GetMapping("/index")
    public String HomeData(){
        return "index";
    }

    @GetMapping("/login")
    public String showform(){

        return "login";
    }

    @PostMapping("/register")
    public String FormHandler(@ModelAttribute User user, Model model){
        System.out.println("Controller hit hua");
        if(user.getEmail().isBlank()){
            return "redirect:/login";
        }
        System.out.print(user);
        this.userService.Adduser(user);
        model.addAttribute("name",user);


        return "success";
    }


}
