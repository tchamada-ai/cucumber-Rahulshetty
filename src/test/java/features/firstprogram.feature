Feature: Application Login

Background:
Given setup and enter
When  backgroun
Then login done

@NetBanking @smoke
Scenario: Admin page Default login
Given User is on NetBanking landing page
When User login into application with user "hooks" and password "hello123"
Then Home page is displayed
And Cars are displayed


Scenario: User page Default login
Given User is on NetBanking landing page
When User login into application with user "admin" and password "05899"
Then Home page is displayed
And Cars are displayed


Scenario Outline: User page Default login

Given User is on NetBanking landing page
When User login into application with user "<username>" and password "<password>"
Then Home page is displayed
And Cars are displayed

Examples:
| username | password |
| Debit user | 33333 |
| Credit user | 87888 |
| margot user | 89988 |





Scenario: User page Default signUp
Given User is on Practise website landing page
When User user signup into application
| hey |
| marry |
| carry |
| batsmen |
| carol |
Then Home page is displayed
And Cars are displayed



@smoke @Regression
Scenario: User page Default login
Given User is on NetBanking landing page
When User login into application with user "reg and smoke" and password "05899"
Then Home page is displayed
And Cars are displayed


@smoke 
Scenario: User page Default login
Given User is on NetBanking landing page
When User login into application with user "admin" and password "05899"
Then Home page is displayed
And Cars are displayed


@smoke
Scenario: User page Default login fail
Given User is on NetBanking landing page fail
When User login into application with user "admin" and password "05899" fail
Then Home page is displayed fail
And Cars are displayed fail