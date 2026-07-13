package com.sarthak.contacts_app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sarthak.contacts_app.model.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long> {
    List<Contact> findByNameAndPhone(String name, String phone);

    List<Contact> findByName(String name);
    List<Contact> findByPhone(String phone);

}
