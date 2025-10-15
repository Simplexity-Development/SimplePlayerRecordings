package simplexity.simpleplayerrecordings;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import org.bukkit.entity.Player;

public class StopCommand {

    public static LiteralArgumentBuilder<CommandSourceStack> createCommand(){
        return Commands.literal("stoprecord")
                .executes(css -> {
                    RecordingLogic.stopRecording((Player) css.getSource().getSender());
                    css.getSource().getSender().sendRichMessage("<gray>Recording stopped!</gray>");
                    return 1;
                }).build().createBuilder();
    }
}
