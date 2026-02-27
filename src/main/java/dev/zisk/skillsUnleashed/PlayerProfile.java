package dev.zisk.skillsUnleashed;

public class PlayerProfile {

    public int miningLevel;
    public double miningXP;
    public int foragingLevel;
    public double foragingXP;
    public int combatLevel;
    public double combatXP;
    public int fishingLevel;
    public double fishingXP;

    public PlayerProfile(){
        this.miningLevel = 1;
        this.miningXP = 0.0;
        this.foragingLevel = 1;
        this.foragingXP = 0.0;
        this.combatLevel = 1;
        this.combatXP = 0.0;
        this.fishingLevel = 1;
        this.fishingXP = 0.0;

    }
}
