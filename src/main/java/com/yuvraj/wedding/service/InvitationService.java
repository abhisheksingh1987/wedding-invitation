package com.yuvraj.wedding.service;



import java.util.List;

import com.yuvraj.wedding.entity.Invitation;


public interface InvitationService {

    Invitation saveInvitation(Invitation invitation);

    List<Invitation> getAllInvitations();

    Invitation getInvitationById(Long id);

    Invitation updateInvitation(Long id, Invitation invitation);

    void deleteInvitation(Long id);
}

