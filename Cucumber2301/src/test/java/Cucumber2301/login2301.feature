@Regression
Feature: Login page feature

Background:
	Given : I am user of facebook application

@Smoke @TestCaseNo:1
	Scenario: Login page valid scenario
	When I enter username as "abc@gmail.com"
	And I enter password as "12345"
	Then I should be able to login successfully

@TestCaseNo:2
	Scenario: Login page invalid scenario
	When I enter username as "invalid_abc@gmail.com"
	And I enter password as "12345"
	Then I should not be able to login successfully


@Smoke @TestCaseNo:3
	Scenario Outline: Scenario outline feature check
		When I enter user credUsername "<username>"
		And I enter user credCassword as "<password>"


Examples:
|username  ||password      |
|validUser1||validPassword1|
|validUser2||validPassword2|