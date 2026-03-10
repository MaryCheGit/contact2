package com.example.contact_manager.dao;

import com.example.contact_manager.model.Contact;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import java.util.List;

@Repository
public class ContactDaoImpl implements ContactDao {
    
    @PersistenceContext
    private EntityManager entityManager;
    
    public ContactDaoImpl() {
   
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Contact> findAll() {
        TypedQuery<Contact> query = entityManager.createQuery(
            "SELECT c FROM Contact c ORDER BY c.id", Contact.class);
        return query.getResultList();
    }
    
    @Override
    @Transactional(readOnly = true)
    public Contact findById(Long id) {
        return entityManager.find(Contact.class, id);
    }
    
    @Override
    @Transactional
    public Contact save(Contact contact) {
        entityManager.persist(contact);
        return contact;
    }
    
    @Override
    @Transactional
    public void saveAll(List<Contact> contacts) {
        for (int i = 0; i < contacts.size(); i++) {
            entityManager.persist(contacts.get(i));
            if (i % 100 == 0 && i > 0) {
                entityManager.flush();
                entityManager.clear();
            }
        }
        entityManager.flush();
        entityManager.clear();
    }
    
    @Override
    @Transactional
    public boolean updatePhoneNumber(Long id, String phoneNumber) {
        Contact contact = entityManager.find(Contact.class, id);
        if (contact != null) {
            contact.setPhoneNumber(phoneNumber);
            entityManager.merge(contact);
            return true;
        }
        return false;
    }
    
    @Override
    @Transactional
    public boolean updateEmail(Long id, String email) {
        Contact contact = entityManager.find(Contact.class, id);
        if (contact != null) {
            contact.setEmail(email);
            entityManager.merge(contact);
            return true;
        }
        return false;
    }
    
    @Override
    @Transactional
    public boolean deleteById(Long id) {
        Contact contact = entityManager.find(Contact.class, id);
        if (contact != null) {
            entityManager.remove(contact);
            return true;
        }
        return false;
    }
}