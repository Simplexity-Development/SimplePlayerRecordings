package simplexity.simpleplayerrecordings;

import io.papermc.paper.datacomponent.item.ResolvableProfile;
import org.bukkit.Location;
import org.bukkit.entity.Mannequin;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EntityEquipment;
import org.bukkit.scheduler.BukkitRunnable;
import org.jetbrains.annotations.NotNull;

import java.util.*;

public class RecordingLogic {

    private static final Map<UUID, List<Frame>> recordings = new HashMap<>();
    public static final Map<UUID, Boolean> currentlyRecording = new HashMap<>();

    public static void startRecording(@NotNull Player player) {
        UUID playerUuid = player.getUniqueId();
        currentlyRecording.put(playerUuid, true);
        new BukkitRunnable() {
            @Override
            public void run() {
                if (!currentlyRecording.getOrDefault(playerUuid, false)) {
                    cancel();
                    return;
                }

                List<Frame> frames = recordings.get(playerUuid);
                if (frames == null) frames = new ArrayList<>();
                EntityEquipment equipment = player.getEquipment();
                Frame currentFrame = new Frame(equipment.getItemInMainHand(),
                        equipment.getItemInOffHand(),
                        equipment.getHelmet(),
                        equipment.getChestplate(),
                        equipment.getLeggings(),
                        equipment.getBoots(),
                        player.getLocation(),
                        player.getPose(),
                        false,
                        false);
                frames.add(currentFrame);
                recordings.put(playerUuid, frames);
            }
        }.runTaskTimer(SimplePlayerRecordings.getInstance(), 0L, 2L);
    }

    public static void startReplay(Player player){
        UUID playerUuid = player.getUniqueId();
        List<Frame> frames = recordings.get(playerUuid);
        if (frames == null || frames.isEmpty()) return;
        new BukkitRunnable() {
            int index = 1;
            final Frame startingFrame = frames.getFirst();
            final Location initialLocation = startingFrame.getLocation();
            final Mannequin mannequin = initialLocation.getWorld().spawn(initialLocation, Mannequin.class, mann -> {
                mann.setProfile(ResolvableProfile.resolvableProfile(player.getPlayerProfile()));
                mann.setCustomNameVisible(true);
                setMannequinProperties(mann, startingFrame);
            });
            @Override
            public void run() {
                if (index >= frames.size() - 1 || mannequin.isDead()) {
                    mannequin.remove();
                    cancel();
                }

                Frame frame = frames.get(index++);
                setMannequinProperties(mannequin, frame);
                if (frame.isShouldMainArmSwing()) {
                    SimplePlayerRecordings.getInstance().getLogger().info("Swinging hand");
                    mannequin.swingMainHand();
                }
                if (frame.isShouldOffArmSwing()) {
                    SimplePlayerRecordings.getInstance().getLogger().info("Swinging hand");
                    mannequin.swingOffHand();
                }
            }
        }.runTaskTimer(SimplePlayerRecordings.getInstance(), 0L, 2L);
    }

    public static void stopRecording(Player player){
        UUID playerUuid = player.getUniqueId();
        currentlyRecording.put(playerUuid, false);
    }

    public static void addSwingMotion(Player player, boolean mainHand, boolean offHand){
        UUID uuid = player.getUniqueId();
        List<Frame> currentFrames = recordings.get(uuid);
        if (currentFrames == null || currentFrames.isEmpty()) return;
        Frame recentFrame = currentFrames.getLast();
        int frameLocation = currentFrames.indexOf(recentFrame);
        if (mainHand) recentFrame.setShouldMainArmSwing(true);
        if (offHand) recentFrame.setShouldOffArmSwing(true);
        recordings.get(uuid).set(frameLocation, recentFrame);
    }

    private static void setMannequinProperties(Mannequin mannequin, Frame frame){
        mannequin.getEquipment().setItemInMainHand(frame.getMainHand());
        mannequin.getEquipment().setItemInOffHand(frame.getOffHand());
        mannequin.getEquipment().setHelmet(frame.getHelmet());
        mannequin.getEquipment().setChestplate(frame.getChestPlate());
        mannequin.getEquipment().setLeggings(frame.getLeggings());
        mannequin.getEquipment().setBoots(frame.getBoots());
        mannequin.setPose(frame.getPose());
        mannequin.teleport(frame.getLocation());
        if (frame.isShouldMainArmSwing()) {
            SimplePlayerRecordings.getInstance().getLogger().info("Swinging hand");
            mannequin.swingMainHand();
        }
        if (frame.isShouldOffArmSwing()) {
            SimplePlayerRecordings.getInstance().getLogger().info("Swinging hand");
            mannequin.swingOffHand();
        }
    }

}






