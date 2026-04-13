// File: Chatbot.cs//

using Chatbot;
using System;

namespace Chatbot
{
    public class Chatbot
    {
        private readonly ResponseService _responseService;
        private readonly ConsoleUi _consoleUi;
        private readonly AudioPlayer _audioPlayer;

        public Chatbot()
        {
            _responseService = new ResponseService();
            _consoleUi = new ConsoleUi();
            _audioPlayer = new AudioPlayer();
        }

        public void Start()
        {
            _consoleUi.ShowTitle();
            _audioPlayer.PlayGreeting();
            _consoleUi.ShowAsciiArt();
            _consoleUi.ShowWelcomeBanner();

            string userName = AskUserName();

            _consoleUi.WriteBotMessage($"Hi {userName}, welcome to the Cybersecurity Awareness Bot.");
            _consoleUi.WriteBotMessage("You can ask me about passwords, phishing, safe browsing, or general chatbot questions.");
            _consoleUi.WriteBotMessage("Type 'exit' when you want to close the program.");

            RunConversation(userName);
        }

        private string AskUserName()
        {
            while (true)
            {
                _consoleUi.WriteBotMessage("Before we begin, what is your name?");
                _consoleUi.WriteUserPrompt();
                string? input = Console.ReadLine();

                if (!string.IsNullOrWhiteSpace(input))
                {
                    return input.Trim();
                }

                _consoleUi.WriteErrorMessage("Please enter your name so I can personalise the chat.");
            }
        }

        private void RunConversation(string userName)
        {
            bool isRunning = true;

            while (isRunning)
            {
                _consoleUi.WriteUserPrompt();
                string? userInput = Console.ReadLine();

                if (string.IsNullOrWhiteSpace(userInput))
                {
                    _consoleUi.WriteErrorMessage("I did not catch that. Please type a question.");
                    continue;
                }

                string cleanedInput = userInput.Trim();

                if (cleanedInput.Equals("exit", StringComparison.OrdinalIgnoreCase))
                {
                    _consoleUi.WriteBotMessage($"Goodbye, {userName}. Stay safe online.");
                    isRunning = false;
                    continue;
                }

                string response = _responseService.GetResponse(cleanedInput, userName);
                _consoleUi.WriteBotMessage(response);
            }
        }
    }
}
