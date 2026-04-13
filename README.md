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


## References

Microsoft. (n.d.) Tutorial: Create a .NET console application. Microsoft Learn. Available at: https://learn.microsoft.com/en-us/dotnet/core/tutorials/create-console-app
 (Accessed: 20 March 2026).

Microsoft. (n.d.) Create methods in C# console applications (Get started with C#, Part 5). Microsoft Learn. Available at: https://learn.microsoft.com/en-us/training/paths/get-started-c-sharp-part-5/
 (Accessed: 19 March 2026).

Microsoft. (n.d.) SoundPlayer Class (System.Media). Microsoft Learn. Available at: https://learn.microsoft.com/en-us/dotnet/api/system.media.soundplayer?view=windowsdesktop-9.0
 (Accessed: 18 March 2026).

Microsoft. (n.d.) SoundPlayer Class - Windows Forms. Microsoft Learn. Available at: https://learn.microsoft.com/en-us/dotnet/desktop/winforms/controls/soundplayer-class
 (Accessed: 17 March 2026).

Microsoft. (n.d.) Learn C# - free tutorials, courses, videos, and more. .NET. Available at: https://dotnet.microsoft.com/en-us/learn/csharp
 (Accessed: 16 March 2026).

National Institute of Standards and Technology (NIST). (n.d.) Phishing. Available at: https://www.nist.gov/itl/smallbusinesscyber/guidance-topic/phishing
 (Accessed: 15 March 2026).

National Institute of Standards and Technology (NIST). (2023) NIST Phish Scale User Guide. Available at: https://www.nist.gov/publications/nist-phish-scale-user-guide
 (Accessed: 14 March 2026).

Cybersecurity and Infrastructure Security Agency (CISA). (2021) Avoiding social engineering and phishing attacks. Available at: https://www.cisa.gov/news-events/news/avoiding-social-engineering-and-phishing-attacks
 (Accessed: 13 March 2026).

Cybersecurity and Infrastructure Security Agency (CISA). (n.d.) Recognize and report phishing. Available at: https://www.cisa.gov/secure-our-world/recognize-and-report-phishing
 (Accessed: 11 March 2026).

Cybersecurity and Infrastructure Security Agency (CISA). (n.d.) Malware, phishing, and ransomware. Available at: https://www.cisa.gov/topics/cyber-threats-and-advisories/malware-phishing-and-ransomware
 (Accessed: 09 March 2026).
