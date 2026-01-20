package com.github.datapplepy.contact_app.persistence.repository;

import com.github.datapplepy.contact_app.persistence.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {
}
