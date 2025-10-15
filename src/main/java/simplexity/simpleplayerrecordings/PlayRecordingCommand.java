package simplexity.simpleplayerrecordings;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import org.bukkit.entity.Player;

public class PlayRecordingCommand {

    public static LiteralArgumentBuilder<CommandSourceStack> createCommand(){
        return Commands.literal("playrecording")
                .executes(css -> {
                    RecordingLogic.startReplay((Player) css.getSource().getSender());
                    css.getSource().getSender().sendRichMessage("<yellow>playback started!</yellow>");
                    return 1;
                }).build().createBuilder();
    }
}
