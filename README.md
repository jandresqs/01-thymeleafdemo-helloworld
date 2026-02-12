# 🚀 Spring Boot Thymeleaf Demo: Hello World 🌍

Welcome to the **Thymeleaf Demo** project! This is a simple Spring Boot application that demonstrates the fundamental concepts of **Thymeleaf** templating, Spring MVC, and form handling. Built with Spring Initializr, this project is perfect for beginners learning how to integrate Thymeleaf with Spring Boot. 🎓

---

## 📁 Project Structure

```
01-thymeleafdemo-helloworld/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── dev/jaqs/thymeleafdemo/
│   │   │       ├── ThymeleafdemoApplication.java       # 🚪 Main Spring Boot entry point
│   │   │       └── controller/
│   │   │           └── HelloWorldController.java       # 🎮 Controller with request mappings
│   │   └── resources/
│   │       └── templates/
│   │           ├── helloworld-form.html                # 📝 Form view (Thymeleaf)
│   │           └── helloworld.html                    # 📄 Result view (Thymeleaf)
│   └── test/
└── pom.xml                                             # 📦 Maven configuration
```

---

## 🧠 Core Concepts Explained

### 1️⃣ **Spring Boot Application** 🚪

```java
@SpringBootApplication
public class ThymeleafdemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(ThymeleafdemoApplication.class, args);
    }
}
```
- `@SpringBootApplication` enables auto-configuration and component scanning.
- The `main()` method launches the embedded Tomcat server and the Spring context.

---

### 2️⃣ **Controller & Request Mappings** 🎮

The `HelloWorldController` defines three handler methods using `@GetMapping` and `@PostMapping`.

```java
@Controller
public class HelloWorldController {
    // ... methods
}
```
- `@Controller` marks the class as a Spring MVC controller capable of handling web requests.

#### 🟢 **GET Mapping – Show Form**
```java
@GetMapping("/showForm")
public String showForm() {
    return "helloworld-form";
}
```
- Returns the logical view name `helloworld-form`.
- Thymeleaf resolves this to `/templates/helloworld-form.html`.

#### 🟢 **GET Mapping – Simple Processing**
```java
@GetMapping("/processForm")
public String processForm() {
    return "helloworld";
}
```
- Returns the `helloworld` view (no data processing).

#### 🟡 **GET Mapping with `HttpServletRequest`**
```java
@GetMapping("/processFormVersionTwo")
public String processFormVersionTwo(HttpServletRequest request, Model model) {
    String studentName = request.getParameter("studentName");
    String message = "Hey my friend from v2! " + studentName.toUpperCase() + "!";
    model.addAttribute("message", message);
    return "helloworld";
}
```
- Uses traditional `HttpServletRequest` to read query parameters.
- Adds attributes to the `Model` object for the view.

#### 🔴 **POST Mapping with `@RequestParam`**
```java
@PostMapping("/processFormVersionThree")
public String processFormVersionThree(@RequestParam("studentName") String studentName, Model model) {
    String message = "Hey my friend from v3! " + studentName.toUpperCase();
    model.addAttribute("message", message);
    return "helloworld";
}
```
- `@RequestParam` binds the `studentName` form field directly to the method parameter.
- Cleaner and more modern approach.
- Uses `POST` method for form submission.

---

### 3️⃣ **Thymeleaf Templates** 📄

Thymeleaf is a modern server-side Java template engine for web and standalone environments. It integrates seamlessly with Spring Boot.

#### 📝 **Form View – `helloworld-form.html`**
```html
<form th:action="@{/processFormVersionThree}" method="POST">
    <input type="text" name="studentName" placeholder="What's your name?"/>
    <input type="submit" value="Submit" />
</form>
```
- `th:action` dynamically generates the URL (context-relative) for form submission.
- `method="POST"` specifies the HTTP method.
- The `name="studentName"` attribute matches the `@RequestParam` in the controller.

#### 📄 **Result View – `helloworld.html`**
```html
Student Name: <span th:text="${param.studentName}"></span>
<br>
The message: <span th:text="${message}"></span>
```
- `${param.studentName}` accesses the request parameter `studentName` (GET request only).
- `${message}` accesses the model attribute added in the controller.
- `th:text` replaces the content of the tag with the evaluated expression.

---

### 4️⃣ **Spring MVC Model** 📦

The `Model` object is used to transfer data from the controller to the view.

```java
model.addAttribute("message", message);
```
- In Thymeleaf, model attributes are accessed using `${attributeName}`.

---

### 5️⃣ **Request Parameter Binding** 🔗

Two approaches are demonstrated:

| Method | Approach | Annotation/Class | Usage |
|--------|----------|------------------|-------|
| `processFormVersionTwo` | Traditional Servlet API | `HttpServletRequest` | `request.getParameter("studentName")` |
| `processFormVersionThree` | Spring MVC binding | `@RequestParam` | `@RequestParam("studentName") String studentName` |

✅ `@RequestParam` is the preferred, type-safe, and cleaner way.

---

### 6️⃣ **GET vs POST** 🔄

| Feature | GET | POST |
|--------|-----|------|
| **Method** | `@GetMapping` | `@PostMapping` |
| **Data Location** | URL query parameter | Request body |
| **Use Case** | Idempotent operations, bookmarks | Form submissions, data changes |
| **Example** | `/processFormVersionTwo?studentName=John` | Hidden in request body |

---

## 🧪 How to Run the Application

1. Clone the repository or unzip the project.
2. Navigate to the project root: `01-thymeleafdemo-helloworld`
3. Run the Spring Boot application:
   ```bash
   ./mvnw spring-boot:run
   ```
4. Open your browser and go to:
    - Form: [http://localhost:8080/showForm](http://localhost:8080/showForm)
    - Submit the form to see the processed result using `processFormVersionThree`.

---

## 📚 What You’ve Learned ✅

- ✅ Setting up a Spring Boot project with Thymeleaf.
- ✅ Creating a `@Controller` with `@GetMapping` and `@PostMapping`.
- ✅ Building a Thymeleaf form with `th:action` and `method="POST"`.
- ✅ Binding form data using `@RequestParam`.
- ✅ Adding data to the `Model` and displaying it with `${...}` and `th:text`.
- ✅ Accessing request parameters directly in Thymeleaf using `${param.*}`.
- ✅ Understanding the difference between GET and POST in Spring MVC.

---

## 🎯 Next Steps

- Explore Thymeleaf fragments, layouts, and expression utilities.
- Add validation with `@Valid` and `BindingResult`.
- Use `@ModelAttribute` to bind form-backing objects.
- Internationalization (i18n) with Thymeleaf messages.

---

## 📖 Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Thymeleaf Official Guide](https://www.thymeleaf.org/documentation.html)
- [Spring MVC Reference](https://docs.spring.io/spring-framework/docs/current/reference/html/web.html)

---

**Happy Coding!** 💻✨  
If you found this guide helpful, give it a ⭐ on GitHub!