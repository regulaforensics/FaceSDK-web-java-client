package com.regula.facesdk.webclient.api;

import com.regula.facesdk.webclient.ApiClient;
import com.regula.facesdk.webclient.ApiException;
import com.regula.facesdk.webclient.gen.model.DetectRequest;
import com.regula.facesdk.webclient.gen.model.DetectResponse;
import com.regula.facesdk.webclient.gen.model.MatchAndSearchRequest;
import com.regula.facesdk.webclient.gen.model.MatchAndSearchResponse;
import com.regula.facesdk.webclient.gen.model.MatchRequest;
import com.regula.facesdk.webclient.gen.model.MatchResponse;

public class MatchApi extends com.regula.facesdk.webclient.gen.api.MatchApi {
  public MatchApi(ApiClient apiClient) {
    super(apiClient);
  }

  public MatchApi() {
    super();
  }

  public MatchResponse match(
      @javax.annotation.Nonnull MatchRequest matchRequest,
      @javax.annotation.Nullable String xRequestID)
      throws ApiException {
    return super.match(matchRequest, xRequestID);
  }

  public MatchResponse match(
      @javax.annotation.Nonnull MatchRequest matchRequest)
      throws ApiException {
    return super.match(matchRequest, "");
  }

  public DetectResponse detect(
      @javax.annotation.Nonnull DetectRequest detectRequest,
      @javax.annotation.Nullable String xRequestID)
      throws ApiException {
    return super.detect(detectRequest, xRequestID);
  }

  public DetectResponse detect(
      @javax.annotation.Nonnull DetectRequest detectRequest)
      throws ApiException {
    return super.detect(detectRequest, "");
  }

  public MatchAndSearchResponse matchAndSearch(
      @javax.annotation.Nonnull MatchAndSearchRequest matchAndSearchRequest,
      @javax.annotation.Nullable String xRequestID)
      throws ApiException {
    return super.matchAndSearch(matchAndSearchRequest, xRequestID);
  }

  public MatchAndSearchResponse matchAndSearch(
      @javax.annotation.Nonnull MatchAndSearchRequest matchAndSearchRequest)
      throws ApiException {
    return super.matchAndSearch(matchAndSearchRequest, "");
  }
}
