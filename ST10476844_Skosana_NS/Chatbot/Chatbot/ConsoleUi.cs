// File: ConsoleUi.cs//

using System;
using System.Collections.Generic;
using System.Text;
using System.IO;
using System.Threading;

namespace Chatbot
{
    public class ConsoleUi
    {
        public void ShowTitle()
        {
            Console.Title = "Cybersecurity Awareness Bot";
            Console.ForegroundColor = ConsoleColor.Cyan;
            Console.WriteLine("----------------------------------------------");
            Console.WriteLine("         CYBERSECURITY AWARENESS BOT          ");
            Console.WriteLine("----------------------------------------------");
            Console.ResetColor();
            Console.WriteLine();
        }

        public void ShowAsciiArt()
        {
            string filePath = Path.Combine(AppDomain.CurrentDomain.BaseDirectory, "assets", "ascii-art.txt");

            if (File.Exists(filePath))
            {
                Console.ForegroundColor = ConsoleColor.Green;
                Console.WriteLine(File.ReadAllText(filePath));
                Console.ResetColor();
                Console.WriteLine();
                return;
            }

            Console.ForegroundColor = ConsoleColor.Green;
            Console.WriteLine("   [ Cybersecurity Awareness Bot ]");
            Console.WriteLine("          ______________");
            Console.WriteLine("         |  STAY SAFE   |");
            Console.WriteLine("         |   ONLINE     |");
            Console.WriteLine("         |______________|");
            Console.ResetColor();
            Console.WriteLine();
        }

        public void ShowWelcomeBanner()
        {
            Console.ForegroundColor = ConsoleColor.Yellow;
            Console.WriteLine("----------------------------------------------");
            Console.WriteLine(" This chatbot helps users learn online safety ");
            Console.WriteLine("----------------------------------------------");
            Console.ResetColor();
            Console.WriteLine();
        }

        public void WriteUserPrompt()
        {
            Console.ForegroundColor = ConsoleColor.White;
            Console.Write("You: ");
            Console.ResetColor();
        }

        public void WriteBotMessage(string message)
        {
            Console.ForegroundColor = ConsoleColor.Cyan;
            Console.Write("Bot: ");

            foreach (char letter in message)
            {
                Console.Write(letter);
                Thread.Sleep(9);
            }

            Console.WriteLine();
            Console.ResetColor();
            Console.WriteLine();
        }

        public void WriteErrorMessage(string message)
        {
            Console.ForegroundColor = ConsoleColor.Red;
            Console.WriteLine($"Bot: {message}");
            Console.ResetColor();
            Console.WriteLine();
        }
    }
}
