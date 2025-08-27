# CMS Signer & Verifier

A simple Java 17+ project using Javalin and BouncyCastle to:
- Sign JSON payloads into CMS/PKCS#7 packages
- Verify CMS packages and return detailed verification results

## Requirements
- Java 17+
- Maven 3+
- OpenSSL (to generate dev keystore)

## Setup

### 1. Generate Dev Keystore
Change the values in the script to customize it.

```bash
cd scripts
./generate-keystore.sh
```
This creates `keystore.pfx` in the project root.

### 2. Configure
Edit `config.properties` as per the values set in the above step.
```properties
keystore.path=./keystore.pfx
keystore.password=changeit
keystore.alias=1
```

### 3. Run
```bash
mvn clean compile exec:java
```

Server starts at: `http://localhost:7070`

### 4. Test APIs

#### Sign JSON
```bash
curl -X POST http://localhost:7070/sign -H "Content-Type: application/json" -d '{"hello":"world"}'
```

#### Verify CMS
```bash
curl -X POST http://localhost:7070/verify -H "Content-Type: application/json" -d '{"cms":"<paste-Base64-CMS>"}'
```

#### Example Input for `/sign`

    {
        "hello": "world",
        "status": true,
        "cpa": 10.90
    }

#### Example Output from `/verify`

    {
    "signatureValid": true,
    "payload": "{\n  \"hello\": \"world\",\n  \"status\": true,\n  \"cpa\": 10.90\n}",
    "certificate": {
        "subject": "OU=Tech, O=Dataharmoni, CN=Subhro",
        "validFrom": "Wed Aug 27 16:53:38 IST 2025",
        "issuer": "OU=Tech, O=Dataharmoni, CN=Subhro",
        "validTo": "Thu Aug 27 16:53:38 IST 2026"
     }
    }

