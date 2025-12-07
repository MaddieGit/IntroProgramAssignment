import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class MainTest {
	
	/*
	 * PASSWORD VALIDATION TEST 
	 * 
	 * */
	
	@Test 
	void validPasswdCheck() {
		//SHOULD BE VALID
		assertTrue(MainUtils.passwordCheck("pass33word"));
	}
	
	@Test
	void invalidPasswdCheck() {
		//SHOULD NOT BE VALID BECAUSE THERE IS NO NUMBER
		assertFalse(MainUtils.passwordCheck("password!"));
	}
	
	@Test 
	void shortPasswdCheck() {
		//SHOULD NOT BE VALID - IT IS SHORTER THAN 12 CHARS
		assertFalse(MainUtils.passwordCheck("passwd!"));
	}
	
	@Test
	void longPasswdCheck() {
		//SHOULD NOT BE VALID - IT ISLONGER THAN 12 CHARS 
		assertFalse(MainUtils.passwordCheck("passwordPass123!!word"));
	}
	
	
	/*
	 * USER CLASS FUNCTIONALITY AND METHODS TEST 
	 * 
	 * */
	
	@Test 
	void testCreateUser() {
		User user = new User("User1", "Password223!", true);
		
		assertEquals("User1", user.get_username());
		assertEquals("Password223!", user.get_password());
		assertTrue(user.isRunning());
	}
	
	@Test
	void testUserSetterGetter() {
		User user = new User("User1", "Password223!", true);
		
		user.set_username("User2");
		user.set_password("Password334!");
		
		assertEquals("User2", user.get_username());
		assertEquals("Password334!", user.get_password());
	}
	
	@Test
	void testRemovingUser() {
		//DEACTIVATING/REMOVING A USER
		User user = new User("User1", "Password223!", true);
		
		user.isNotRunning();
		assertFalse(user.isRunning());
	}
	
	@Test
	void testCreateAdminUser() {
		AdminUser admin = new AdminUser("admin", "adminuser123", true);
		
		assertEquals("admin", admin.get_username());
		assertEquals("adminuser123", admin.get_password());
		assertTrue(admin.isRunning());
	}
	
}
