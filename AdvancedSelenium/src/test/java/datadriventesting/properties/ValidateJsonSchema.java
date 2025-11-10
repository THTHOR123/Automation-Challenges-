package datadriventesting.properties;

import org.everit.json.schema.Schema;
import org.everit.json.schema.loader.SchemaLoader;
import org.json.JSONObject;

public class ValidateJsonSchema {

	public static void main(String[] args) {
		
		String schemaStr = "{\r\n"
				+ "  \"$schema\": \"http://json-schema.org/draft-04/schema#\",\r\n"
				+ "  \"type\": \"object\",\r\n"
				+ "  \"properties\": {\r\n"
				+ "    \"statusCode\": {\r\n"
				+ "      \"type\": \"integer\"\r\n"
				+ "    },\r\n"
				+ "    \"message\": {\r\n"
				+ "      \"type\": \"string\"\r\n"
				+ "    },\r\n"
				+ "    \"data\": {\r\n"
				+ "      \"type\": \"object\",\r\n"
				+ "      \"properties\": {\r\n"
				+ "        \"userId\": {\r\n"
				+ "          \"type\": \"integer\"\r\n"
				+ "        },\r\n"
				+ "        \"email\": {\r\n"
				+ "          \"type\": \"string\"\r\n"
				+ "        },\r\n"
				+ "        \"role\": {\r\n"
				+ "          \"type\": \"string\"\r\n"
				+ "        },\r\n"
				+ "        \"status\": {\r\n"
				+ "          \"type\": \"string\"\r\n"
				+ "        },\r\n"
				+ "        \"createdDateTime\": {\r\n"
				+ "          \"type\": \"null\"\r\n"
				+ "        },\r\n"
				+ "        \"firstName\": {\r\n"
				+ "          \"type\": \"string\"\r\n"
				+ "        },\r\n"
				+ "        \"lastName\": {\r\n"
				+ "          \"type\": \"string\"\r\n"
				+ "        },\r\n"
				+ "        \"city\": {\r\n"
				+ "          \"type\": \"string\"\r\n"
				+ "        },\r\n"
				+ "        \"state\": {\r\n"
				+ "          \"type\": \"string\"\r\n"
				+ "        },\r\n"
				+ "        \"country\": {\r\n"
				+ "          \"type\": \"string\"\r\n"
				+ "        },\r\n"
				+ "        \"zoneId\": {\r\n"
				+ "          \"type\": \"string\"\r\n"
				+ "        },\r\n"
				+ "        \"imageId\": {\r\n"
				+ "          \"type\": \"null\"\r\n"
				+ "        },\r\n"
				+ "        \"jwtToken\": {\r\n"
				+ "          \"type\": \"string\"\r\n"
				+ "        }\r\n"
				+ "      },\r\n"
				+ "      \"required\": [\r\n"
				+ "        \"userId\",\r\n"
				+ "        \"email\",\r\n"
				+ "        \"role\",\r\n"
				+ "        \"status\",\r\n"
				+ "        \"createdDateTime\",\r\n"
				+ "        \"firstName\",\r\n"
				+ "        \"lastName\",\r\n"
				+ "        \"city\",\r\n"
				+ "        \"state\",\r\n"
				+ "        \"country\",\r\n"
				+ "        \"zoneId\",\r\n"
				+ "        \"imageId\",\r\n"
				+ "        \"jwtToken\"\r\n"
				+ "      ]\r\n"
				+ "    }\r\n"
				+ "  },\r\n"
				+ "  \"required\": [\r\n"
				+ "    \"statusCode\",\r\n"
				+ "    \"message\",\r\n"
				+ "    \"data\"\r\n"
				+ "  ]\r\n"
				+ "}";
		
		
		String dataStr = "{\"statusCode\":200,\"message\":\"OK\",\"data\":{\"userId\":290347,\"email\":\"at27862@gmail.com\",\"role\":\"SHOPPER\",\"status\":\"ACTIVE\",\"createdDateTime\":null,\"firstName\":\"Amogh\",\"lastName\":\"Jadhav\",\"city\":\"Banglore\",\"state\":\"Karnataka\",\"country\":\"India\",\"zoneId\":\"ALPHA\",\"imageId\":null,\"jwtToken\":\"eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhdDI3ODYyQGdtYWlsLmNvbSBTSE9QUEVSIiwiZXhwIjoxNzU4MDQwMzU0LCJpYXQiOjE3NTgwMDQzNTR9.aXqJE3FaLrRjDJj-a7Rl_V0m5YD-9FixGQIQ2vEO6xE\"}}";
		
		JSONObject schemaJson = new JSONObject(schemaStr);
		JSONObject dataJson = new JSONObject(dataStr);
		
			Schema schema = SchemaLoader.load(schemaJson);
			
			try {
				schema.validate(dataJson);
				System.out.println("the schema is validated");
			} catch (Exception e) {
				// TODO: handle exception
				System.out.println("The schema is not validated");
			}
	}
}
