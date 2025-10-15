package simplexity.simpleplayerrecordings;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import org.bukkit.entity.Player;

public class RecordCommand {
    public static LiteralArgumentBuilder<CommandSourceStack> createCommand(){
        return Commands.literal("record")
                .executes(css -> {
                    RecordingLogic.startRecording((Player) css.getSource().getSender());
                    css.getSource().getSender().sendRichMessage("<green>Recording started!</green>");
                    return 1;
                }).build().createBuilder();
    }
}
