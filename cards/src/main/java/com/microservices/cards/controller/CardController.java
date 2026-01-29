package com.microservices.cards.controller;

import com.microservices.cards.dto.CardDto;
import com.microservices.cards.dto.ResponseDto;
import com.microservices.cards.service.ICardService;
import com.microservices.cards.util.Constants;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;

/*@Tag(
        name = "CRUD REST APIs for Cards in EazyBank",
        description = "CRUD REST APIs in EazyBank to CREATE, UPDATE, FETCH AND DELETE card details"
)*/
@RestController
@RequestMapping(path = "/api/card", produces = {MediaType.APPLICATION_JSON_VALUE})
@AllArgsConstructor
@Validated
public class CardController {

  private ICardService iCardsService;

  /*@Operation(
          summary = "Create Card REST API",
          description = "REST API to create new Card inside EazyBank"
  )
  @ApiResponses({
          @ApiResponse(
                  responseCode = "201",
                  description = "HTTP Status CREATED"
          ),
          @ApiResponse(
                  responseCode = "500",
                  description = "HTTP Status Internal Server Error",
                  content = @Content(
                          schema = @Schema(implementation = ErrorResponseDto.class)
                  )
          )
  }
  )*/
  @PostMapping("/create")
  public ResponseEntity<ResponseDto> createCard(@Valid @RequestParam
                                                @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile number must be 10 digits")
                                                        String mobileNumber) {
    iCardsService.createCard(mobileNumber);
    return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(new ResponseDto(Constants.SUCCESS_CODE, Constants.CARD_CREATION_SUCCESS));
  }

  /*@Operation(
          summary = "Fetch Card Details REST API",
          description = "REST API to fetch card details based on a mobile number"
  )
  @ApiResponses({
          @ApiResponse(
                  responseCode = "200",
                  description = "HTTP Status OK"
          ),
          @ApiResponse(
                  responseCode = "500",
                  description = "HTTP Status Internal Server Error",
                  content = @Content(
                          schema = @Schema(implementation = ErrorResponseDto.class)
                  )
          )
  })*/
  @GetMapping("/fetch")
  public ResponseEntity<CardDto> fetchCardDetails(@RequestParam
                                                   @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile number must be 10 digits")
                                                           String mobileNumber) {
    CardDto cardsDto = iCardsService.fetchCard(mobileNumber);
    return ResponseEntity.status(HttpStatus.OK).body(cardsDto);
  }

  /*@Operation(
          summary = "Update Card Details REST API",
          description = "REST API to update card details based on a card number"
  )
  @ApiResponses({
          @ApiResponse(
                  responseCode = "200",
                  description = "HTTP Status OK"
          ),
          @ApiResponse(
                  responseCode = "500",
                  description = "HTTP Status Internal Server Error",
                  content = @Content(
                          schema = @Schema(implementation = ErrorResponseDto.class)
                  )
          )
  })*/
  @PutMapping("/update")
  public ResponseEntity<ResponseDto> updateCardDetails(@Valid @RequestBody CardDto cardDto) {
    boolean isUpdated = iCardsService.updateCard(cardDto);
    final ResponseDto response;
    if(isUpdated){
      response = new ResponseDto(Constants.SUCCESS_CODE, Constants.CARD_UPDATE_SUCCESS);
      return ResponseEntity.status(HttpStatus.OK).body(response);
    } else {
      response = new ResponseDto(Constants.INTERNAL_SERVER_ERROR, Constants.CARD_UPDATE_FAILURE);
      return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
  }

  /*@Operation(
          summary = "Delete Card Details REST API",
          description = "REST API to delete Card details based on a mobile number"
  )
  @ApiResponses({
          @ApiResponse(
                  responseCode = "200",
                  description = "HTTP Status OK"
          ),
          @ApiResponse(
                  responseCode = "500",
                  description = "HTTP Status Internal Server Error",
                  content = @Content(
                          schema = @Schema(implementation = ErrorResponseDto.class)
                  )
          )
  })*/
  @DeleteMapping("/delete")
  public ResponseEntity<ResponseDto> deleteCardDetails(@RequestParam
                                                       @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile number must be 10 digits")
                                                               String mobileNumber) {
    boolean isDeleted = iCardsService.deleteCard(mobileNumber);
    final ResponseDto response;
    if(isDeleted){
      response = new ResponseDto(Constants.SUCCESS_CODE, "Card deleted successfully.");
      return ResponseEntity.status(HttpStatus.OK).body(response);
    } else {
      response = new ResponseDto(Constants.INTERNAL_SERVER_ERROR, "Failed to delete card.");
      return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
  }
}
