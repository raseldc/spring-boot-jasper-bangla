# Contributing to Spring Boot JasperReports Bangla

We welcome contributions! Whether it's bug fixes, new features, or documentation improvements, your help is appreciated.

## How to Contribute

### 1. Fork & Clone
```bash
git clone https://github.com/YOUR_USERNAME/spring-boot-jasper-bangla.git
cd spring-boot-jasper-bangla
```

### 2. Create a Branch
```bash
git checkout -b feature/your-feature-name
```

### 3. Make Changes
- Write clear, documented code
- Add comments for complex logic
- Follow existing code style

### 4. Test Your Changes
```bash
mvnw.cmd clean test
mvnw.cmd spring-boot:run
```

### 5. Commit & Push
```bash
git commit -m "Add: description of your changes"
git push origin feature/your-feature-name
```

### 6. Create Pull Request
- Provide clear description
- Link to relevant issues
- Include screenshots if UI changes

## Areas for Contribution

- **Documentation**: Improve README, add examples, fix typos
- **Features**: Add new report templates, more fonts, new endpoints
- **Bugs**: Report and fix issues with Bangla rendering
- **Testing**: Add unit tests, integration tests
- **Optimization**: Improve PDF generation performance
- **Internationalization**: Add support for other complex scripts (Arabic, Thai, Hindi, etc.)

## Code Style

- Follow Java conventions
- Use meaningful variable names
- Add JavaDoc comments for public methods
- Keep lines under 120 characters

## Reporting Issues

When reporting a bug, include:
- Java version: `java -version`
- Spring Boot version (from pom.xml)
- Error message and full stack trace
- Steps to reproduce
- Expected vs actual behavior

## Questions?

Check the README.md troubleshooting section first, then feel free to open an issue.

Thank you for contributing! 🙏

