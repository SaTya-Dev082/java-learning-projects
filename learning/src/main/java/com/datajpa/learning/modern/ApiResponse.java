package com.datajpa.learning.modern;

// Generic data is not made deeply immutable by the record.
public record ApiResponse<T>(String message, T data) {
}
