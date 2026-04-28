import socket
import threading

clients = []

def handle_client(client):
    while True:
        try:
            msg = client.recv(1024)
            broadcast(msg, client)
        except:
            clients.remove(client)
            client.close()
            break

def broadcast(msg, sender):
    for client in clients:
        if client != sender:
            client.send(msg)

server = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
server.bind(("0.0.0.0", 9999))
server.listen()

print("Server started...")

while True:
    client, addr = server.accept()
    print(f"Connected: {addr}")
    clients.append(client)
    threading.Thread(target=handle_client, args=(client,)).start()