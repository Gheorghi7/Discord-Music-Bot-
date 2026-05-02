package org.application;

import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.requests.GatewayIntent;

public class DiscordBot {
    private static final String TOKEN = System.getenv("TOKEN");
    private static final JDABuilder jda = JDABuilder.createDefault(TOKEN);

    static void main() {
        jda.enableIntents(GatewayIntent.GUILD_MESSAGES, GatewayIntent.MESSAGE_CONTENT);
        jda.addEventListeners(new Listener());
        jda.build();
    }
}
