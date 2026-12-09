package com.regula.facesdk.webclient.api;

import com.regula.facesdk.webclient.ApiCallback;
import com.regula.facesdk.webclient.ApiClient;
import com.regula.facesdk.webclient.ApiException;
import com.regula.facesdk.webclient.ApiResponse;
import com.regula.facesdk.webclient.gen.model.DeviceInfo;

public class HealthcheckApi extends com.regula.facesdk.webclient.gen.api.HealthcheckApi {
  public HealthcheckApi(ApiClient apiClient) {
    super(apiClient);
  }

  public HealthcheckApi() {
    super();
  }

  public DeviceInfo healthz(@javax.annotation.Nullable String xRequestID) throws ApiException {
    return super.healthz(xRequestID);
  }

  public DeviceInfo healthz() throws ApiException {
    return super.healthz("");
  }

  public void readyz(@javax.annotation.Nullable String xRequestID) throws ApiException {
    super.readyz(xRequestID);
  }

  public void readyz() throws ApiException {
    super.readyz("");
  }

  public void readiness(@javax.annotation.Nullable String xRequestID) throws ApiException {
    super.readyz(xRequestID);
  }

  public void readiness() throws ApiException {
    super.readyz("");
  }

  public okhttp3.Call readinessCall(
      @javax.annotation.Nullable String xRequestID,
      final ApiCallback _callback)
      throws ApiException {
    return super.readyzCall(xRequestID, _callback);
  }

  public ApiResponse<Void> readinessWithHttpInfo(
      @javax.annotation.Nullable String xRequestID)
      throws ApiException {
    return super.readyzWithHttpInfo(xRequestID);
  }

  public okhttp3.Call readinessAsync(
      @javax.annotation.Nullable String xRequestID,
      final ApiCallback<Void> _callback)
      throws ApiException {
    return super.readyzAsync(xRequestID, _callback);
  }
}
