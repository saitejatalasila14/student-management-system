package com.example.demo.service.serviceimpli;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.demo.repository.registration_repository;
import com.example.demo.service.registration_service;
@Service
public class registration_serviceimpli implements registration_service {
	final registration_repository repo;

	registration_serviceimpli(registration_repository repo) {
		this.repo = repo;
	}
	@Override
	public String registration(com.example.demo.models.registration r) {
		repo.save(r);
		return "sucessfully inserted";
	}

	@Override
	public String registrations(List<com.example.demo.models.registration> rs) {
		repo.saveAll(rs);
		return "sucessfully inserted";
	}

	@Override
	public String deletebyid(Integer id) {
		repo.deleteById(id);
		return "sucessfully deleted" + id;
	}

	@Override
	public String deletebyemail(String email) {
		repo.deletebyemail(email);
		return "sucessfully deleted" + email;
	}

	@Override
	public String deletebymobilenumber(Long mobilenumber) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String deletebyusername(String username) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.models.registration registrationdatabyid(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.models.registration registrationdatabyemail(String email) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.models.registration registrationdatabyusername(String username) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.models.registration registrationdatabymobilenumber(Long mobilenumber) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<com.example.demo.models.registration> getalldetails() {
		// TODO Auto-generated method stub
		return null;
	}

}
