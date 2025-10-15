package simplexity.simpleplayerrecordings;

import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.plugin.java.JavaPlugin;

public final class SimplePlayerRecordings extends JavaPlugin {

    private static SimplePlayerRecordings instance;

    @Override
    public void onEnable() {
        instance = this;
        this.getServer().getPluginManager().registerEvents(new AnimationListener(), this);
        this.getLifecycleManager().registerEventHandler(
                LifecycleEvents.COMMANDS, commands -> {
                    commands.registrar().register(PlayRecordingCommand.createCommand().build());
                    commands.registrar().register(StopCommand.createCommand().build());
                    commands.registrar().register(RecordCommand.createCommand().build());
                }
        );
        // Plugin startup logic

    }

    public static SimplePlayerRecordings getInstance() {
        return instance;
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
