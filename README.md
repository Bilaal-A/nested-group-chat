# Nested Group Chat

A unique group chat program that allows users to create Reddit-like threads for better organization of different conversation topics.

## The Problem

In group chats with lots of people, it's common to have multiple different conversations happening at once. People are trying to send their own updates, reply to others, read other's stories, and read the replies of other people's stories. In an ordinary, linear group chat, it can be difficult to understand what's going on.

## How It Works

My proposed solution is to combine normal group chat features with Reddit-like threads. When people are sending short, simple messages, they can use the group chat like a normal one. But if someone is trying to send a longer story or an update about their life, they can create a thread.
Threads will appear in a separate page from the main group chat. At the top will be the post in focus (by the thread's creator) and under it will be all the replies. This allows for better organization of group chats.

![System diagram](docs/system-diagram.png)

### MVP Scope

For the MVP, I will be creating a local group chat program with my nested threads idea added to it. Upon running the program, you will be able to login to a account to send messages through (for testing) and then view the entire group chat's history thanks to the JSON storage. You will be able to send messages, create threads, and reply in threads.

## Future Plans

Once the MVP is complete, I plan to create a network This additions will further shape this project into a real group chat application. Afterwards, you can expect more features such as sending images, audio recordings, videos, threads inside threads, and more.
Creating a login system was not in the MVP but it has been accomplished. 

## Tech Stack

- **Languages:** Java
- **Libraries:**
	- Swing
	- JSON (used Gson)
- **External Tool:** GitHub

## Setup

Requirements:
- JDK 27
- IntelliJ IDEA

1. Clone the repo
2. Download gson-2.14.0.jar from https://mvnrepository.com/artifact/com.google.code.gson/gson/2.14.0 and put it in a 'lib' folder in the project root.
3. In IntelliJ, select the jar and add it to the module.
4. In File > Project Structure > Project, set the SDK to JDK 27. If it isn't listed, open the SDK dropdown, choose Download JDK, select version 27, and click Download.
5. Mark the 'src' as Sources Root
6. Run 'Main'

### Example Run
1. Launch the program, enter the username "alex" and set a password like "password". This creates a new account.
2. In the chat, type "Hello everyone" and click Send. Your message should appear in the feed.
3. Click View Threads, type "I prefer DC to Marvel and here's why..." and click Create Thread.
4. Type a reply and click Reply. It will appear under the post.
5. Close and reopen the program. All of your messages, threads, and replies will still be there.

## Roadmap
- [x] Local group chat with JSON storage
- [x] Threads with replies
- [x] Username/password login
- [ ] Network (multiple users)
- [ ] Images, audio, and video messages
- [ ] Threads inside threads
- [ ] Improved password system (hashed)

## Demo
https://youtu.be/C4UwH3yZTSA