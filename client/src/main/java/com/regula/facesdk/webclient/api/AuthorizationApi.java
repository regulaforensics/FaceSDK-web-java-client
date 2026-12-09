package com.regula.facesdk.webclient.api;

import com.regula.facesdk.webclient.ApiClient;
import com.regula.facesdk.webclient.ApiException;
import com.regula.facesdk.webclient.gen.model.LoginRequest;
import com.regula.facesdk.webclient.gen.model.LoginResponse;

public class AuthorizationApi extends com.regula.facesdk.webclient.gen.api.AuthorizationApi {
  public AuthorizationApi(ApiClient apiClient) {
    super(apiClient);
  }

  public AuthorizationApi() {
    super();
  }

  public LoginResponse login(
      @javax.annotation.Nonnull LoginRequest loginRequest)
      throws ApiException {
    return super.login(loginRequest);
  }
}
