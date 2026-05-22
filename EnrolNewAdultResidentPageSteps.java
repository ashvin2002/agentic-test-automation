{
  "intent": "Send a leave request message",
  "actions": [
    {
      "intent": "Enter the subject of the request",
      "actionType": "enter",
      "elements": [
        "Demande de congé"
      ]
    },
    {
      "intent": "Enter the message content",
      "actionType": "enter",
      "elements": [
        "Je souhaite poser un congé du 10 au 15 mai. Merci."
      ]
    },
    {
      "intent": "Confirm and send the request",
      "actionType": "click",
      "elements": [
        "Envoyer"
      ]
    },
    {
      "intent": "Cancel the operation",
      "actionType": "click",
      "elements": [
        "Annuler"
      ]
    }
  ]
}