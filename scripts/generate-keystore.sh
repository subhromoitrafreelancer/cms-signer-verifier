#!/bin/bash
set -e
KEYSTORE=./keystore.pfx
PASSWORD=demo123

# Generate private key
openssl genrsa -out private_key.pem 2048

# Generate self-signed certificate
openssl req -new -x509 -key private_key.pem -out certificate.crt -days 365 -subj "/CN=Subhro/O=Dataharmoni/OU=Tech"

# Create PKCS#12 keystore
openssl pkcs12 -export -out $KEYSTORE -inkey private_key.pem -in certificate.crt -password pass:$PASSWORD -name 1

echo "Keystore generated at $KEYSTORE with password '$PASSWORD' and alias '1'"
