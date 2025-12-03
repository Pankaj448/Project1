package tech.codehunt.service;

import java.io.FileOutputStream;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import jakarta.transaction.Transactional;
import tech.codehunt.dao.ServiceFormCurd;
import tech.codehunt.model.ServiceForm;
@Service
public class ServiceFormServiceImpl implements ServiceFormService {
	private ServiceFormCurd serviceFormCurd;

	@Autowired
	public void setServiceFormCurd(ServiceFormCurd serviceFormCurd) {
	    this.serviceFormCurd = serviceFormCurd;
	}


	@SuppressWarnings("resource")
	@Transactional(rollbackOn=Exception.class)
	
	@Override
	public ServiceForm addService(ServiceForm serviceForm, MultipartFile multipartFile) throws Exception {
		
	
         ServiceForm save=null;

		try {
			
			save=serviceFormCurd.save(serviceForm);
			if(save!=null) {
			
			String path="C:\\Users\\HP LAPTOP\\Desktop\\TaxiBookingSystem\\taxibooking\\src\\main\\resources\\static\\myserviceimg\\"+multipartFile.getOriginalFilename();
			byte[] bytes = multipartFile.getBytes();
			
			FileOutputStream fos = new FileOutputStream(path);
			fos.write(bytes);
			}
			
			
		} catch (Exception e) {
			save=null;
			throw e;
			
		}
		
		return save;
	}


	@Override
	public List<ServiceForm> readAllServices() {
		
		// TODO Auto-generated method stub
		return serviceFormCurd.findAll();
	}

}
