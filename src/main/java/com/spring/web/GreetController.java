package com.spring.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class GreetController {

    @RequestMapping("/greet")
    public ModelAndView showView(){
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("result"); //Logical view name
        modelAndView.addObject("result","GeeksForGeeks, Welcome you to Spring!");
        return modelAndView;
    }

}
