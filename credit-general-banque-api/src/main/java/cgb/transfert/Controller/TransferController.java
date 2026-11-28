package cgb.transfert.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import cgb.transfert.Entity.Transfer;
import cgb.transfert.Entity.TransferRequest;
import cgb.transfert.Service.TransferService;

@RestController
@RequestMapping("/api/transfers")
public class TransferController {

    @Autowired
    private TransferService transferService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('COMPTABLE')")
    public ResponseEntity<?> createTransfer(@RequestBody TransferRequest transferRequest) {
        try {
    	Transfer transfer = transferService.createTransfer(
                transferRequest.getSourceAccountNumber(),
                transferRequest.getDestinationAccountNumber(),
                transferRequest.getAmount(),
                transferRequest.getTransferDate(),
                transferRequest.getDescription()
        );
    	return ResponseEntity.ok(transfer);
        }catch (RuntimeException e) {
            TransferResponse errorResponse = new TransferResponse("FAILURE", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        }
    }  
    
    @DeleteMapping
    @PreAuthorize("hasRole('ADMIN') or (hasRole('COMPTABLE') and @accessControl.isTranfertOfCustomer(authentication, #id))")
    public ResponseEntity<?> deleteTransfer(@RequestBody Long id) {
    	try {
    	transferService.deleteTransfer(id);
    	return ResponseEntity.ok("Ok");
    	}catch (Exception e) {
            TransferResponse errorResponse = new TransferResponse("FAILURE", e.getMessage());
    	return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);}
    }
}


class TransferResponse {
    private String status;
    private String message;

    // Constructeur
    public TransferResponse(String status, String message) {
        this.status = status;
        this.message = message;
    }

    // Getters et Setters
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
