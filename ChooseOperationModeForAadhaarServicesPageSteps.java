{
  "intent": "Complete and submit the application form",
  "actions": [
    {
      "intent": "Enter personal identification details",
      "actionType": "enter",
      "elements": [
        "First Name",
        "Last Name",
        "Email"
      ]
    },
    {
      "intent": "Choose country of residence",
      "actionType": "select",
      "elements": [
        "Country"
      ]
    },
    {
      "intent": "Select gender",
      "actionType": "select",
      "elements": [
        "Male",
        "Female"
      ]
    },
    {
      "intent": "Verify agreement to terms and conditions",
      "actionType": "select",
      "elements": [
        "I agree to the Terms and Conditions"
      ]
    },
    {
      "intent": "Submit the application",
      "actionType": "click",
      "elements": [
        "Submit"
      ]
    }
  ]
}