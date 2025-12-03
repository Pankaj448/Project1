package tech.codehunt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.ui.Model;

import tech.codehunt.model.BookingForm;
import tech.codehunt.model.ContactForm;
import tech.codehunt.model.ServiceForm;
import tech.codehunt.service.BookingFormService;
import tech.codehunt.service.ContactFormServiceImpl;
import tech.codehunt.service.ServiceFormService;

@Controller
public class MyController {
	
	private  ServiceFormService serviceFormService;
	@Autowired
	public void setServiceFormService(ServiceFormService serviceFormService) {
		this.serviceFormService = serviceFormService;
	}
	
	
	private ContactFormServiceImpl contactFormService;

	 @Autowired
	    public void setContactFormService1(ContactFormServiceImpl contactFormService) {
	        this.contactFormService = contactFormService;
	    }


	private BookingFormService bookingFormService;
	@Autowired
	public void setBookingFormService(BookingFormService bookingFormService) {
		this.bookingFormService = bookingFormService;
	}

     
	
	

	private ContactForm saveContactFormService;
	@Autowired
	public void setContactFormService(ContactFormServiceImpl contactFormService) {
		this.contactFormService = contactFormService;
	}
    

	@GetMapping(path = {"/", "home", "welcome", "index"})
    public String welcomeView(HttpServletRequest req, Model m) {
        m.addAttribute("mycurrentpage", req.getRequestURI());
        
        m.addAttribute("bookingForm",new BookingForm());
        return "index";
    }

    

	@GetMapping("about")
    public String aboutView(HttpServletRequest req, Model m) {
        m.addAttribute("mycurrentpage", req.getRequestURI());
        return "about";
    }

    @GetMapping("cars")
    public String carsView(HttpServletRequest req, Model m) {
        m.addAttribute("mycurrentpage", req.getRequestURI());
        return "cars";
    }

    @GetMapping("services")
    public String serviceView(HttpServletRequest req, Model m) {
        m.addAttribute("mycurrentpage", req.getRequestURI());
        
        // data collect 
        List<ServiceForm> allServices = serviceFormService.readAllServices();
        m.addAttribute("allservices",allServices);
        
        return "services";
    }

    @GetMapping("contacts")
    public String contactView(HttpServletRequest req, Model m) {
        m.addAttribute("mycurrentpage", req.getRequestURI());
        m.addAttribute("contactForm", new ContactForm());
        return "contacts";
    }
    @GetMapping("/login")
    public String adminLoginView() {
    	return "admin/adminlogin";
    }

    @PostMapping("contactform")
    public String contactForm(@Valid @ModelAttribute ContactForm contactForm,
                              BindingResult bindingResult,
                              Model m,RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            m.addAttribute("bindingResult", bindingResult);
            return "contacts";
        }
       ContactForm  saveContactFormService = contactFormService.saveContactFormService(contactForm);
       if(saveContactFormService!=null) {
    	      redirectAttributes.addFlashAttribute("message", "Message sent successfully");
       }
       else {
    	   redirectAttributes.addFlashAttribute("message", "Something went wrong");
       }
        return "redirect:/contacts";
    }
    
    @PostMapping("bookingform")
    public String bookingForm(@Valid @ModelAttribute BookingForm bookingform,
                              BindingResult bindingResult,
                              Model m,RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            m.addAttribute("bindingResult", bindingResult);
            return "index";
        }
       
        
        
        //DAO
        BookingForm saveBookingFormService = bookingFormService.saveBookingFormService(bookingform);        
        if(saveBookingFormService!=null) {
  	      redirectAttributes.addFlashAttribute("message", "Message sent successfully");
     }
     else {
  	   redirectAttributes.addFlashAttribute("message", "Something went wrong");
     }
        
        
        
        return "redirect:/index";
        
    }
}
