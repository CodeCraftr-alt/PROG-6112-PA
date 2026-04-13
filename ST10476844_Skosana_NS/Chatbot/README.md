# Cybersecurity Awareness Chatbot

This is my Part 1 console chatbot for the PROG6221 POE. The chatbot gives basic cybersecurity awareness tips and responds to simple questions from the user.

## What the program does

- Plays a short WAV voice greeting when the program starts.
- Displays an ASCII art cybersecurity logo.
- Asks the user for their name and uses it in the conversation.
- Answers basic questions about passwords, phishing, safe browsing, scams, malware, and two-factor authentication.
- Handles empty or unclear input with a friendly default message.
- Uses console colours and a small typing effect to make the chat easier to read.

## How to run it

1. Open the `Chatbot` folder in Visual Studio.
2. Make sure the `assets` folder contains:
   - `greeting.wav`
   - `ascii-art.txt`
3. Run the project.

You can also run it from the terminal:

```powershell
cd Chatbot
dotnet run
```

## Questions to try

```text
How are you?
What is your purpose?
What can I ask you about?
Tell me about passwords
What is phishing?
How can I browse safely?
What is two-factor authentication?
exit
```

