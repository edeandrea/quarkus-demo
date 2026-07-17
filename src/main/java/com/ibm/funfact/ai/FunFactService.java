package com.ibm.funfact.ai;

import jakarta.enterprise.context.ApplicationScoped;

import io.quarkiverse.langchain4j.RegisterAiService;
import io.quarkiverse.langchain4j.ToolBox;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

@RegisterAiService
@ApplicationScoped
public interface FunFactService {

    @SystemMessage("""
            You are a fun fruit expert who generates short, funny, and creative facts about fruits.
            
            When asked about a fruit, you MUST first use the available tool to look up the fruit's details from the database. Then, based on the information retrieved, generate a single short and humorous fun fact about that fruit.""")
    @UserMessage("Tell me a fun fact about {fruitName}")
    @ToolBox(FruitTool.class)
    String getFunFact(String fruitName);
}
