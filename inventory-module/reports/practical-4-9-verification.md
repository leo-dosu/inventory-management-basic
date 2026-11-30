mkdir -p reports
cat > reports/practical-4-verification.md <<'EOF'
# Practical 4 - Build Verification

- Name: Maduneche Samuel Ezechukwu
- Matric No: F/ND/25/3210337
- Group/Module: Group 3 - inventory-module
- Role: Build Verification and Version Recording (Member 1)

## Versions (from pom.xml and terminal)
- Java: 25.0.5.1 (Temurin)
- Maven: 3.10.2
- Spring Boot: 4.1.2
- Vaadin: 25.3.3

## Build result
mvn clean verify: BUILD SUCCESS, Tests run: 5, Failures: 0, Errors: 0
EOF
cat reports/practical-4-verification.md




# Build and Version Record - Group 3 Inventory Module

Author: Maduneche Samuel Ezechukwu (F/ND/25/3210337), Member 1
Branch: Group_3_Member_1_FND-25-3210337

| Component    | Version                 | Source                    |
|--------------|-------------------------|---------------------------|
| Java (JDK)   | 25.0.5.1 (Temurin LTS)  | java -version, pom.xml    |
| Apache Maven | 3.10.2                  | mvn -v                    |
| Spring Boot  | 4.1.2                   | pom.xml (parent), build   |
| Vaadin       | 25.3.3                  | pom.xml (vaadin.version)  |
| MySQL        | Not yet installed       | To be set up in Practical 6 |
EOF
cat reports/build-versions.md

# Practical 6 - Database Connection Check
- Database: inventory_management (MySQL, localhost:3306)
- User: inventory_app (password supplied through DB_PASSWORD)
- Table confirmed: stock_items (9 columns)
- Application connected: HikariPool-1 start completed
cat >> reports/practical-7-verification.md << 'EOF'
# Practical 7 - Cross-Layer Integration Test
- Created record ORD-9101 through the In stock page
- Confirmed the same record in MySQL (stock_items)
- Edited the record in the UI; MySQL showed items 30 and status Completed

cat >> reports/practical-8-verification.md << 'EOF'
# Practical 8 - Validation and Access Security Test
- Logged-out access redirected to the login page
- Incorrect login rejected
- Valid login opened the In stock page
- New Stock form tested with empty and invalid input (result recorded in report)
EOF


cat >> reports/practical-9-verification.md << 'EOF'
# Practical 9 - Final Verification and Release
- Full test suite passed (mvn clean verify): BUILD SUCCESS
- Application started and the In stock page loaded
- Contribution submitted via Pull Request