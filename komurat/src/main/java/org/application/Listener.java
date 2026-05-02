package org.application;

import net.dv8tion.jda.api.entities.Message;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.jetbrains.annotations.NotNull;


public class Listener extends ListenerAdapter {

    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        Message message = event.getMessage();
        if (message.getContentRaw().startsWith("c.")) {
            switch (message.getContentRaw().substring(2)) {
                case "ping":
                    event.getChannel().sendMessage("Pong!").queue();
                    break;
                case "hello":
                    event.getChannel().sendMessage("Hello! " + event.getAuthor().getName()).queue();
                    break;

                //TODO add song into the queue
                case "+s":
                    break;
                //TODO delete song from queue by name
                case "-s":
                    break;
                //TODO check queue
                case "list":
                    break;
                //TODO clear the queue
                case "clear":
                    break;
                /*TODO connect the bot to the voice chat and start playing songs
                 * check if we already in chat, if=true we will ignore connection part and just skipping the song
                 */
                case "play":
                    break;
                //TODO stop playing and make the bot exit from the voice chat
                case "stop":
                    break;

                default:
                    break;
            }
        }
    }
}
