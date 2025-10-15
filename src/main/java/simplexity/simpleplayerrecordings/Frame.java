package simplexity.simpleplayerrecordings;

import org.bukkit.Location;
import org.bukkit.entity.Pose;
import org.bukkit.inventory.ItemStack;

public class Frame {
    private ItemStack mainHand;
    private ItemStack offHand;
    private ItemStack helmet;
    private ItemStack chestPlate;
    private ItemStack leggings;
    private ItemStack boots;
    private Location location;
    private Pose pose;
    private boolean shouldMainArmSwing, shouldOffArmSwing;
    Frame(ItemStack mainHand, ItemStack offHand, ItemStack helmet, ItemStack chestPlate, ItemStack leggings,
          ItemStack boots, Location location, Pose pose, boolean shouldMainArmSwing, boolean shouldOffArmSwing) {
        this.mainHand = mainHand;
        this.offHand = offHand;
        this.helmet = helmet;
        this.chestPlate = chestPlate;
        this.leggings = leggings;
        this.boots = boots;
        this.location = location;
        this.pose = pose;
        this.shouldMainArmSwing = shouldMainArmSwing;
        this.shouldOffArmSwing = shouldOffArmSwing;
    }


    public ItemStack getMainHand() {
        return mainHand;
    }

    public void setMainHand(ItemStack mainHand) {
        this.mainHand = mainHand;
    }

    public ItemStack getOffHand() {
        return offHand;
    }

    public void setOffHand(ItemStack offHand) {
        this.offHand = offHand;
    }

    public ItemStack getHelmet() {
        return helmet;
    }

    public void setHelmet(ItemStack helmet) {
        this.helmet = helmet;
    }

    public ItemStack getChestPlate() {
        return chestPlate;
    }

    public void setChestPlate(ItemStack chestPlate) {
        this.chestPlate = chestPlate;
    }

    public ItemStack getBoots() {
        return boots;
    }

    public void setBoots(ItemStack boots) {
        this.boots = boots;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public Pose getPose() {
        return pose;
    }

    public void setPose(Pose pose) {
        this.pose = pose;
    }

    public boolean isShouldMainArmSwing() {
        return shouldMainArmSwing;
    }

    public void setShouldMainArmSwing(boolean shouldMainArmSwing) {
        this.shouldMainArmSwing = shouldMainArmSwing;
    }

    public boolean isShouldOffArmSwing() {
        return shouldOffArmSwing;
    }

    public void setShouldOffArmSwing(boolean shouldOffArmSwing) {
        this.shouldOffArmSwing = shouldOffArmSwing;
    }

    public ItemStack getLeggings() {
        return leggings;
    }

    public void setLeggings(ItemStack leggings) {
        this.leggings = leggings;
    }
}
