package org.application;

import com.sedmelluq.discord.lavaplayer.player.AudioPlayer;
import com.sedmelluq.discord.lavaplayer.player.event.AudioEventAdapter;
import com.sedmelluq.discord.lavaplayer.track.AudioTrack;
import com.sedmelluq.discord.lavaplayer.track.AudioTrackEndReason;
import net.dv8tion.jda.api.audio.AudioModuleConfig;
import net.dv8tion.jda.api.audio.dave.DaveSessionFactory;
import net.dv8tion.jda.api.entities.Message;
import net.dv8tion.jda.api.entities.channel.concrete.VoiceChannel;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.managers.AudioManager;


public class Listener extends ListenerAdapter {

    DaveSessionFactory sessionFactory;


    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        AudioManager audioManager = event.getGuild().getAudioManager();
        audioManager.setSendingHandler();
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
                    connectToVoiceChannel(event, false);
                    break;
//                //TODO delete song from queue by name
                case "break":
                    connectToVoiceChannel(event, true);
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

    private static void connectToVoiceChannel(MessageReceivedEvent event, boolean disconnectMarker) {
        AudioManager audioManager = event.getGuild().getAudioManager();
        VoiceChannel voiceChannel = event.getMember().getVoiceState().getChannel().asVoiceChannel();
        if (disconnectMarker) {

            audioManager.closeAudioConnection();
            return;
        }
        audioManager.openAudioConnection(voiceChannel);

    }

}

