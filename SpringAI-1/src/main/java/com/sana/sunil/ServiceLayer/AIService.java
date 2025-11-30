package com.sana.sunil.ServiceLayer;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AIService {

	
	private ChatClient ai;
	public AIService(ChatClient.Builder builder)
	{
		this.ai=builder.build();
	}
	
	public String getJoke(String joke)
	{
		return ai.prompt(joke).call().content();
	}
}
