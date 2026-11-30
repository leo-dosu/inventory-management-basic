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