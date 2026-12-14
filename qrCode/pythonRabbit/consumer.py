
import os
import pika
import qrcode


BASE_DIR = "/usr/local/cdn/patient"


def creer_qrcode(patient_id):
   
    url_patient = f"http://192.168.1.72:8083/patient/{patient_id}"

   
    qr = qrcode.QRCode(
        version=1,
        error_correction=qrcode.constants.ERROR_CORRECT_H,
        box_size=10,
        border=4
    )

    qr.add_data(url_patient)
    qr.make(fit=True)

    img = qr.make_image(
        fill_color="black",
        back_color="white"
    )


    dossier = os.path.join(
        BASE_DIR,
        str(patient_id),
        "qrcode"
    )

    os.makedirs(dossier, exist_ok=True)


    image_path = os.path.join(
        dossier,
        f"{patient_id}-patient.jpg"
    )

    img.convert("RGB").save(
        image_path,
        format="JPEG",
        quality=95
    )

    print(f"QR Code du patient {patient_id} créé : {image_path}")



def recevoir_message(ch, method, properties, body):


    message = body.decode("utf-8").strip()

    print("Message reçu :", message)


    if not message.isdigit():
        print("ID patient invalide :", message)
        ch.basic_ack(delivery_tag=method.delivery_tag)
        return

    patient_id = message

    try:
        creer_qrcode(patient_id)

        ch.basic_ack(delivery_tag=method.delivery_tag)

    except Exception as e:
        print("Erreur lors de la création du QR Code :", e)

        # Remettre le message dans la queue pour un nouvel essai
        ch.basic_nack(
            delivery_tag=method.delivery_tag,
            requeue=True
        )


# Connexion à RabbitMQ
connection = pika.BlockingConnection(
    pika.ConnectionParameters(
        host="localhost",
        port=5672,
        credentials=pika.PlainCredentials("guest", "guest")
    )
)

channel = connection.channel()

channel.queue_declare(
    queue="commandes",
    durable=True
)

channel.basic_consume(
    queue="commandes",
    on_message_callback=recevoir_message,
    auto_ack=False
)

print("En attente des IDs patients...")

try:
    channel.start_consuming()

except KeyboardInterrupt:
    print("\nArrêt du consommateur...")
    channel.stop_consuming()
    connection.close()
