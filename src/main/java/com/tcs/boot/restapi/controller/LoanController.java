package com.tcs.boot.restapi.controller;

import com.tcs.boot.restapi.DTO.LoanRequest;
import com.tcs.boot.restapi.exception.InvalidValueException;
import com.tcs.boot.restapi.model.Loan;
//import com.tcs.boot.restapi.model.LoanDTO;
import com.tcs.boot.restapi.service.LoanService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/loan/api/v1.0")
public class LoanController {
    //http://localhost:9090/loan/api/v1.0/

    @Autowired
    LoanService loanService;
                   //http://localhost:9090/loan/api/v1.0/create
   // @PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE,
   // produces = MediaType.APPLICATION_JSON_VALUE   )
    @PostMapping(value = "/create")
    public ResponseEntity<Loan> loanApplication(@RequestBody  @Valid LoanRequest loanDTO){
        // throw  new NullPointerException("from post"); */

      Loan newLoan=loanService.addLoan(loanDTO);
        //return loanService.addLoan(loan);
        //return  new ResponseEntity<LoanRequest>(HttpStatus.CREATED);
        //return  new ResponseEntity<>(newLoan,HttpStatus.OK);
       // HttpHeaders headers= new HttpHeaders();
       // headers.add("xx-created-by","Priyanka");
       // headers.add("content-type","application/json");//MIME type
      // return new ResponseEntity<LoanRequest>(newLoan,headers,HttpStatus.OK);
        return ResponseEntity.ok(newLoan);
    }



    @GetMapping("/fetchById/{lId}")
   public ResponseEntity<Loan> getLoanById(@PathVariable Long lId ){
        if(lId<0){
            throw new InvalidValueException("could not find :-" +lId);

        }
        Loan loan= loanService.getloanId(lId);
if(loan!=null){
    return  new ResponseEntity<>(loan,HttpStatus.OK);

}else{
   throw    new IllegalArgumentException("no LoanRequest Id found" +lId);
}

    }

    @GetMapping("/getAll")
    public List<Loan> getLoanById(){
        return  loanService.getAll();
    }
//full update
    @PutMapping("/modify")
    public Loan doUpdate(@RequestBody Loan loan){
        return loanService.update(loan);
    }


    @PutMapping("/modify2")
   // @PatchMapping("/updateById/{id}")
    //public Loan doUpdateById(@RequestBody @Valid LoanRequest loan){
    public Loan doUpdateById(@RequestBody @Valid Loan loan){
        return loanService.update2(loan);
    }




    @DeleteMapping("/deleteById/{lId}")
    public ResponseEntity<Void> delete(@PathVariable Long lId){
        boolean removed = loanService.removeById(lId);
        if (removed) {
            return ResponseEntity.noContent().build(); // 204 No Content
        } else {
            return ResponseEntity.notFound().build();  // 404 Not Found
        }
    }



   /* @PutMapping("/modify/{id}")
    public Loan updateLoan(@PathVariable Long id, @RequestBody LoanDTO dto) {
        Loan existingLoan = loanService.getloanId(id);
        if (existingLoan == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "LoanRequest not found");
        }
        // Only update allowed fields
        existingLoan.setAmount(dto.getAmount());
        existingLoan.setTenure(dto.getTenure());

        return loanService.update(existingLoan);
    }
*/
    /*@ExceptionHandler(value={IllegalArgumentException.class})
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<Map<String,String>> handleHandler(IllegalArgumentException ex){

        Map<String,String> errorMap= new HashMap<>();
        er
    }*/
}
