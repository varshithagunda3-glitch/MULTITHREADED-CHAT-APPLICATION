# MULTITHREADED-CHAT-APPLICATION
*COMPANY* : CODTECH IT SOLUTIONS

*NAME* : VARSHITHA GUNDA

*INTERN ID* : CTISAR18

*DOMAIN* : JAVA PROGRAMMING

*DURATION* : 8 WEEKS

*MENTOR* : NEELA SANTHOSH

*Task Description*

This project implements a Multithreaded Chat Application using Java Sockets that allows multiple users to communicate with each other in real time. The application follows a client–server architecture, where a central server manages connections from multiple clients and broadcasts messages between them.
The program is written as a single Java file containing both server and client logic. When the program is executed with the argument “server”, it starts the chat server. If it is executed without arguments, it runs as a chat client that connects to the server.
The server listens on port 5000 and waits for clients to connect. Whenever a new client connects, the server creates a separate thread to handle that client. This allows multiple clients to communicate simultaneously without interrupting each other.
Each client can send messages to the server. The server then broadcasts the message to all connected clients, allowing everyone in the chat to see messages instantly. This demonstrates the use of multithreading, socket programming, and real-time communication in Java.

How the Application Works

*The server starts and listens for client connections on port 5000.

*When a client connects, the server creates a ClientHandler thread for that user.

*Each client can send messages through the terminal.

*The server receives the message and broadcasts it to all connected clients.

*Clients receive messages in real time through a separate reading thread.

Technologies and Tools Used

*Java Programming Language

*Java Socket Programming (ServerSocket, Socket)

*Multithreading (Thread, Runnable)

*Input/Output Streams (BufferedReader, PrintWriter)

*Visual Studio Code (VS Code) for development and execution

*OUTPUT* :

<img width="1123" height="452" alt="Image" src="https://github.com/user-attachments/assets/1387cc7d-de92-4f72-99ee-0b729e8033e7" />

<img width="1095" height="547" alt="Image" src="https://github.com/user-attachments/assets/d812a599-4108-4a63-8a2a-f1e7208228d6" />
