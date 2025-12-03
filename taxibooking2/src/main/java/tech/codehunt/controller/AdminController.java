package tech.codehunt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.annotation.PostConstruct;
import tech.codehunt.model.ContactForm;
import tech.codehunt.model.ServiceForm;
import tech.codehunt.service.AdminCredentialsService;
import tech.codehunt.service.BookingFormService;
import tech.codehunt.service.ContactFormServiceImpl;
import tech.codehunt.service.ServiceFormService;

@Controller
@RequestMapping("admin")
public class AdminController {
	private  ServiceFormService serviceFormService;
	@Autowired
	public void setServiceFormService(ServiceFormService serviceFormService) {
		this.serviceFormService = serviceFormService;
	}

	private BookingFormService bookingFormService;
	
	@Autowired
	public void setBookingFormService(BookingFormService bookingFormService) {
		this.bookingFormService = bookingFormService;
	}

	private AdminCredentialsService adminCredentialsService;
	@Autowired
	public void setAdminCredentialsService(AdminCredentialsService adminCredentialsService) {
		this.adminCredentialsService = adminCredentialsService;
	}

	private ContactFormServiceImpl contactFormService;
	 @Autowired
	    public void setContactFormService(ContactFormServiceImpl contactFormService) {
	        this.contactFormService = contactFormService;
	    }

	@GetMapping("dashboard")
	public String adminDashboeard() {
		return "admin/dashboard";
	}
    @GetMapping("readAllContacts")
   	public String readAllContacts(Model model) {
    	model.addAttribute("allcontacts", contactFormService.readAllContactService());
     
    	
   		return "admin/readallcontacts";
   	}
    @GetMapping("deleteContact/{id}")
   	public String deleteContact( @PathVariable int id ,RedirectAttributes redirectAttributes) {
    	  contactFormService.deleteContactService(id);
    	  redirectAttributes.addFlashAttribute("message", "CONTACT DELETED SUCCESSSFULLY");
      return "redirect:/admin/readAllContacts";
   	}
    
    @GetMapping("changeCredentials")
   	public String changeCredentialsView( ) {
    	  
      return "admin/changecredentials";
   	}
    
   @PostMapping("changeCredentials")
   	public String  changeCredentials(
   			@RequestParam ("oldusername")String oldusername,
   			@RequestParam ("oldpassword")String oldpassword,
   			@RequestParam ("newusername")String newusername,
   			@RequestParam ("newpassword")String newpassword,
   			RedirectAttributes redirectAttributes
   			
   			) {
    	  //admin admin123
	   String result = adminCredentialsService.checkAdminCredentials(oldusername, oldpassword);
	   System.out.println(result);
	   if(result.equals("SUCCESS")){
	   		//password update
		   result=adminCredentialsService.updateAdminCredentials(newusername, newpassword, oldusername);
		   redirectAttributes.addFlashAttribute("message",result);
		  
   }else {
	   redirectAttributes.addFlashAttribute("message",result);
   }
	   
      return "redirect:/admin/dashboard";
   	}
    
   @GetMapping("readAllBookings")
  	public String readAllBookings(Model model) {
   	model.addAttribute("allBookings", bookingFormService.readAllBookingsService());
    
   	
  		return "admin/readallbookings";
  	}
   
   @GetMapping("deleteBooking/{id}")
  	public String deleteBooking( @PathVariable int id ,RedirectAttributes redirectAttributes) {
   	  bookingFormService.deleteBookingService(id);
   	  redirectAttributes.addFlashAttribute("message", "BOOKED DELETED SUCCESSSFULLY");
     return "redirect:/admin/readAllBookings";
  	}
   
   @GetMapping("addService")
  	public String addServiceView( ) {
   	  
     return "admin/addservice";
  	}
   @InitBinder
   public void stopBinding(WebDataBinder webDataBinder) {
	   webDataBinder.setDisallowedFields("image");
	   
   }
   
  @PostMapping("addService")
 	public String addService(@ModelAttribute ServiceForm serviceForm, @RequestParam("image") MultipartFile multipartFile, RedirectAttributes redirectAttributes) {
  	  String originalFilename = multipartFile.getOriginalFilename();
  	  serviceForm.setImage(originalFilename);
  	  try {
  		ServiceForm service = serviceFormService.addService(serviceForm, multipartFile);
  		if(service!=null) {
  			redirectAttributes.addFlashAttribute("msg", "SERVICE ADDED SUCCESSFULLY");
  		}
  		else {
  			redirectAttributes.addFlashAttribute("msg", "SOMTHING WENT WRONG");

  		}
	} catch (Exception e) {
			redirectAttributes.addFlashAttribute("msg", "SOMTHING WENT WRONG");

		// TODO: handle exception
	}
  	  
  	  
  	  
  	  return "redirect:/admin/addService";
    
 	}
}
