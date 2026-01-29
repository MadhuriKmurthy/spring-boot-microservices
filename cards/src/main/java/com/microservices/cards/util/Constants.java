package com.microservices.cards.util;


public class Constants {

  //private Constructor
  private Constants(){
  }
  // Success
  public static final String CARD_CREATION_SUCCESS = "Card has been created successfully.";
  public static final String SUCCESS_CODE = "201";

  // Failure
  public static final String CARD_CREATION_FAILURE = "Account creation failed. Please try again later.";
  public static final String INTERNAL_SERVER_ERROR = "500";

  public static final String SYSTEM_USER = "SYSTEM_USER";

  public static final String CARD_UPDATE_SUCCESS = "Customer details updated successfully.";
  public static final String CARD_UPDATE_FAILURE = "Failed to update customer details.";

  public static final String  CREDIT_CARD = "Credit Card";
  public static final int  NEW_CARD_LIMIT = 1_00_000;
}
