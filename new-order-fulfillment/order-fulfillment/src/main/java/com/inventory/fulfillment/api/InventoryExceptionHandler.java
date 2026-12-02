package com.inventory.fulfillment.api;

import com.inventory.fulfillment.service.InvalidStockException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.LinkedHashMap;
import java.util.Map;

/** Turns invalid input into a clear 400 response. Only applies to the Inventory API. */
@RestControllerAdvice(assignableTypes = InventoryController.class)
public class InventoryExceptionHandler {

    @ExceptionHandler(InvalidStockException.class)
    public ResponseEntity<Map<String, Object>> invalidStock(InvalidStockException ex) {
        return badRequest(ex.getField(), ex.getMessage());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> unreadableBody(HttpMessageNotReadableException ex) {
        return badRequest("body", "Request body is missing or is not valid JSON with a whole-number quantity");
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String, Object>> wrongType(MethodArgumentTypeMismatchException ex) {
        return badRequest(ex.getName(), "Value for '" + ex.getName() + "' must be a whole number");
    }

    private ResponseEntity<Map<String, Object>> badRequest(String field, String message) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status", 400);
        body.put("error", "Bad Request");
        body.put("field", field);
        body.put("message", message);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }
}
