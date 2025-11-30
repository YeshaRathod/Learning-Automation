Feature: Verify dropdown 

Scenario:
Verify dropdown by choosing value

	Given I am opening chromebrowser and enter URL "https://tutorialsninja.com/demo/index.php?route=product/category&path=20_27"
	When I am clicking on dropdown and select "Name (Z - A)" from dropdown
	Then it should open that page