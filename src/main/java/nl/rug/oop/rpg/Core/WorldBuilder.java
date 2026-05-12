package nl.rug.oop.rpg.Core;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import nl.rug.oop.rpg.Door.Door;
import nl.rug.oop.rpg.Door.EvilDoor;
import nl.rug.oop.rpg.Door.GuardianDoor;
import nl.rug.oop.rpg.NPC.Enemy;
import nl.rug.oop.rpg.NPC.NPC;
import nl.rug.oop.rpg.Quest.CollectQuest;
import nl.rug.oop.rpg.Quest.DefeatQuest;
import nl.rug.oop.rpg.Quest.Quest;

/**
 * Builds the game world with all rooms, NPCs, enemies, and quests.
 */
@Getter
public class WorldBuilder {

    /**
     * List of quests created during world building.
     */
    @Getter
    private List<Quest> quests = new ArrayList<Quest>();

    /**
     * Builds the complete game world.
     *
     * @return the starting room (tavern)
     */
    public Room build() {
        Enemy[] enemies = createEnemies();
        NPC[] npcs = createNPCs();
        Room[] rooms = createRooms(enemies, npcs);
        connectRooms(rooms);
        createQuests(enemies, npcs);
        return rooms[0];
    }

    /**
     * Creates all enemy entities for the game.
     *
     * @return array of enemies
     */
    private Enemy[] createEnemies() {
        Enemy goblin = new Enemy("Goblin",
                "A small, green creature with sharp teeth",
                30,
                2
        );
        Enemy skeleton = new Enemy("Skeleton",
                "Bones rattling ominously",
                50,
                4
        );
        Enemy dragon = new Enemy("Dragon",
                "A massive winged beast breathing fire",
                120,
                8
        );
        return new Enemy[]{goblin, skeleton, dragon};
    }

    /**
     * Creates all NPC entities for the game.
     *
     * @return array of NPCs
     */
    private NPC[] createNPCs() {
        NPC shopkeeper = new NPC("Shopkeeper",
                "A wise shopkeeper who sells rare items.",
                100, 0
        );
        NPC blacksmith = new NPC("Blacksmith",
                "A gruff blacksmith crafting weapons.",
                100, 0
        );
        NPC captainVale = new NPC("Captain Vale",
                "A seasoned knight protecting the kingdom.",
                150,
                2
        );
        NPC healer = new NPC("Healer Elira", "A kind healer who restores health and cures ailments.", 100, 1);
        NPC ranger = new NPC("Ranger Thorne", "A vigilant ranger who watches over the forest paths.", 120, 2);

        return new NPC[]{shopkeeper, blacksmith, captainVale,healer,ranger};
    }

    /**
     * Creates all rooms in the game world.
     *
     * @param enemies array of enemies
     * @param npcs    array of NPCs
     * @return array of rooms
     */
    private Room[] createRooms(Enemy[] enemies, NPC[] npcs) {
        List<Room> roomList = new ArrayList<>();

        // Tavern - starting room
        roomList.add(new Room(
                "You stand in a cozy tavern. The smell of ale and wood smoke fills the air",
                new ArrayList<>(),
                new ArrayList<>(List.of(npcs[0], npcs[1]))
        ));

        // Forest
        roomList.add(new Room(
                "A dense forest surrounds you",
                new ArrayList<>(),
                new ArrayList<>(List.of(enemies[0], npcs[3]))
        ));

        // Cave
        roomList.add(new Room(
                "A damp cave with glowing fungi on the walls. This is clearly a goblin lair.",
                new ArrayList<>(),
                new ArrayList<>(List.of(npcs[4]))
        ));

        // Crypt
        roomList.add(new Room(
                "A dark, cold crypt filled with coffins. The air feels heavy and oppressive.",
                new ArrayList<>(),
                new ArrayList<>(List.of(enemies[1]))
        ));

        // Dragon Cavern
        roomList.add(new Room(
                "You enter a massive cavern filled with gold and treasure.",
                new ArrayList<>(),
                new ArrayList<>(List.of(enemies[2], npcs[2]))
        ));

        return roomList.toArray(Room[]::new);
    }

    /**
     * Connects all rooms with doors.
     *
     * @param rooms array of all rooms
     */
    private void connectRooms(Room[] rooms) {
        List<DoorConnection> connections = new ArrayList<>();
        connections.add(new DoorConnection(0, 1, "A wooden gate leading to the forest.", DoorType.NORMAL));
        connections.add(new DoorConnection(0, 2, "A cave entrance shrouded in darkness.", DoorType.NORMAL));
        connections.add(new DoorConnection(0, 3, "A stone door with skeletal markings.", DoorType.GUARDIAN));
        connections.add(new DoorConnection(0, 4, "A grand golden door radiating heat.", DoorType.EVIL));
        connections.add(new DoorConnection(1, 2, "A cave entrance shrouded in darkness.", DoorType.NORMAL));
        connections.add(new DoorConnection(2, 0, "A path leading back to the tavern.", DoorType.NORMAL));
        connections.add(new DoorConnection(3, 0, "A path leading back to the tavern.", DoorType.NORMAL));
        connections.add(new DoorConnection(4, 0, "A path leading back to the tavern.", DoorType.NORMAL));

        for (DoorConnection conn : connections) {
            Door door = createDoor(conn.doorType, conn.description);
            door.setDestination(rooms[conn.toRoom]);
            rooms[conn.fromRoom].addDoor(door);
        }
    }

    /**
     * Creates a door of the specified type.
     *
     * @param type        the type of door to create
     * @param description the door description
     * @return a new door instance
     */
    private Door createDoor(DoorType type, String description) {
        return switch (type) {
            case NORMAL -> new Door(description);
            case EVIL -> new EvilDoor(description);
            case GUARDIAN -> new GuardianDoor(description);
        };
    }

    /**
     * Creates all quests for the game.
     *
     * @param enemies array of enemies
     */
    private void createQuests(Enemy[] enemies, NPC[] npcs) {
        npcs[3].setQuest(new DefeatQuest(enemies[0]));
        npcs[4].setQuest(new CollectQuest(3));
        quests.add(new DefeatQuest(enemies[0]));
        quests.add(new DefeatQuest(enemies[2]));
        quests.add(new CollectQuest(3));
    }

    /**
     * Enum representing different types of doors.
     */
    private enum DoorType {
        /**
         * A normal door.
         */
        NORMAL,
        /**
         * An evil door that harms the player.
         */
        EVIL,
        /**
         * A guardian door that tests the player.
         */
        GUARDIAN
    }

    /**
     * Represents a connection between two rooms via a door.
     */
    private static class DoorConnection {
        /**
         * The index of the room where the door starts.
         */
        private final int fromRoom;
        /**
         * The index of the room where the door leads to.
         */
        private final int toRoom;
        /**
         * The description of the door.
         */
        private final String description;
        /**
         * The type of door to create.
         */
        private final DoorType doorType;

        /**
         * Constructs a new DoorConnection.
         *
         * @param fromRoom    the source room index
         * @param toRoom      the destination room index
         * @param description the door description
         * @param doorType    the type of door
         */
        DoorConnection(int fromRoom, int toRoom, String description, DoorType doorType) {
            this.fromRoom = fromRoom;
            this.toRoom = toRoom;
            this.description = description;
            this.doorType = doorType;
        }
    }
}