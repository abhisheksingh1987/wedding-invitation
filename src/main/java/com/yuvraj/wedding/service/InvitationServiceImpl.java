package com.yuvraj.wedding.service;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yuvraj.wedding.entity.Invitation;
import com.yuvraj.wedding.repository.InvitationRepository;



@Service
public class InvitationServiceImpl implements InvitationService {

    @Autowired
    private InvitationRepository repository;

    @Override
    public Invitation saveInvitation(Invitation invitation) {
        return repository.save(invitation);
    }

    @Override
    public List<Invitation> getAllInvitations() {
        return repository.findAll();
    }

    @Override
    public Invitation getInvitationById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Invitation updateInvitation(Long id, Invitation invitation) {
        Invitation existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setGuestName(invitation.getGuestName());
            existing.setMobile(invitation.getMobile());
            existing.setAddress(invitation.getAddress());
            existing.setStatus(invitation.getStatus());
            return repository.save(existing);
        }
        return null;
    }

    @Override
    public void deleteInvitation(Long id) {
        repository.deleteById(id);
    }
}

