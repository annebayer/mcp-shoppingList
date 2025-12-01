package com.example.mcp;

import java.util.List;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class McpApplication {

	public static void main(String[] args) {
		SpringApplication.run(McpApplication.class, args);
	}

	// need to expose the tool
	@Bean
	public List<ToolCallback> tools(ShoppingCart shoppingCart) {
		return List.of(ToolCallbacks.from(shoppingCart));
	}

}


// Erklärungen resources/application.properties
/*
spring.application.name=mcp

#synchron für Fragen und Antworten
spring.ai.mcp.server.type=SYNC
#name und version für mcn
spring.ai.mcp.server.name=mcp-server
spring.ai.mcp.server.version=1.0.0

#kein web-server hochfahren
spring.main.web-application-type=none

#andere Ausgaben von anderen Protokolle sollen nicht in die Ausgabe, damit die Kommunikation vom Server und Client nicht beeinträchtigt werden
spring.main.banner-mode=off
logging.pattern.console=

#alle andere werden umgeteilt
#logging.file.name=./model-context-protocol/weather/starter-stdio-server/target/mcp-weather-stdio-server.log
* */
