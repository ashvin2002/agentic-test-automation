{
  "intent": "Complete a product order by providing customer details and order specifications.",
  "actions": [
    {
      "intent": "Enter customer personal details",
      "actionType": "enter",
      "elements": [
        "First Name:",
        "Last Name:"
      ]
    },
    {
      "intent": "Enter customer shipping address",
      "actionType": "enter",
      "elements": [
        "Address:",
        "City:",
        "State:",
        "Zip Code:"
      ]
    },
    {
      "intent": "Set order logistics and payment",
      "actionType": "select",
      "elements": [
        "Order Date:",
        "Shipping Method:",
        "Credit Card",
        "PayPal",
        "Bank Transfer"
      ]
    },
    {
      "intent": "Manage order items",
      "actionType": "click",
      "elements": [
        "Add Item",
        "Remove Item"
      ]
    },
    {
      "intent": "Finalize the order process",
      "actionType": "confirm",
      "elements": [
        "Submit Order",
        "Cancel"
      ]
    },
    {
      "intent": "Access application menus",
      "actionType": "click",
      "elements": [
        "File",
        "Edit",
        "View",
        "Insert",
        "Format",
        "Tools",
        "Table",
        "Data",
        "Window",
        "Help"
      ]
    }
  ]
}