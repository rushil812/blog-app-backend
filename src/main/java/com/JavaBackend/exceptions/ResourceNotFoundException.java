package com.JavaBackend.exceptions;

import lombok.Getter;
import lombok.Setter;

public class ResourceNotFoundException extends RuntimeException {

 private String resourceName;
 private String fieldName;
 private Object fieldValue; // Accept any type (String, UUID, Long, etc.)

 public ResourceNotFoundException(String resourceName, String fieldName, Object fieldValue) {
  super(String.format("%s not found with %s : '%s'", resourceName, fieldName, String.valueOf(fieldValue)));
  this.resourceName = resourceName;
  this.fieldName = fieldName;
  this.fieldValue = fieldValue;
 }

 public String getResourceName() {
  return resourceName;
 }

 public String getFieldName() {
  return fieldName;
 }

 public Object getFieldValue() {
  return fieldValue;
 }
}
