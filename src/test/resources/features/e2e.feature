Feature: ShopperStack API Automation

  Scenario: Complete Shopper and Address Workflow

    # Register Shopper

    Given User prepares shopper registration payload
    When User sends POST request for shopper registration
    Then Shopper should be registered successfully

    # Login Shopper

    Given User prepares shopper login payload
    When User sends POST request for shopper login
    Then Login should be successful

    # Get Shopper Profile

    When User sends GET request for shopper profile
    Then Shopper profile should be displayed successfully

    # Add Address

    Given User prepares address payload
    When User sends POST request to add address
    Then Address should be added successfully

    # Get All Addresses

    When User sends GET request to fetch all addresses
    Then All addresses should be displayed successfully

    # Get Particular Address

    When User sends GET request to fetch particular address
    Then Particular address should be displayed successfully

    # Delete Address

    When User sends DELETE request to remove address
    Then Address should be deleted successfully