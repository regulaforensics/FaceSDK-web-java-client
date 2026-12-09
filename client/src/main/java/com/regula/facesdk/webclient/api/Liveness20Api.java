package com.regula.facesdk.webclient.api;

import com.regula.facesdk.webclient.ApiClient;
import com.regula.facesdk.webclient.ApiException;
import com.regula.facesdk.webclient.gen.model.TransactionInfo;

import java.util.UUID;

public class Liveness20Api extends com.regula.facesdk.webclient.gen.api.Liveness20Api {
  public Liveness20Api(ApiClient apiClient) {
    super(apiClient);
  }

  public Liveness20Api() {
    super();
  }

  public TransactionInfo getLivenessTransactionInfo(@javax.annotation.Nonnull UUID transactionId)
      throws ApiException {
    return super.getLivenessTransactionInfo(transactionId);
  }

  public void deleteLivenessTransaction(
      @javax.annotation.Nonnull UUID transactionId)
      throws ApiException {
    super.deleteLivenessTransaction(transactionId, "");
  }

  public void deleteLivenessTransaction(
      @javax.annotation.Nonnull String tag)
      throws ApiException {
    super.deleteLivenessTransaction(null, tag);
  }
}
