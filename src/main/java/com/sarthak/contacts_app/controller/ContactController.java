package com.sarthak.contacts_app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.sarthak.contacts_app.model.Contact;
import com.sarthak.contacts_app.service.ContactService;

import jakarta.validation.Valid;

@RestController
public class ContactController {
    private final ContactService contactService;

    public ContactController(ContactService contactService){
        this.contactService = contactService;
    }

    @PostMapping("/contacts")
    public Contact addContact(@Valid @RequestBody  Contact contact){
        return contactService.addContact(contact);
    }

    @GetMapping("/contacts")
    public List<Contact> getAllContacts(){
        return contactService.getAllContacts();
    }

    @GetMapping("/contacts/{id}")
    public Contact getContact(@PathVariable Long id){
        return contactService.getContact(id);
    }

    @DeleteMapping("/contacts/{id}")
    public void deleteContact(@PathVariable Long id){
        contactService.deleteContact(id);
    }

    @PutMapping("/contacts/{id}")
    public Contact updateContact(@PathVariable Long id, @Valid @RequestBody Contact contact){
        return contactService.updateContact(id, contact);
    }
    
    @GetMapping("/contacts/search")
    public List<Contact> searchContacts(@RequestParam (required = false) String name, @RequestParam(required = false) String phone){
        return contactService.searchContacts(name, phone);
    }


}
