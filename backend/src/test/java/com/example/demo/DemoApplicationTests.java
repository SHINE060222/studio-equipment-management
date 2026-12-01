package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.jayway.jsonpath.JsonPath;

@SpringBootTest
@AutoConfigureMockMvc
class DemoApplicationTests {
	@Autowired
	MockMvc mockMvc;

	@Autowired
	DeviceRepository deviceRepository;

	// Spring能不能启动
	@Test
	void contextLoads() {
	}

	// 合法 POST/signups 是不是返回201
	@Test
	void createSignupReturn201() throws Exception {
		mockMvc.perform(post("/signups")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"name\":\"test\",\"major\":\"stat\",\"gender\":\"M\",\"interests\":[\"running\"]}"))
			.andExpect(status().isCreated());
	}

	@Test
	void createdSignupWithBlankNameReturn400() throws Exception {
		mockMvc.perform(post("/signups")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"name\":\"\",\"major\":\"stat\",\"gender\":\"M\",\"interests\":[\"running\"]}"))
			.andExpect(status().isBadRequest());
	}

	@Test
	void createBorrowReturn201AndDeviceBorrowed() throws Exception {
		String deviceBody = mockMvc.perform(post("/devices")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"name\":\"tx-cam\",\"status\":\"available\"}"))
			.andExpect(status().isCreated())
			.andReturn().getResponse().getContentAsString();

		Integer deviceId = JsonPath.read(deviceBody, "$.id");

		mockMvc.perform(post("/borrows")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"borrowerName\":\"张三\",\"deviceId\":" + deviceId
					+ ",\"borrowedAt\":\"2026-12-01T16:00:00\",\"dueAt\":\"2026-12-03T16:00:00\"}"))
			.andExpect(status().isCreated())
			.andExpect(jsonPath("$.status").value("borrowed"));

		Device device = deviceRepository.findById(deviceId.longValue()).orElseThrow();
		assertEquals("borrowed", device.getStatus());
	}
}
