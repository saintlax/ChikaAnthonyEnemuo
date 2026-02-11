package com.sbsc.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * I could not finish due to time constraint
 *
 * **/
@SpringBootTest
@AutoConfigureMockMvc
class SecurityApplicationTests {
	@Autowired
	private MockMvc mockMvc;

	/**
	 * this guy should return 401 when no authentication is provided
	 */
	@Test
	void adminEndpointRequiresAuthentication() throws Exception {
		mockMvc.perform(get("/api/admin/users"))
				.andExpect(status().isUnauthorized());
	}

	/**
	 * this guy should return 403 when logged in as USER (not ADMIN)
	 */
	@Test
	@WithMockUser(username = "user", roles = {"USER"})
	void adminEndpointRequiresAdminRole() throws Exception {
		mockMvc.perform(get("/api/admin/users"))
				.andExpect(status().isForbidden());
	}

	/**
	 * this guy should return 200 when logged in as ADMIN
	 */
	@Test
	@WithMockUser(username = "admin", roles = {"ADMIN"})
	void adminCanAccessAdminEndpoint() throws Exception {
		mockMvc.perform(get("/api/admin/users"))
				.andExpect(status().isOk());
	}
}
