package com.patience.app.billingservice.grpc;

import billing.BillingRequest;
import billing.BillingResponse;
import billing.BillingServiceGrpc;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class BillingGrpcService extends BillingServiceGrpc.BillingServiceImplBase {

   @Override
   public void CreateBillingAccount(BillingRequest billingRequest, StreamObserver<BillingResponse> responseObserver) {

      System.out.println("create Billing Request received--"+billingRequest.toString());

      BillingResponse billingResponse=BillingResponse.newBuilder()
              .setAccountId(billingRequest.getPatientId())
              .setStatus("Active")
              .build();
      responseObserver.onNext(billingResponse);
      responseObserver.onCompleted();
   }
}
