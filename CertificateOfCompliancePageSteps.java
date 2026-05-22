{
  "intent": "Update user profile information and personal preferences",
  "actions": [
    {
      "intent": "Enter user personal details",
      "actionType": "enter",
      "elements": [
        "First Name",
        "Last Name",
        "Email"
      ]
    },
    {
      "intent": "Choose user role",
      "actionType": "select",
      "elements": [
        "Role"
      ]
    },
    {
      "intent": "Configure account preferences",
      "actionType": "select",
      "elements": [
        "Receive Notifications",
        "Dark Mode"
      ]
    },
    {
      "intent": "Select preferred language",
      "actionType": "select",
      "elements": [
        "English",
        "Spanish",
        "French"
      ]
    },
    {
      "intent": "Confirm profile changes",
      "actionType": "click",
      "elements": [
        "Save Changes"
      ]
    },
    {
      "intent": "Discard changes",
      "actionType": "click",
      "elements": [
        "Cancel"
      ]
    }
  ]
}