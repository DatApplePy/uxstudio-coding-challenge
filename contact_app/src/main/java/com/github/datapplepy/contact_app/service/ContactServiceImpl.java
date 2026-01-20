package com.github.datapplepy.contact_app.service;

import com.github.datapplepy.contact_app.api.request.DeleteContactsRequest;
import com.github.datapplepy.contact_app.api.request.PostContactRequest;
import com.github.datapplepy.contact_app.api.request.PutContactRequest;
import com.github.datapplepy.contact_app.api.response.GetContactResponse;
import com.github.datapplepy.contact_app.api.response.GetContactsResponse;
import com.github.datapplepy.contact_app.api.response.PostContactResponse;
import com.github.datapplepy.contact_app.api.response.PutContactResponse;
import com.github.datapplepy.contact_app.exception.RequiredResourceNotFoundException;
import com.github.datapplepy.contact_app.exception.ResourceNotFoundException;
import com.github.datapplepy.contact_app.persistence.entity.Contact;
import com.github.datapplepy.contact_app.persistence.repository.ContactRepository;
import com.github.datapplepy.contact_app.transformer.ContactTransformer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ContactServiceImpl implements ContactService {

  private final ContactTransformer contactTransformer;
  private final ContactRepository contactRepository;
  private final StorageService storageService;

  @Override
  public GetContactsResponse getContacts() {
    List<Contact> contacts = contactRepository.findAll();
    return contactTransformer.toGetListResponse(contacts);
  }

  @Override
  public GetContactResponse getContact(Long id) {
    Contact contact = contactRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Contact not found with id: " + id));
    return contactTransformer.toGetResponse(contact);
  }

  @Override
  @Transactional
  public PostContactResponse addContact(PostContactRequest request) {
    String imageKey = request.getImageKey();
    if (imageKey != null && !storageService.exists(imageKey)) {
      throw new RequiredResourceNotFoundException("Image not found with key: " + imageKey);
    }
    Contact contact = contactTransformer.toEntity(request);
    contactRepository.save(contact);
    return contactTransformer.toPostResponse(contact);
  }

  @Transactional
  @Override
  public PutContactResponse updateContact(Long contactId, PutContactRequest request) {
    Contact contact = contactRepository.findById(contactId)
        .orElseThrow(() -> new ResourceNotFoundException("Contact not found with id: " + contactId));
    String oldImageKey = contact.getImageKey();
    contact.setName(request.getName());
    contact.setPhone(request.getPhone());
    contact.setEmail(request.getEmail());
    contact.setImageKey(request.getImageKey());
    contactRepository.save(contact);

    String newImageKey = request.getImageKey();
    if (!Objects.equals(oldImageKey, newImageKey)) {
      afterCommit(deleteOne(oldImageKey));
    }

    return contactTransformer.toPutResponse(contact);
  }

  @Override
  @Transactional
  public void deleteContacts(DeleteContactsRequest request) {
    Set<Long> requestedIds = request.getContactIds();
    List<Contact> contacts = contactRepository.findAllById(requestedIds);
    Set<Long> persistedIds = contacts.stream()
        .map(Contact::getId)
        .collect(Collectors.toSet());
    Set<Long> difference = requestedIds.stream()
        .filter(id -> !persistedIds.contains(id))
        .collect(Collectors.toSet());
    if (!difference.isEmpty()) {
      throw new ResourceNotFoundException("Contacts not found with ids: " + difference);
    }
    contactRepository.deleteAll(contacts);
    Set<String> imageKeys = contacts.stream()
        .map(Contact::getImageKey)
        .filter(Objects::nonNull)
        .collect(Collectors.toSet());
    afterCommit(deleteMany(imageKeys));
  }

  @Override
  @Transactional
  public void deleteContact(Long id) {
    Contact contact = contactRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Contact not found with id: " + id));
    contactRepository.delete(contact);
    String imageKey = contact.getImageKey();
    afterCommit(deleteOne(imageKey));
  }

  private void afterCommit(Runnable deleteAction) {
    TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
      @Override
      public void afterCommit() {
        deleteAction.run();
      }
    });
  }

  private Runnable deleteOne(String key) {
    return () -> {
      if (key == null) return;
      try {
        storageService.delete(key);
      } catch (Exception e) {
        log.warn("Failed to delete image: {}", key, e);
      }
    };
  }

  private Runnable deleteMany(Collection<String> keys) {
    return () -> {
      if (keys.isEmpty()) return;
      keys.forEach(key -> {
        try {
          storageService.delete(key);
        } catch (Exception e) {
          log.warn("Failed to delete image: {}", key, e);
        }
      });
    };
  }
}
