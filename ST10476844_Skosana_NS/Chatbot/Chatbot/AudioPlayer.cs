// File: AudioPlayer.cs//

using System;
using System.IO;
using System.Media;


namespace Chatbot
{
    public class AudioPlayer
    {
        public void PlayGreeting()
        {
            try
            {
                string filePath = Path.Combine(AppDomain.CurrentDomain.BaseDirectory, "assets", "greeting.wav");

                if (File.Exists(filePath))
                {
                    using SoundPlayer player = new SoundPlayer(filePath);
                    player.PlaySync();
                }
            }
            catch
            {
                Console.WriteLine("Bot: Voice greeting could not be played, but the program will continue.");
                Console.WriteLine();
            }
        }
    }
}
