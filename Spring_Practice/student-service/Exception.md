❓ What is ResourceNotFoundException?

It is a custom runtime exception used to indicate that a requested resource does not exist in the system.

❓ Where do you throw it?

In the service layer when repository returns empty data.

❓ What is GlobalExceptionHandler?

A centralized class annotated with @ControllerAdvice that handles exceptions across the entire application.

❓ Why not handle exceptions in controller?

To avoid duplication and keep controllers clean and focused on request handling.




8️⃣ FINAL SUMMARY (ONE LOOK)
Concept	Purpose	Used In
ResourceNotFoundException	When data not found	Service layer
GlobalExceptionHandler	Handle all exceptions	ControllerAdvice
ErrorResponse	Clean error JSON	Response body