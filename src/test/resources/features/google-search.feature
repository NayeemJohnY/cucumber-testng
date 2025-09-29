Feature: Google Search
    Background:
        Given I open the Chrome browser
        And I navigate to "https://www.google.com"
    
    Scenario Outline: Search for different terms
        When I enter "<searchTerm>" in the search box
        And I submit the search
        Then the page title should contain "<expectedTitle>"
    
        Examples:
            | searchTerm   | expectedTitle  |
            | OpenAI       | OpenAI         |
            | Selenium     | Selenium       |
