package simplexity.simpleplayerrecordings;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerAnimationEvent;
import org.bukkit.event.player.PlayerAnimationType;

public class AnimationListener implements Listener {

    @EventHandler
    public static void onPlayerAnimation(PlayerAnimationEvent animationEvent) {
        Player player = animationEvent.getPlayer();
        if (!RecordingLogic.currentlyRecording.get(player.getUniqueId())) return;
        PlayerAnimationType type = animationEvent.getAnimationType();
        if (type.equals(PlayerAnimationType.ARM_SWING)) {
            RecordingLogic.addSwingMotion(player, true, false);
        } else {
            RecordingLogic.addSwingMotion(player, false, true);
        }
    }
}
