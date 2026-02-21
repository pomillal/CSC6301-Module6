## Alert System
In Module 4 an Alert System Java application was created to allow notifications to be sent to a user by Email or SMS. In Module 5 WhatsApp notifications were added. For Module 6 files from both modules are uploaded to this repository with a README to provide more information.

## Prerequisites
To run this program you will need to have Java downloaded. 

## Architecture Overview
This project uses composition instead of inheritance which allows for mediums to be swapped at runtime.
Composition increases flexibility by following the open/closed principle where the medium is open for extension but closed for modification.

## Quick Start
1) clone the repository
- in the terminal git clone https://github.com/pomillal/CSC6301-Module6.git
2) In the command line type "javac AlertSystemTest.java" to compile the test file
3) In the command line type "java AlertSystemTest.java" to run the test file
	You should see 

	"Sending email message: You are now receiving email messages
	Sending SMS message: You are now receiving SMS messages
	[WhatsApp] Sending message: You are now receiving WhatsApp messages
	Message Log:
	You are now receiving email messages
	You are now receiving SMS messages
	You are now receiving WhatsApp messages"

	printed in the terminal. This demonstrates that the program ran as expected
    
## Adding a New Notification Medium
1) create a new class that implements NotificationMedium
2) override send (String message)  
3) set it using alertSystem.setMedium(yourNewMediumHere()):
4) no changes required to AlertSystem.java
