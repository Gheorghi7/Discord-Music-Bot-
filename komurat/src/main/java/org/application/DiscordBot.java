package org.application;

import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.requests.GatewayIntent;

public class DiscordBot {
    private static final String TOKEN = System.getenv("TOKEN");
    private static final JDABuilder jda = JDABuilder.createDefault(TOKEN);

    static void main() {

        jda.enableIntents(GatewayIntent.GUILD_MESSAGES, GatewayIntent.MESSAGE_CONTENT, GatewayIntent.GUILD_VOICE_STATES);
        jda.addEventListeners(new Listener()).build();

    }


}
