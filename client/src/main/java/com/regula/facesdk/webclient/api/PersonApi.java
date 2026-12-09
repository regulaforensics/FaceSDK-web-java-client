package com.regula.facesdk.webclient.api;

import com.regula.facesdk.webclient.ApiClient;
import com.regula.facesdk.webclient.ApiException;
import com.regula.facesdk.webclient.gen.model.*;
import java.io.File;
import java.util.HashMap;
import java.util.UUID;

public class PersonApi extends com.regula.facesdk.webclient.gen.api.PersonApi {
  public PersonApi(ApiClient apiClient) {
    super(apiClient);
  }

  public PersonApi() {
    super();
  }

  public Person createPerson(
      @javax.annotation.Nonnull PersonFields personFields,
      @javax.annotation.Nullable String xRequestID)
      throws ApiException {
    if (personFields.getMetadata() == null) personFields.setMetadata(new HashMap<String, Object>());
    return super.createPerson(personFields, xRequestID);
  }

  public Person createPerson(
      @javax.annotation.Nonnull PersonFields personFields)
      throws ApiException {
    if (personFields.getMetadata() == null) personFields.setMetadata(new HashMap<String, Object>());
    return this.createPerson(personFields, "");
  }

  public AddImageToPersonResponse addImageToPerson(
      @javax.annotation.Nonnull UUID personId,
      @javax.annotation.Nonnull AddImageToPersonRequest imageFields,
      @javax.annotation.Nullable String xRequestID)
      throws ApiException {
    return super.addImageToPerson(personId, imageFields, xRequestID);
  }

  public AddImageToPersonResponse addImageToPerson(
      @javax.annotation.Nonnull UUID personId,
      @javax.annotation.Nonnull AddImageToPersonRequest imageFields)
      throws ApiException {
    return addImageToPerson(personId, imageFields, "");
  }

  public void deleteImageOfPerson(
      @javax.annotation.Nonnull String imageId,
      @javax.annotation.Nonnull UUID personId,
      @javax.annotation.Nullable String xRequestID)
      throws ApiException {
    super.deleteImageOfPerson(personId, imageId, xRequestID);
  }

  public void deleteImageOfPerson(
      @javax.annotation.Nonnull String imageId,
      @javax.annotation.Nonnull UUID personId)
      throws ApiException {
    this.deleteImageOfPerson(imageId, personId, "");
  }

  public void deletePerson(
      @javax.annotation.Nonnull UUID personId,
      @javax.annotation.Nullable String xRequestID)
      throws ApiException {
    super.deletePerson(personId, xRequestID);
  }

  public void deletePerson(
      @javax.annotation.Nonnull UUID personId)
      throws ApiException {
    this.deletePerson(personId, "");
  }

  public GroupPage getAllGroupsByPersonId(
      @javax.annotation.Nonnull Integer page,
      @javax.annotation.Nonnull Integer size,
      @javax.annotation.Nonnull UUID personId,
      @javax.annotation.Nullable String xRequestID)
      throws ApiException {
    return super.getAllGroupsByPersonId(personId, xRequestID, page, size);
  }

  public GroupPage getAllGroupsByPersonId(
      @javax.annotation.Nonnull Integer page,
      @javax.annotation.Nonnull Integer size,
      @javax.annotation.Nonnull UUID personId)
      throws ApiException {
    return this.getAllGroupsByPersonId(page, size, personId, "");
  }

  public ImagePage getAllImagesByPersonId(
      @javax.annotation.Nonnull Integer page,
      @javax.annotation.Nonnull Integer size,
      @javax.annotation.Nonnull UUID personId,
      @javax.annotation.Nullable String xRequestID)
      throws ApiException {
    return super.getAllImagesByPersonId(personId, xRequestID, page, size);
  }

  public ImagePage getAllImagesByPersonId(
      @javax.annotation.Nonnull Integer page,
      @javax.annotation.Nonnull Integer size,
      @javax.annotation.Nonnull UUID personId)
      throws ApiException {
    return this.getAllImagesByPersonId(page, size, personId, "");
  }

  public File getImageOfPerson(
      @javax.annotation.Nonnull String imageId,
      @javax.annotation.Nonnull UUID personId,
      @javax.annotation.Nullable String xRequestID)
      throws ApiException {
    return super.getImageOfPerson(personId, imageId, xRequestID);
  }

  public File getImageOfPerson(
      @javax.annotation.Nonnull String imageId,
      @javax.annotation.Nonnull UUID personId)
      throws ApiException {
    return this.getImageOfPerson(imageId, personId, "");
  }

  public Person getPerson(
      @javax.annotation.Nonnull UUID personId,
      @javax.annotation.Nullable String xRequestID)
      throws ApiException {
    return super.getPerson(personId, xRequestID);
  }

  public Person getPerson(@javax.annotation.Nonnull UUID personId) throws ApiException {
    return this.getPerson(personId, "");
  }

  public void updatePerson(
      @javax.annotation.Nonnull UUID personId,
      @javax.annotation.Nonnull PersonToUpdateFields personFields,
      @javax.annotation.Nullable String xRequestID)
      throws ApiException {
    if (personFields.getMetadata() == null) personFields.setMetadata(new HashMap<String, Object>());
    super.updatePerson(personId, personFields, xRequestID);
  }

  public void updatePerson(
      @javax.annotation.Nonnull UUID personId,
      @javax.annotation.Nonnull PersonToUpdateFields personFields)
      throws ApiException {
    if (personFields.getMetadata() == null) personFields.setMetadata(new HashMap<String, Object>());
    super.updatePerson(personId, personFields, "");
  }
}
