### Milestone 2: (Add Request Behavior, Edit Mode Login Improvements)
##### NewOrderController:
- Added function selectText(Boolean)->void: sets focus to Title or Name fields based on which tab initialized the Controller
##### Controller:
- Call the selectText() function for NewOrderController for both Customer and Title tabs
##### ConfirmBox:
- For displayWithPassword only: add error Label to display above Yes and No buttons, with the error set to not visible by default and have the mismatched password event set the error to visible

### Milestone 3: (Historical Data, Flag Toggle)
##### Controller:
- Changed the factory that creates the checkboxes in the Flagged column to be disabled by default, but also added into an ArrayList; one which is also used in the updateButtonStates() function to change the boxes state when the view/edit mode is changed
- Duplicated the titleNumberRequestsText field and getNumberRequests() function, and using the duped function to instead count entries from a more expansive order SQL structure, which was ported from PreviousCustomersController
##### Sample.fxml:
- Added new entry for the duplicated titleNumberRequestsText below the original

### Milestone 4: (New Customer Fields)
- Added LocalDate to Customer.java to facilitate the DateCreated and DateLastFlagged
- Added DateCreated and DateLastFlagged to CreateDB.java (mostly unneeded, but works to create a fresh DB from nothing)
- Added DateCreated and DateLastFlagged to Controller.java, including SQL commands and Customer.java calls
- Added ConvertCustomers function to CreateDB.java that was used to add the extra DateCreated and DateLastFlagged columns into the Customers table
  - Replaced test DerbyDB with new one that includes new columns
- Added customerDateCreatedText and customerDateLastFlaggedText to sample.fxml, with setText function calls in Controller.java
- Added customerDateCreatedColumn and customerDateLastFlaggedColumn to sample.fxml, with CellFactory stuff assisting from Controller.java
- Added DateCreated to NewCustomerController.java, automatically filling it in with the current date on submission
- Changed Controller.handleMarkDelinquent() to also set the DateLastFlagged when setting Delinquency
  - Made sure to refresh table on setting Delinquency, but it does result in the Customer no longer being selected.
  - (Note: there is another bug, unrelated to my efforts, where the "Delinquent" text on the right is toggled with the button, instead of being related to the currently selected customer.<br>To fix this, you would need to, any time the text on the right is set, set the Delinquent text alongside the rest, instead of having it set via the Delinquent toggle itself.)
- (Final note: the new Date fields aren't in the search at all, though they can be sorted through just fine.)
