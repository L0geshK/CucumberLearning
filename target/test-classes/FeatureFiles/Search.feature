Feature:Search prodouct 

@smoke
Scenario: Search the product 
Given i need find the book 
When i search book for "400 days" book
Then book name should be displayed

@regression
Scenario: Search the product 
Given i need find the book 
When i search book for "Harry potter " book
Then book name should be displayed

@prod @smoke
Scenario: Search the product 
Given i need find the book 
When i search book for "Demon slayer" book
Then book name should be displayed

