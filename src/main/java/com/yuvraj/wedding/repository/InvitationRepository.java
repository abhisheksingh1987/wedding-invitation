package com.yuvraj.wedding.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.yuvraj.wedding.entity.Invitation;


public interface InvitationRepository extends JpaRepository<Invitation, Long> {
}

