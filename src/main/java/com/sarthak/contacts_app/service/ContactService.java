package com.sarthak.contacts_app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sarthak.contacts_app.repository.ContactRepository;
import com.sarthak.contacts_app.model.Contact;

@Service
public class ContactService {
    private final ContactRepository contactRepository;

    public ContactService(ContactRepository contactRepository){
        this.contactRepository = contactRepository;
    }

    public List<Contact> getAllContacts(){
        return contactRepository.findAll();
    }

    public Contact getContact(Long id){
        return contactRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Contact not found"));
    }

    public Contact addContact(Contact contact){
        return contactRepository.save(contact);
    }
    
    public void deleteContact(Long id){
        contactRepository.deleteById(id);
    }

    public Contact updateContact(Long id, Contact contact){
        Contact existingContact = contactRepository.findById(id).orElseThrow(() -> new RuntimeException("Contact not found"));

        existingContact.setName(contact.getName());
        existingContact.setEmail(contact.getEmail());
        existingContact.setPhone(contact.getPhone());

        return contactRepository.save(existingContact);
    }

    public List<Contact> searchContacts(String name, String phone){
        if (name != null && phone != null) {
            return contactRepository.findByNameAndPhone(name, phone);
        } else if (name != null) {
            return contactRepository.findByName(name);
        } else if (phone != null) {
            return contactRepository.findByPhone(phone);
        }
        return contactRepository.findAll();
    }

}
