package tech.codehunt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tech.codehunt.dao.ContactFormCurd;
import tech.codehunt.model.ContactForm;
@Service
public class ContactFormServiceImpl implements ContactFormService {
    private ContactFormCurd contactFormCurd;
     @Autowired
	public void setContactFormCurd(ContactFormCurd contactFormCurd) {
		this.contactFormCurd = contactFormCurd;
	}

	@Override
	public ContactForm saveContactFormService(ContactForm contactForm) {
		
		 return contactFormCurd.save(contactForm);
	}

	@Override
	public List<ContactForm> readAllContactService() {
		
		return contactFormCurd.findAll();
	}

	@Override
	public void  deleteContactService(int id) {
		// TODO Auto-generated method stub
		 contactFormCurd.deleteById(id);;
	}
               
}
