{
  "intent": "Authenticate user to access the application",
  "actions": [
    {
      "intent": "Enter user credentials",
      "actionType": "enter",
      "elements": [
        "Enter Username",
        "Enter Password"
      ]
    },
    {
      "intent": "Choose to remember login session",
      "actionType": "select",
      "elements": [
        "Remember Me"
      ]
    },
    {
      "intent": "Submit login details",
      "actionType": "click",
      "elements": [
        "Login"
      ]
    },
    {
      "intent": "Request password recovery",
      "actionType": "click",
      "elements": [
        "Forgot Password?"
      ]
    }
  ]
}