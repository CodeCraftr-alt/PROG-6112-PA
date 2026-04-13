
// File: ResponseService.cs//
using System;
using System.Collections.Generic;
using System.Text;




namespace Chatbot
{
    public class ResponseService
    {
        public string GetResponse(string userInput, string userName)
        {
            string input = userInput.ToLower();

            if (input.Contains("how are you"))
            {
                return $"I am doing well, {userName}. I am ready to help you learn about cybersecurity.";
            }

            if (input.Contains("your purpose") || input.Contains("what do you do") || input.Contains("what is your purpose"))
            {
                return "My purpose is to teach users about basic cybersecurity topics and help people stay safe online.";
            }

            if (input.Contains("what can i ask") || input.Contains("help") || input.Contains("topics"))
            {
                return "You can ask me about passwords, phishing, safe browsing, scams, and online safety tips.";
            }

            if (input.Contains("password"))
            {
                return "A strong password should be long, hard to guess, and unique. Try using a mix of uppercase letters, lowercase letters, numbers, and symbols. Do not reuse the same password on every site.";
            }

            if (input.Contains("phishing"))
            {
                return "Phishing is when scammers try to trick you into giving personal information through fake emails, messages, or websites. Always check the sender, links, and spelling before clicking.";
            }

            if (input.Contains("safe browsing") || input.Contains("browsing") || input.Contains("website"))
            {
                return "Safe browsing means visiting trusted websites, checking for secure links, avoiding suspicious downloads, and not entering personal information on websites that look unsafe.";
            }

            if (input.Contains("malware") || input.Contains("virus"))
            {
                return "Malware is harmful software that can damage your device or steal information. Avoid unknown downloads and keep your antivirus and apps updated.";
            }

            if (input.Contains("two factor") || input.Contains("2fa") || input.Contains("multi factor"))
            {
                return "Two-factor authentication adds another check after your password, like a code on your phone. It makes your account safer if someone guesses your password.";
            }

            if (input.Contains("scam") || input.Contains("scams"))
            {
                return "Online scams often create panic or excitement to trick people. Be careful with messages about prizes, urgent banking problems, or requests for private details.";
            }

            if (input.Contains("cybersecurity") || input.Contains("cyber security"))
            {
                return "Cybersecurity is the practice of protecting devices, accounts, and information from online threats such as hackers, scams, malware, and data theft.";
            }

            if (input.Contains("thank you") || input.Contains("thanks"))
            {
                return $"You are welcome, {userName}. I am glad I could help.";
            }

            if (input.Contains("hello") || input.Contains("hi"))
            {
                return $"Hello {userName}. What would you like to know about cybersecurity?";
            }

            if (input.Contains("password reuse") || input.Contains("same password"))
            {
                return "You should not use the same password for different accounts because if one account gets hacked, the others can be hacked too.";
            }

            if (input.Contains("passphrase"))
            {
                return "A passphrase is a long password made from a combination of words. It is usually easier to remember and stronger than a short password.";
            }

            if (input.Contains("password manager"))
            {
                return "A password manager helps you store and create strong passwords safely so that you do not need to remember every password yourself.";
            }

            if (input.Contains("spear phishing"))
            {
                return "Spear phishing is a targeted scam where the attacker uses personal details to make the fake message look more believable.";
            }

            if (input.Contains("smishing"))
            {
                return "Smishing is a phishing attack done through SMS messages. It often tries to trick you into clicking a fake link.";
            }

            if (input.Contains("vishing"))
            {
                return "Vishing is voice phishing where scammers call people and pretend to be trusted organisations to steal private information.";
            }

            if (input.Contains("virus"))
            {
                return "A virus is a harmful program that can spread between files and damage your computer or data.";
            }

            if (input.Contains("worm"))
            {
                return "A worm is malware that can spread by itself across networks without needing much help from the user.";
            }

            if (input.Contains("trojan"))
            {
                return "A Trojan is a malicious program that looks safe or useful but secretly causes harm once installed.";
            }

            if (input.Contains("ransomware"))
            {
                return "Ransomware is malware that locks your files or system and demands money to unlock them.";
            }

            if (input.Contains("spyware"))
            {
                return "Spyware is software that secretly watches what you do on your device and may steal personal information.";
            }

            if (input.Contains("adware"))
            {
                return "Adware is software that displays unwanted adverts and may sometimes track your online activity.";
            }

            if (input.Contains("keylogger"))
            {
                return "A keylogger is a harmful program that records what you type, including passwords and private messages.";
            }

            if (input.Contains("social engineering"))
            {
                return "Social engineering is when attackers trick people into giving away information or access instead of hacking the system directly.";
            }

            if (input.Contains("mfa") || input.Contains("multi-factor authentication"))
            {
                return "Multi-factor authentication adds more security by asking for two or more forms of verification before access is given.";
            }

            if (input.Contains("otp") || input.Contains("one time pin") || input.Contains("one-time pin"))
            {
                return "An OTP is a one-time password or code used for login security. You should never share it with anyone.";
            }

            if (input.Contains("sim swap") || input.Contains("sim swap fraud"))
            {
                return "SIM swap fraud happens when criminals take over your phone number so they can receive your calls, messages, and OTPs.";
            }

            if (input.Contains("suspicious link") || input.Contains("unknown link"))
            {
                return "Suspicious links should not be clicked because they may lead to fake websites, malware, or phishing pages.";
            }

            if (input.Contains("fake website"))
            {
                return "A fake website is designed to look real so that it can trick you into entering your passwords, banking details, or other personal information.";
            }

            if (input.Contains("https"))
            {
                return "HTTPS means the connection to the website is encrypted, but it does not always mean the website itself is trustworthy.";
            }

            if (input.Contains("public wi-fi") || input.Contains("public wifi"))
            {
                return "Public Wi-Fi can be risky because attackers may intercept your data, so avoid sensitive logins unless you are using extra protection.";
            }

            if (input.Contains("vpn"))
            {
                return "A VPN helps protect your internet traffic by encrypting your connection, especially when using public Wi-Fi.";
            }

            if (input.Contains("firewall"))
            {
                return "A firewall helps protect a device or network by blocking unauthorized traffic and controlling what enters or leaves the system.";
            }

            if (input.Contains("antivirus"))
            {
                return "Antivirus software helps detect, block, and remove harmful programs from your computer or device.";
            }

            if (input.Contains("software update") || input.Contains("updates") || input.Contains("update"))
            {
                return "Software updates are important because they fix security weaknesses and help protect your device from known threats.";
            }

            if (input.Contains("patch") || input.Contains("patching"))
            {
                return "A patch is a software fix that repairs bugs or security vulnerabilities in a program or operating system.";
            }

            if (input.Contains("backup") || input.Contains("backups"))
            {
                return "A backup is a copy of your important files that helps you recover your data if something goes wrong.";
            }

            if (input.Contains("cloud backup"))
            {
                return "Cloud backup saves your files online so that you can still recover them even if your device is lost, damaged, or stolen.";
            }

            if (input.Contains("encryption"))
            {
                return "Encryption protects data by changing it into unreadable text that can only be opened with the correct key or password.";
            }

            if (input.Contains("data breach"))
            {
                return "A data breach happens when sensitive information is accessed, stolen, or exposed by unauthorized people.";
            }

            if (input.Contains("identity theft"))
            {
                return "Identity theft happens when someone steals your personal information and uses it to pretend to be you.";
            }

            if (input.Contains("banking scam"))
            {
                return "A banking scam is when criminals pretend to be from a bank to steal your account details, password, PIN, or OTP.";
            }

            if (input.Contains("shopping scam") || input.Contains("online shopping scam"))
            {
                return "A shopping scam uses fake stores or fake deals to trick people into paying for items that do not exist.";
            }

            if (input.Contains("job scam"))
            {
                return "A job scam tricks people with fake job offers in order to steal money or personal information.";
            }

            if (input.Contains("romance scam"))
            {
                return "A romance scam happens when a criminal builds fake trust online and then asks for money or sensitive information.";
            }

            if (input.Contains("qr code scam") || input.Contains("qr scam"))
            {
                return "A QR code scam uses a fake QR code to send you to a harmful website or payment page controlled by criminals.";
            }

            if (input.Contains("usb") || input.Contains("flash drive"))
            {
                return "Unknown USB devices can be dangerous because they may carry malware that infects your computer.";
            }

            if (input.Contains("email attachment") || input.Contains("attachments"))
            {
                return "Email attachments from unknown or unexpected senders should be treated carefully because they may contain malware.";
            }

            if (input.Contains("download") || input.Contains("downloads"))
            {
                return "You should only download files and software from trusted websites or official app stores to reduce the risk of malware.";
            }

            if (input.Contains("app permissions") || input.Contains("permissions"))
            {
                return "App permissions should be checked carefully because some apps ask for access they do not really need, such as your camera or contacts.";
            }

            if (input.Contains("mobile security"))
            {
                return "Mobile security means protecting your phone with updates, safe apps, a screen lock, and careful use of networks.";
            }

            if (input.Contains("screen lock"))
            {
                return "A screen lock helps protect your phone or computer from unauthorized access if it gets lost, stolen, or left unattended.";
            }

            if (input.Contains("biometric") || input.Contains("fingerprint") || input.Contains("face recognition"))
            {
                return "Biometric security uses features like fingerprints or face recognition to help secure devices and accounts.";
            }

            if (input.Contains("cyberbullying"))
            {
                return "Cyberbullying is when someone uses digital platforms to threaten, harass, or embarrass another person online.";
            }

            if (input.Contains("privacy"))
            {
                return "Privacy is about controlling who can see, use, and share your personal information online.";
            }

            if (input.Contains("digital footprint"))
            {
                return "A digital footprint is the record of your online activity, such as posts, searches, comments, and accounts you create.";
            }

            if (input.Contains("social media safety"))
            {
                return "Social media safety means using privacy settings, avoiding oversharing, and being careful about who you trust online.";
            }

            if (input.Contains("catfish") || input.Contains("catfishing"))
            {
                return "Catfishing is when someone uses a fake online identity to trick or manipulate another person.";
            }

            if (input.Contains("safe email"))
            {
                return "Safe email habits include checking the sender, avoiding suspicious links, and not opening unexpected attachments.";
            }

            if (input.Contains("insider threat"))
            {
                return "An insider threat is a security risk that comes from someone inside an organisation, such as an employee or contractor.";
            }

            if (input.Contains("remote work security"))
            {
                return "Remote work security includes using secure Wi-Fi, strong passwords, VPNs, and protecting work information while outside the office.";
            }

            if (input.Contains("shoulder surfing"))
            {
                return "Shoulder surfing is when someone secretly watches your screen or keyboard to steal private information.";
            }

            if (input.Contains("webcam safety"))
            {
                return "Webcam safety includes controlling app permissions, keeping your device updated, and making sure your camera is not accessed without permission.";
            }

            if (input.Contains("cyber attack") || input.Contains("cyberattack"))
            {
                return "A cyber attack is an attempt to damage, steal, or gain unauthorized access to a device, system, or network.";
            }

            if (input.Contains("safe online banking"))
            {
                return "Safe online banking means using official banking apps or websites, avoiding suspicious links, and never sharing your login details or OTP.";
            }

            if (input.Contains("fake giveaway") || input.Contains("giveaway scam"))
            {
                return "A fake giveaway is a scam that tricks people into giving away personal details, login information, or money.";
            }

            if (input.Contains("cyber hygiene"))
            {
                return "Cyber hygiene means following good security habits every day, such as updating software and using strong passwords.";
            }

            if (input.Contains("data privacy"))
            {
                return "Data privacy means keeping personal and sensitive information protected from people who should not have access to it.";
            }

            if (input.Contains("online safety"))
            {
                return "Online safety means protecting yourself on the internet by being careful with websites, messages, passwords, and personal information.";
            }

            if (input.Contains("device security"))
            {
                return "Device security means protecting your computer, laptop, or phone with updates, antivirus, passwords, and safe usage habits.";
            }

            if (input.Contains("browser security"))
            {
                return "Browser security involves keeping your browser updated, avoiding unsafe extensions, and being careful about the websites you visit.";
            }

            if (input.Contains("fake profile"))
            {
                return "A fake profile is an online account made to pretend to be someone else in order to trick people.";
            }

            if (input.Contains("online fraud"))
            {
                return "Online fraud is any dishonest activity on the internet that is meant to steal money, information, or access.";
            }

            if (input.Contains("cyber crime") || input.Contains("cybercrime"))
            {
                return "Cybercrime is crime that is carried out using computers, digital devices, or the internet.";
            }

            if (input.Contains("secure login"))
            {
                return "A secure login should use a strong password and extra protection like two-step verification where possible.";
            }

            if (input.Contains("personal information"))
            {
                return "Personal information includes details like your full name, ID number, phone number, address, and banking information, which should be protected carefully.";
            }

            if (input.Contains("online threat"))
            {
                return "An online threat is any danger on the internet that could harm your device, information, money, or privacy.";
            }

            if (input.Contains("information security"))
            {
                return "Information security is the protection of data and systems from unauthorized access, damage, or theft.";
            }

            if (input.Contains("safe password storage"))
            {
                return "Safe password storage means keeping passwords in a trusted password manager instead of writing them in unsafe places.";
            }

            if (input.Contains("phone scam"))
            {
                return "A phone scam is when criminals call or message people pretending to be trusted companies so they can steal information or money.";
            }

            if (input.Contains("email scam"))
            {
                return "An email scam is a fake email meant to trick you into clicking a bad link, opening malware, or giving away personal information.";
            }

            return "I did not fully understand that question. Please try asking about passwords, phishing, safe browsing, scams, or online safety.";
        }
    }
}
