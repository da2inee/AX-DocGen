package com.ax.docgen.user;

import static org.springframework.restdocs.mockmvc.MockMvcRestDocumentation.document;
import static org.springframework.restdocs.operation.preprocess.Preprocessors.prettyPrint;
import static org.springframework.restdocs.operation.preprocess.Preprocessors.preprocessRequest;
import static org.springframework.restdocs.operation.preprocess.Preprocessors.preprocessResponse;
import static org.springframework.restdocs.payload.PayloadDocumentation.fieldWithPath;
import static org.springframework.restdocs.payload.PayloadDocumentation.requestFields;
import static org.springframework.restdocs.payload.PayloadDocumentation.responseFields;
import static org.springframework.restdocs.request.RequestDocumentation.parameterWithName;
import static org.springframework.restdocs.request.RequestDocumentation.pathParameters;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.restdocs.AutoConfigureRestDocs;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureRestDocs(outputDir = "build/generated-snippets")
class UserControllerDocsTest {
	@Autowired MockMvc mockMvc;
	@Autowired ObjectMapper objectMapper;

	@Test
	void createUser_documentsRequestAndResponse() throws Exception {
		CreateUserRequest request = new CreateUserRequest("Dain", "dain@example.com");

		this.mockMvc.perform(post("/api/users")
				.contentType(MediaType.APPLICATION_JSON)
				.content(this.objectMapper.writeValueAsString(request)))
			.andExpect(status().isCreated())
			.andExpect(jsonPath("$.id").isNotEmpty())
			.andDo(document("users-create",
				preprocessRequest(prettyPrint()),
				preprocessResponse(prettyPrint()),
				requestFields(
					fieldWithPath("name").description("사용자 이름"),
					fieldWithPath("email").description("사용자 이메일")
				),
				responseFields(
					fieldWithPath("id").description("사용자 ID"),
					fieldWithPath("name").description("사용자 이름"),
					fieldWithPath("email").description("사용자 이메일")
				)
			));
	}

	@Test
	void getUserById_documentsPathParamAndResponse() throws Exception {
		String body = this.objectMapper.writeValueAsString(new CreateUserRequest("Dain", "dain@example.com"));
		String location = this.mockMvc.perform(post("/api/users")
				.contentType(MediaType.APPLICATION_JSON)
				.content(body))
			.andExpect(status().isCreated())
			.andReturn()
			.getResponse()
			.getHeader("Location");

		String id = location.substring(location.lastIndexOf('/') + 1);

		this.mockMvc.perform(get("/api/users/{id}", id))
			.andExpect(status().isOk())
			.andDo(document("users-get",
				preprocessRequest(prettyPrint()),
				preprocessResponse(prettyPrint()),
				pathParameters(
					parameterWithName("id").description("사용자 ID")
				),
				responseFields(
					fieldWithPath("id").description("사용자 ID"),
					fieldWithPath("name").description("사용자 이름"),
					fieldWithPath("email").description("사용자 이메일")
				)
			));
	}

	@Test
	void listUsers_documentsResponse() throws Exception {
		String body = this.objectMapper.writeValueAsString(new CreateUserRequest("Dain", "dain@example.com"));
		this.mockMvc.perform(post("/api/users").contentType(MediaType.APPLICATION_JSON).content(body))
			.andExpect(status().isCreated());

		this.mockMvc.perform(get("/api/users"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$[0].id").isNotEmpty())
			.andDo(document("users-list",
				preprocessRequest(prettyPrint()),
				preprocessResponse(prettyPrint()),
				responseFields(
					fieldWithPath("[].id").description("사용자 ID"),
					fieldWithPath("[].name").description("사용자 이름"),
					fieldWithPath("[].email").description("사용자 이메일")
				)
			));
	}
}

