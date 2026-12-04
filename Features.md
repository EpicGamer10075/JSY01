Review main readme.md for WBS.</br>
Text in _Italics_ is added on top of the original details about the tasks.
</br></br>

1. Add Request behavior (SHOULD) _COMPLETE, Milestone 2_ </br>
- From the Customer View:
  - When “Add Request” is clicked, the request pane should open. _(Previously done)_
  - The cursor should automatically move to the Title field.
  - All existing text in the Title field should automatically be highlighted.
- From the Title View:
  - When “Add Request” is clicked, the request pane should open. _(Previously done)_
  - The cursor should automatically move to the Customer field, which is the current default.
  - All existing text in the Customer field should automatically be highlighted.
The Customer field should also automatically suggest matching customer names as the user types. The match should work as long as the customer's name contains the typed string. Essentially, we should take the existing search/autocomplete functionality used for Title selection and add similar functionality to Customer selection.
I think we can handle the Add Request behavior by tracking which tab is currently selected and passing that information into the function that opens the pane:
- If the Customer tab is selected → focus/highlight Title.
- If the Title tab is selected → focus/highlight Customer.  
</br>

2. Undo button (COULD) </br>
The project sponsor wants an Undo button located near the Edit/View mode buttons.  
He only requested the ability to undo the most recent action, so we should not need to build a full undo history. We will likely just need to temporarily store the last action and provide a way to reverse it.
</br>

3. Add Tag Request button (MUST) _COMPLETE, Milestone 2_ </br>
The project sponsor wants us to investigate what the existing “Add Tag Request” button actually does.
- _Opens a pane much like the normal Add Request feature, and intends to function as a special type of request that dynamically updates with titles when they are given said tags._
- _Extra info about this feature is in the "README (old).md" file, at Version 5.4_
</br>

5. Edit Mode login improvements (COULD) _COMPLETE, Milestone 2_ </br>
When logging into Edit Mode:  
- The application should notify the user if Caps Lock is enabled. _(No consistent way to keep track of CAPS lock while the program is running, so fail.)_
- If the login fails, a popup should explain why. In most cases, this will probably just say something along the lines of “Password was incorrect.”
</br>

5. Main search bar (WISH) </br>
The project sponsor wants a double-click inside the main search bar to clear the current search/results.  
</br>

6. Historical customer and title data (COULD) _COMPLETE, Milestone 3_ </br>
The project sponsor wants the application to begin preserving historical request data.  
For each customer, we should retain:
- Previous title requests.
- The date of each request.  
For each title, we should retain:
- Previous customers who requested it.
- The date of those requests.
- The number of times the title has been requested over time.
This will probably require some database changes, so we should discuss the best way to structure the historical data before implementing it.</br>
_All the data was already kept track of, and most of it was already displayed, but I did add the Total Request count for a title just below the Current Request count._
</br>

7. Flag toggle in View Mode (MUST) _COMPLETE, Milestone 3_ </br>
The Flag toggle should be disabled while the application is in View Mode.  
Ideally:
- It should not be clickable.
- It should also appear grayed out or otherwise visually disabled. _(Not possible without changing the checkboxes' entire visual design)_ 
</br>

8. New Customer fields (COULD) _COMPLETE, Milestone 4_ </br>
Two new fields need to be added to the Customer data:
- Creation Date — automatically populated whenever a new customer is created.
- Last Flagged Date — stores the most recent date that customer was flagged.
