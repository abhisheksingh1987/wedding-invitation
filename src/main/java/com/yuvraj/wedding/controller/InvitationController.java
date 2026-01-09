package com.yuvraj.wedding.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.yuvraj.wedding.entity.Invitation;
import com.yuvraj.wedding.service.InvitationService;

@RestController
@RequestMapping("/api/invitations")
public class InvitationController {

	@Autowired
	private InvitationService service;

	// CREATE
	@PostMapping
	// http://localhost:8080/api/invitations
	public Invitation create(@RequestBody Invitation invitation) {
		return service.saveInvitation(invitation);
	}

	// READ ALL
	@GetMapping
	// GET http://localhost:8080/api/invitations
	public List<Invitation> getAll() {
		return service.getAllInvitations();
	}

	// READ BY ID
	@GetMapping("/{id}")
	public Invitation getById(@PathVariable Long id) {
		return service.getInvitationById(id);
	}

	// UPDATE
	@PutMapping("/{id}")
	//PUT http://localhost:8080/api/invitations/1
    public Invitation update(@PathVariable Long id, @RequestBody Invitation invitation) {
		return service.updateInvitation(id, invitation);
	}

	// DELETE
	@DeleteMapping("/{id}")
	//DELETE http://localhost:8080/api/invitations/1

	public String delete(@PathVariable Long id) {
		service.deleteInvitation(id);
		return "Invitation deleted successfully";
	}
}
