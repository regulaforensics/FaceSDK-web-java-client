package com.regula.facesdk.webclient.api;

import com.regula.facesdk.webclient.ApiClient;
import com.regula.facesdk.webclient.ApiException;
import com.regula.facesdk.webclient.gen.model.*;

import java.util.HashMap;
import java.util.UUID;

public class GroupApi extends com.regula.facesdk.webclient.gen.api.GroupApi {
  public GroupApi(ApiClient apiClient) {
    super(apiClient);
  }

  public GroupApi() {
    super();
  }

  public Group createGroup(
      @javax.annotation.Nonnull GroupToCreate groupToCreate,
      @javax.annotation.Nullable String xRequestID)
      throws ApiException {
    if (groupToCreate.getMetadata() == null)
      groupToCreate.setMetadata(new HashMap<String, Object>());
    return super.createGroup(groupToCreate, xRequestID);
  }

  public Group createGroup(
      @javax.annotation.Nonnull GroupToCreate groupToCreate)
      throws ApiException {
    if (groupToCreate.getMetadata() == null)
      groupToCreate.setMetadata(new HashMap<String, Object>());
    return this.createGroup(groupToCreate, "");
  }

  public void deleteGroup(
      @javax.annotation.Nonnull UUID groupId,
      @javax.annotation.Nullable String xRequestID)
      throws ApiException {
    super.deleteGroup(groupId, xRequestID);
  }

  public void deleteGroup(@javax.annotation.Nonnull UUID groupId) throws ApiException {
    super.deleteGroup(groupId, "");
  }

  public GroupPage getAllGroups(
      @javax.annotation.Nonnull Integer page,
      @javax.annotation.Nonnull Integer size,
      @javax.annotation.Nullable String xRequestID)
      throws ApiException {
    return super.getAllGroups(xRequestID, page, size);
  }

  public GroupPage getAllGroups(
      @javax.annotation.Nonnull Integer page,
      @javax.annotation.Nonnull Integer size)
      throws ApiException {
    return this.getAllGroups(page, size, "");
  }

  public PersonsPage getAllPersonsByGroupId(
      @javax.annotation.Nonnull Integer page,
      @javax.annotation.Nonnull Integer size,
      @javax.annotation.Nonnull UUID groupId,
      @javax.annotation.Nullable String xRequestID)
      throws ApiException {
    return super.getAllPersonsByGroupId(groupId, xRequestID, page, size);
  }

  public PersonsPage getAllPersonsByGroupId(
      @javax.annotation.Nonnull Integer page,
      @javax.annotation.Nonnull Integer size,
      @javax.annotation.Nonnull UUID groupId)
      throws ApiException {
    return super.getAllPersonsByGroupId(groupId, "", page, size);
  }

  public Group getGroup(
      @javax.annotation.Nonnull UUID groupId,
      @javax.annotation.Nullable String xRequestID)
      throws ApiException {
    return super.getGroup(groupId, xRequestID);
  }

  public Group getGroup(@javax.annotation.Nonnull UUID groupId) throws ApiException {
    return super.getGroup(groupId, "");
  }

  public void updateGroup(
      @javax.annotation.Nonnull UUID groupId,
      @javax.annotation.Nonnull GroupToCreate groupToCreate,
      @javax.annotation.Nullable String xRequestID)
      throws ApiException {
    if (groupToCreate.getMetadata() == null)
      groupToCreate.setMetadata(new HashMap<String, Object>());
    super.updateGroup(groupId, groupToCreate, xRequestID);
  }

  public void updateGroup(
      @javax.annotation.Nonnull UUID groupId,
      @javax.annotation.Nonnull GroupToCreate groupToCreate)
      throws ApiException {
    if (groupToCreate.getMetadata() == null)
      groupToCreate.setMetadata(new HashMap<String, Object>());
    this.updateGroup(groupId, groupToCreate, "");
  }

  public void updatePersonsInGroup(
      @javax.annotation.Nonnull UUID groupId,
      @javax.annotation.Nonnull UpdateGroup updateGroup,
      @javax.annotation.Nullable String xRequestID)
      throws ApiException {
    super.updatePersonsInGroup(groupId, updateGroup, xRequestID);
  }

  public void updatePersonsInGroup(
      @javax.annotation.Nonnull UUID groupId,
      @javax.annotation.Nonnull UpdateGroup updateGroup)
      throws ApiException {
    super.updatePersonsInGroup(groupId, updateGroup, "");
  }
}
