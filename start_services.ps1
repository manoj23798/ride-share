
Stop-Process -Name "java" -ErrorAction SilentlyContinue

echo "Starting Discovery Service..."
Start-Process -FilePath "mvn" -ArgumentList "spring-boot:run" -WorkingDirectory "backend/discovery-service" -RedirectStandardOutput "discovery.log" -RedirectStandardError "discovery-err.log" -WindowStyle Hidden

echo "Waiting for Discovery (20s)..."
Start-Sleep -Seconds 20

echo "Starting Identity Service..."
Start-Process -FilePath "mvn" -ArgumentList "spring-boot:run" -WorkingDirectory "backend/identity-service" -RedirectStandardOutput "identity.log" -RedirectStandardError "identity-err.log" -WindowStyle Hidden

echo "Starting API Gateway..."
Start-Process -FilePath "mvn" -ArgumentList "spring-boot:run" -WorkingDirectory "backend/api-gateway" -RedirectStandardOutput "gateway.log" -RedirectStandardError "gateway-err.log" -WindowStyle Hidden

echo "Services Triggered. Checking logs..."
