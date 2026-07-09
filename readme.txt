sonarqube cloud 执行代码扫描

mvn clean verify org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.token=0fc555de7e19db71b9e1d60f1c38164ffd588faa -Dsonar.region=us -Dsonar.organization=supoman-service -Dsonar.projectKey=supoman-service_jinlink