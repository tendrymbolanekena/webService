# JavaRabbit — Dépendances et installation

## 1. Packages Java (JAR)

Télécharger les bibliothèques suivantes et les placer dans `JavaRabbit/lib/`.

| Bibliothèque | Version | Rôle |
|---|---|---|
| amqp-client | 5.36.0 | Communication avec RabbitMQ |
| slf4j-api | 1.7.36 | API de journalisation |
| slf4j-simple | 1.7.36 | Affichage des logs |

### Liens de téléchargement

- [amqp-client-5.36.0.jar](https://repo1.maven.org/maven2/com/rabbitmq/amqp-client/5.36.0/amqp-client-5.36.0.jar)
- [slf4j-api-1.7.36.jar](https://repo1.maven.org/maven2/org/slf4j/slf4j-api/1.7.36/slf4j-api-1.7.36.jar)
- [slf4j-simple-1.7.36.jar](https://repo1.maven.org/maven2/org/slf4j/slf4j-simple/1.7.36/slf4j-simple-1.7.36.jar)

## 2. Packages Python

Pour installer la bibliothèque Pika :

```bash
pip install pika
```

Avec un environnement virtuel :

```bash
python3 -m venv venv
source venv/bin/activate
pip install pika
```

Vérification :

```bash
pip show pika
```

## 3. Installer RabbitMQ avec Docker

Télécharger l'image :

```bash
docker pull rabbitmq:4-management
```

Démarrer RabbitMQ :

```bash
docker run -d \
  --name rabbitmq \
  -p 5672:5672 \
  -p 15672:15672 \
  rabbitmq:4-management
```

### Ports utilisés

| Port | Utilisation |
|---|---|
| 5672 | Communication AMQP |
| 15672 | Interface d'administration Web |

Interface : http://localhost:15672

Identifiants par défaut :

- Username : `guest`
- Password : `guest`

## 4. Structure du projet JavaRabbit

```text
JavaRabbit/
│
├── lib/
│   ├── amqp-client-5.36.0.jar
│   ├── slf4j-api-1.7.36.jar
│   └── slf4j-simple-1.7.36.jar
│
├── src/
│   ├── javarabbit/
│   │   ├── RabbitConfig.java
│   │   ├── RabbitConnection.java
│   │   └── RabbitProducer.java
│   │
│   └── TestProducer.java
│
├── bin/
└── JavaRabbit.jar
```

## 5. Compilation et exécution

### Compilation

```bash
javac -cp "lib/*" -d bin \
  src/javarabbit/*.java \
  src/TestProducer.java
```

### Exécution

```bash
java -cp "bin:lib/*" TestProducer
```

### Création du JAR

```bash
jar cf JavaRabbit.jar -C bin .
```

Attention : `JavaRabbit.jar` n'inclut pas automatiquement les trois dépendances externes.

## pika 

```bash
 sudo apt update && sudo apt install python3-requests python3-qrcode python3-pil

sudo python3 -m pip install pika --break-system-packages

python3 -m pip show pika

python3 -m pip install pika "qrcode[pil]" --break-system-packages
```