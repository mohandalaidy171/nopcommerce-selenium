# 🔍 NopCommerce Automation Testing Project

This is a complete **Automation Testing** project for [https://demo.nopcommerce.com](https://demo.nopcommerce.com), designed to showcase core QA skills using **Java**, **Selenium WebDriver**, **TestNG**, and **Allure Reports**.

---

## 📌 Project Features

### 🧪 Test Scenarios Covered:

✅ Login  
- With valid credentials  
- With invalid credentials

✅ Logout

✅ Register (Sign Up)  
- With valid data  
- With existing email  
- With mismatched confirmation password

✅ Add to Cart  
- Add a product to the cart  
- Verify that product name, price, and quantity are correct  
- Total = price × quantity

✅ Search Functionality  
- Search for items using valid keywords  
- Handle 'not found' scenarios

---

## 🧰 Tools & Technologies Used

| Tool              | Purpose                         |
|------------------|----------------------------------|
| Java              | Main programming language       |
| Selenium WebDriver| Browser automation              |
| TestNG            | Test framework                  |
| Apache POI        | Data-Driven testing with Excel  |
| Allure Report     | Advanced test reporting         |
| Maven             | Dependency management           |
| GitHub            | Version control                 |

---

## 📊 Data-Driven Testing
- Test data for login and registration scenarios are stored in Excel files.  
- Tests read dynamic data using **Apache POI** library.

---

## 📈 Allure Report Sample
> Run the following command to generate Allure report:
```bash
allure serve allure-results
