# Nested Group Chat

A unique group chat program that allows users to create Reddit-like threads for better organization of different conversation topics.

## The Problem

In group chats with lots of people, it's common to have multiple different conversations happening at once. People are trying to send their own updates, reply to others, read other's stories, and read the replies of other people's stories. In an ordinary, linear group chat, it can be difficult to understand what's going on.

## How It Works

My proposed solution is to combine normal group chat features with Reddit-like threads. When people are sending short, simple messages, they can use the group chat like a normal one. But if someone is trying to send a longer story or an update about their life, they can create a thread.
Threads will appear in a separate page from the main group chat. At the top will be the post in focus (by the thread's creator) and under it will be all the replies. This allows for better organization of group chats.

![System diagram](docs/system-diagram.png)

### MVP Scope

For the MVP, I will be creating a local group chat program with my nested threads idea added to it. Upon running the program, you will be able to log into an account to send messages through (for testing) and then view the entire group chat's history thanks to the JSON storage. You will be able to send messages, create threads, and reply in threads.

For the MVP, I created a local group chat program with my nested threads idea. Upon running the program, you can create/log into an account and can send messages to the group chat. You can also create and reply to threads. All of the messages sent will be saved thanks to JSON storage.
Note that the password system was not part of the MVP but has been added anyway.

## Future Plans

In the future, I plan to create a network system to make the program actually work as a group chat with different members using it simultaneously. More features such as sending images, audio recordings, videos, as well as threads inside threads and more will be added.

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

1. Copy the URL from GitHub
2. Open IntelliJ IDEA and select Clone Repository
3. Paste the URL into the URL slot and choose a directory to store it.
4. With IntelliJ in focus, go to File > Project Structure > Libraries and click the + button.
5. In the little New Project Library dropdown, choose From Maven...
6. Paste "com.google.code.gson:gson:2.14.0" into the search bar. Tick the Download To checkbox and make sure the path is set to the lib folder inside the project.
7. Click OK to download the gson, then click apply in the project structure window.
8. Make sure that the src folder is marked as the Source Root.
9. Run Main.java and try it out.

### Example Run
1. Launch the program, enter the username "Alex" and set a password like "password". This creates a new account.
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