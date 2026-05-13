package nl.rug.oop.rpg.Core;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import lombok.Getter;
import nl.rug.oop.rpg.Door.Door;
import nl.rug.oop.rpg.Door.EvilDoor;
import nl.rug.oop.rpg.Door.GuardianDoor;
import nl.rug.oop.rpg.Item.Weapon;
import nl.rug.oop.rpg.NPC.Enemy.Enemy;
import nl.rug.oop.rpg.NPC.Enemy.LavaEnemy;
import nl.rug.oop.rpg.NPC.Enemy.LordEnemy;
import nl.rug.oop.rpg.NPC.Enemy.WolfEnemy;
import nl.rug.oop.rpg.NPC.FallenKnight;
import nl.rug.oop.rpg.NPC.Healer;
import nl.rug.oop.rpg.NPC.NPC;
import nl.rug.oop.rpg.NPC.Ranger;
import nl.rug.oop.rpg.NPC.Statue.RedStatue;
import nl.rug.oop.rpg.NPC.Statue.WhiteStatue;
import nl.rug.oop.rpg.Quest.DefeatQuest;
import nl.rug.oop.rpg.Quest.Quest;

/**
 * Builds the game world with all rooms, NPCs, enemies, and quests.
 * Implements the narrative: Hero tasked to eradicate The Lord's Guild from their dungeon.
 */
@Getter
public class WorldBuilder {

    /**
     * List of quests created during world building.
     */
    @Getter
    private List<Quest> quests = new ArrayList<Quest>();

    /**
     * Builds the complete game world following the main plot.
     *
     * @return the starting room (Dungeon Entrance)
     */
    public Room build() {
        Enemy[] enemies = createEnemies();
        NPC[] npcs = createNPCs(enemies);
        Room[] rooms = createRooms(enemies, npcs);
        addChests(rooms);
        connectRooms(rooms);
        addRandomStatues(rooms);
        createQuests(enemies);
        return rooms[0]; // Return entrance room
    }

    /**
     * Creates all enemy entities for the game.
     *
     * @return array of enemies
     */
    private Enemy[] createEnemies() {
        Enemy skeleton = new Enemy("Skeleton",
                "A skeleton warrior, guarding the entrance to the dungeon.",
                50,
                4
        );
        Enemy golem = new Enemy("Golem",
                "A massive stone creature with glowing eyes, blocking your path.",
                90,
                7
        );
        Enemy bigBadWolf = new WolfEnemy("Big Bad Wolf",
                "A ferocious wolf with howling roars that shake the earth. Dodge or attacks!",
                60,
                5
        );
        Enemy larvaSnail = new LavaEnemy("Larva",
                "A giant snail creature surrounded by lava.",
                70,
                6
        );
        Enemy lord = new LordEnemy("Evil Lord",
                "A powerful creature who has reigned over Earth for centuries!",
                150,
                10
        );
        return new Enemy[]{skeleton, golem, bigBadWolf, larvaSnail, lord};
    }

    /**
     * Creates all NPC entities for the game.
     *
     * @param enemies the enemy to be assigned fot the quest
     * @return array of NPCs
     */
    private NPC[] createNPCs(Enemy[] enemies) {
        FallenKnight fallenKnight = new FallenKnight("Fallen Knight",
                "A wounded knight lying on the ground. He offers you his broken shield.",
                100, 0
        );
        RedStatue redTotem = new RedStatue("Red Totem",
                "A mysterious red totem radiating ancient power. Touching it boosts your strength!",
                0, 0
        );
        NPC healer =  new Healer();
        NPC ranger = new Ranger(enemies[4]);

        return new NPC[]{fallenKnight, redTotem, healer, ranger};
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

        // Room 0: Dungeon Entrance (starting point)
        roomList.add(createDungeonEntrance());

        // Room 1: Skeleton's Den
        roomList.add(createSkeletonsDen(enemies));

        // Room 2: Fallen Knight's Chamber
        roomList.add(createFallenKnightChamber(npcs));

        // Room 3: Golem's Chamber
        roomList.add(createGolemChamber(enemies));

        // Room 4: Big Bad Wolf Room
        roomList.add(createBigBadWolfRoom(enemies));

        // Room 5: Larva Room
        roomList.add(createLarvaSnailRoom(enemies));

        // Room 6: The Lord's Throne Room
        roomList.add(createLordsThroneRoom(enemies));

        return roomList.toArray(Room[]::new);
    }

    /**
     * Creates the Dungeon Entrance - the starting room.
     *
     * @return the Dungeon Entrance room
     */
    private Room createDungeonEntrance() {
        return new Room(
                """
                        An entrance to a dark, foreboding dungeon.""",
                new ArrayList<>(),
                new ArrayList<>()
        );
    }

    /**
     * Adds treasure chests to rooms with enemies.
     *
     * @param rooms array of all rooms
     */
    private void addChests(Room[] rooms) {
        // Chest for Skeleton room (Room 1)
        rooms[1].setChest(new Chest(new Weapon("Iron Sword", "A sturdy iron sword", 18)));

        // Chest for Golem room (Room 3)
        rooms[3].setChest(new Chest(new Weapon("Hammer of the Golem", "A mighty hammer for stone-breaking", 25)));

        // Chest for Big Bad Wolf room (Room 4)
        rooms[4].setChest(new Chest(new Weapon("Wolf's Fang", "A sharp dagger made from wolf fangs", 20)));

        // Chest for Larva the Snail room (Room 5)
        rooms[5].setChest(new Chest(new Weapon("Lava Blade", "A sword forged in lava, extremely hot", 22)));
    }

    /**
     * Creates the starting room: Skeleton's Den.
     *
     * @param enemies array of enemies
     * @return the Skeleton's Den room
     */
    private Room createSkeletonsDen(Enemy[] enemies) {
        return new Room(
                "You awaken skeletons from the dead. They are hostile and attack you on sight!",
                new ArrayList<>(),
                new ArrayList<>(List.of(enemies[0]))
        );
    }

    /**
     * Creates the Fallen Knight's Chamber.
     *
     * @param npcs array of NPCs
     * @return the Fallen Knight's Chamber room
     */
    private Room createFallenKnightChamber(NPC[] npcs) {
        return new Room(
                "You encounter a fallen knight on the ground your way. Talk to him.",
                new ArrayList<>(),
                new ArrayList<>(List.of(npcs[0],npcs[2],npcs[3]))
        );
    }

    /**
     * Creates the Golem's Chamber.
     *
     * @param enemies array of enemies
     * @return the Golem's Chamber room
     */
    private Room createGolemChamber(Enemy[] enemies) {
        return new Room(
                "The Golem blocks your path! This massive stone creature emits a low rumble.\n",
                new ArrayList<>(),
                new ArrayList<>(List.of(enemies[1]))
        );
    }

    /**
     * Creates the Big Bad Wolf Room.
     *
     * @param enemies array of enemies
     * @return the Big Bad Wolf room
     */
    private Room createBigBadWolfRoom(Enemy[] enemies) {
        return new Room(
                "You enter a forest-like chamber. Roars echoes the room!",
                new ArrayList<>(),
                new ArrayList<>(List.of(enemies[2]))
        );
    }

    /**
     * Creates the Larva the Snail Room (lava room).
     *
     * @param enemies array of enemies
     * @return the Larva the Snail room
     */
    private Room createLarvaSnailRoom(Enemy[] enemies) {
        return new Room(
                "The heat is intense, and the ground is unstable.",
                new ArrayList<>(),
                new ArrayList<>(List.of(enemies[3]))
        );
    }

    /**
     * Creates The Lord's Throne Room (final boss room).
     *
     * @param enemies array of enemies
     * @return the Throne Room
     */
    private Room createLordsThroneRoom(Enemy[] enemies) {
        return new Room(
                "You have reached the inner sanctum! The Lord stands before you.\n",
                new ArrayList<>(),
                new ArrayList<>(List.of(enemies[4]))
        );
    }

    /**
     * Connects all rooms with doors following the narrative flow.
     *
     * @param rooms array of all rooms
     */
    private void connectRooms(Room[] rooms) {
        List<DoorConnection> connections = new ArrayList<>();

        // From Entrance to Skeleton's Den
        connections.add(new DoorConnection(0, 1, "The entrance to the dungeon proper.", DoorType.NORMAL));

        // From Skeleton's Den to Fallen Knight (exit requires defeating skeleton)
        connections.add(new DoorConnection(1, 2, "A passage deeper into the dungeon.", DoorType.GUARDIAN));

        // From Fallen Knight to Golem's Chamber
        connections.add(new DoorConnection(2, 3, "The path to the ancient chamber.", DoorType.NORMAL));

        // Exit from Big Bad Wolf (requires defeat)
        connections.add(new DoorConnection(3, 4, "A passage after the howling ceases.", DoorType.GUARDIAN));

        // Exit from Larva (requires defeat)
        connections.add(new DoorConnection(3, 5, "The cool passage leaving the lava chamber.", DoorType.GUARDIAN));

        // to Lord's Throne Room
        connections.add(new DoorConnection(4, 6, "The throne room of The Evil Lord.", DoorType.GUARDIAN));
        // 2to Lord's Throne Room
        connections.add(new DoorConnection(5, 6, "The throne room of The Evil Lord.", DoorType.GUARDIAN));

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
     * Creates all quests for the game following the main narrative.
     *
     * @param enemies array of enemies
     */
    private void createQuests(Enemy[] enemies) {
        quests.add(new DefeatQuest(enemies[1])); // Defeat Golem
        quests.add(new DefeatQuest(enemies[2])); // Defeat Big Bad Wolf
        quests.add(new DefeatQuest(enemies[3])); // Defeat Larva the Snail
        quests.add(new DefeatQuest(enemies[4])); // Defeat The Lord (main quest)
    }

    /**
     * Randomly adds statues to rooms (except the entrance) to provide variety and potential buffs.
     *
     * @param rooms array of all rooms
     */
    private void addRandomStatues(Room[] rooms) {
        Random random = new Random();

        for (int i = 1; i < rooms.length; i++) {
            int roll = random.nextInt(3);

            NPC statue = null;

            switch (roll) {
                case 0 -> {

                    statue = new RedStatue(
                            "Red Statue",
                            "A glowing red statue filled with mighty power.",
                            0,
                            0
                    );
                }

                case 1 -> {
                    statue = new WhiteStatue(
                            "White Statue",
                            "A peaceful white statue radiating healing energy.",
                            0,
                            0
                    );
                }

                default -> {
                    continue;
                }
            }

            rooms[i].getNpcs().add(statue);
        }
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
