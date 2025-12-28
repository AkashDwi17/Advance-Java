![img.png](img.png)




“Microservices can communicate using REST, Service Discovery, API Gateway, Feign Client, WebClient, Messaging systems, and gRPC.”
✅ There are 7 MAIN ways to connect services
1️⃣ Direct REST Call (Hardcoded URL) ❌ (Not recommended)
Example
http://localhost:8082/api/courses

How it works

One service directly calls another using IP + port

Problems

❌ Tight coupling
❌ Breaks if port changes
❌ Not scalable

Interview line

“Direct REST calls create tight coupling and are not suitable for dynamic microservices.”

2️⃣ REST + Service Discovery (Eureka) ✅
Example
http://COURSE-SERVICE/api/courses


(or internally via lb://COURSE-SERVICE)

How it works

Services register with Eureka

Caller resolves service dynamically

Used in your project

✔ Student Service
✔ Course Service
✔ API Gateway

Interview line

“Service discovery removes hardcoded URLs and enables dynamic scaling.”

3️⃣ API Gateway (Client → Gateway → Service) ✅ (BEST PRACTICE)
Flow
Client → API Gateway → Student Service
Client → API Gateway → Course Service

Benefits

✔ Single entry point
✔ Security, logging, routing
✔ No direct client-service access

You already implemented this ✔
Interview line

“API Gateway centralizes routing, security, and load balancing.”

4️⃣ Feign Client (Service → Service) ✅ (MOST COMMON)
Example
@FeignClient(name = "COURSE-SERVICE")
public interface CourseClient {
@GetMapping("/api/courses/{id}")
CourseDto getCourse(@PathVariable Long id);
}

Why use it

✔ No RestTemplate
✔ Clean code
✔ Uses Eureka automatically

Interview line

“Feign provides declarative REST clients with service discovery support.”

5️⃣ WebClient (Reactive, Non-Blocking) ⚡
Example
webClient.get()
.uri("lb://COURSE-SERVICE/api/courses")
.retrieve()
.bodyToMono(CourseDto.class);

Used when

✔ High concurrency
✔ Reactive systems

Interview line

“WebClient enables non-blocking asynchronous service communication.”

6️⃣ Messaging (Kafka / RabbitMQ) 🔥
Flow
Student Service → Kafka → Course Service

Why use it

✔ Asynchronous
✔ Loose coupling
✔ Event-driven systems

Use cases

Notifications

Order processing

Analytics

Interview line

“Message brokers enable event-driven, asynchronous microservices.”

7️⃣ gRPC (High-Performance Binary Communication) 🚀
Features

✔ Faster than REST
✔ Uses Protobuf
✔ Strong typing

Used in

Google

Netflix

Uber

Interview line

“gRPC provides high-performance inter-service communication using Protobuf.”