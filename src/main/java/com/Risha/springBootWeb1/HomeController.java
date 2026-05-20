package com.Risha.springBootWeb1;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {
    @RequestMapping("/")
    public String home(){
        System.out.println("home method called");
        //return "index.jsp";  //It will download to html content or jsp content bcoz
        // Spring boot does not support jsp page. so we have to convert jsp into servlet
        return "index";
    }

    @RequestMapping("add")
    /*
    public String add(HttpServletRequest req, HttpSession session){
        int num1= Integer.parseInt(req.getParameter("num1"));
        int num2= Integer.parseInt(req.getParameter("num2"));
        int result=num1+num2;
        //Display Data on Result page
        session.setAttribute("result", result);

        //System.out.println("in add");
        return "result.jsp";
    }
     */
    //Another way
    /*
    public String add(@RequestParam("num1") int num1, @RequestParam("num2") int num2, HttpSession session){
        int result=num1+num2;
        //Display Data on Result page
        session.setAttribute("result", result);

        //System.out.println("in add");
        return "result.jsp";
    }
     */
    /*
    public String add(@RequestParam("num1") int num1, @RequestParam("num2") int num2, Model model){
        int result=num1+num2;
        model.addAttribute("result", result);
        //System.out.println("in add");
        //return "result.jsp";
        return "result"; // view name
        //What if we add view name in the object itself
    }
     */
    public ModelAndView add(@RequestParam("num1") int num1, @RequestParam("num2") int num2, ModelAndView mv){
        int result=num1+num2;
        mv.addObject("result", result);
        mv.setViewName("result");
        //System.out.println("in add");
        //return "result.jsp";
        return mv;
    }
}
