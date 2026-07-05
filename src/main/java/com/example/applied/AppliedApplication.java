package com.example.applied;

import com.example.applied.jobad.LLM.configProp.OpenAiProperties;
import com.example.applied.jobad.modules.auth.DTOS.CorsProperties;
import com.example.applied.jobad.modules.auth.DTOS.JwtProperties;
import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties({
		JwtProperties.class,
		OpenAiProperties.class,
		CorsProperties.class})


public class AppliedApplication {

	public static void main(String[] args) {
		Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
		dotenv.entries().forEach(entry -> System.setProperty(entry.getKey(), entry.getValue()));

		SpringApplication.run(AppliedApplication.class, args);
	}

}
