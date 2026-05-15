package org.application;

import com.sedmelluq.discord.lavaplayer.player.AudioPlayer;
import com.sedmelluq.discord.lavaplayer.player.event.AudioEventAdapter;
import com.sedmelluq.discord.lavaplayer.track.AudioTrack;
import com.sedmelluq.discord.lavaplayer.track.AudioTrackEndReason;
import net.dv8tion.jda.api.entities.Message;
import net.dv8tion.jda.api.entities.channel.concrete.VoiceChannel;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.managers.AudioManager;


public class Listener extends ListenerAdapter {

    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        AudioManager audioManager = event.getGuild().getAudioManager();
        VoiceChannel voiceChannel = event.getGuild().getVoiceChannelsByName("Игры", true).get(0);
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
                case "start":
                        if (voiceChannel != null) {
                            audioManager.openAudioConnection(voiceChannel);
                        }

                    break;
                //TODO delete song from queue by name
                case "break":
                    audioManager.closeAudioConnection();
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
