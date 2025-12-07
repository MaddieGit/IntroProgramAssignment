##ACTUAL PSEUDOCODE

BEGIN
    CREATE a method - greeting
    OUTPUT "*** Welcome to the user access and security audit control system ***"

    IMPORT Scanner class
    IMPORT ArrayList class

    CREATE a user class
        INITIALISE three private variables 
        String name
        boolean isTrue
        String password

        CREATE a user method 
            PARAMETERS String username, String password and boolean isTrue

            ASSiGN The parameters
                this.username = username
                this.password = password
                this.isTrue = isTrue

        CREATE getters and setters (encapsulation)
            getters
                -> get_username()
                -> get_password()
                -> isRunning()
            setters
                -> set_username()
                -> set_password()
                -> isNotRunning() //When deacticated 
        OVERRIDING
            CREATE a method - printRole
            to display if the user is running (active)

        WHILE LOOP
        INITIALISE a boolean to make sure the loop stops
            CREATE a menu method
                DISPLAY menu
                    1. ADD user -> a method
                    2. LOGIN as a user -> a method 
                    3. VIEW the user list who is active -> a method
                    4. DEACTIVATE user (REMOVE) -> a method
                    5. EXIT -> a method
	CREATE a class
	
	    CREATE a method AdminUser
	        PARAMETERS String username, String password, boolean isRunning
	        SUPER -> username, password, isRunning
	
	    OVERRIDING - to override printRole (polymorphism)
	    to display if the user is admin user
	
	CREATE a class MAIN
	    CREATE private classes and array lists
	        ArrayList String accessLod
	        ArratList User   userList
	        Scanner scanner 

    The greeting method will be here 

    Using SWITCH and CASE based on the user's choice 
    METHODS CREATE to be called by the menu (the while loop options)
        Get userChoice and based on their choice call one of the methods


        CREATE addUser() method
            INPUT username 
            ASSIGNED username to name 
            using the toLowerCase method make it lowercase to make sure it wont affect comparisons

            INPUT password
            ASSIGNED password and use the toLowerCase method

            INPUT if user admin(yes/no)
            ASSIGN type use the toLowerCase method
        
        CREATE viewUsers() method
            OUTPUT "*** USER LIST ***"

            CONDITIONAL STATEMENTS (if/else)
            IF userList empty (using the isEmpty method)
                OUTPUT "No user found"
            ELSE 
                FOR LOOP 
                    Int user = 0; user < userlist.size(); user++
                    OUTPUT userList getting each "user" from the array list

        CREATE simulateLogin() method
        INPUT username
        ASSIGNED username and use the toLowerCase method

        INPUT password
        ASSIGNED password and use the toLowerCase method

        boolean found = false //credential existance checking

        FOR LOOP
        Int i = 0 


    IF userChoice == 1:
        Call addUser()
    ELSE IF userChoice == 2:
        Call simulateLogin()
    ELSE IF userChoice == 3:
        Call viewSecurityAudit()
    ELSE IF userChoice == 4:
        Call deactivateUser()
    ELSE IF userChoice == 5:
        BREAK
    ELSE:
        Print "Invalid choice, please try again"

END WHILE

Print "Exiting System. Stay Secure!"
Program End


