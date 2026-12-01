package com.github.bunnyi116.bedrockminer.config;

import com.github.bunnyi116.bedrockminer.task.TaskRegion;
import com.github.bunnyi116.bedrockminer.util.BlockUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.ArrayList;
import java.util.List;

public class Config {
    public boolean disableEmptyHandSwitchToggle = false;
    public boolean disable = false;
    public boolean debug = false;
    public boolean fast = true;
    public boolean simpleMode = false;
    public List<Integer> floorsBlacklist = new ArrayList<>();
    public List<TaskRegion> ranges = new ArrayList<>();
    public List<String> blockWhitelist = getDefaultBlockWhitelist();
    public int limitMax = 1;


    public transient List<String> blockBlacklistServer = getDefaultBlockBlacklistServer();
    public transient Direction[] pistonDirections = new Direction[]{Direction.UP, Direction.DOWN, Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST};
    public transient Direction[] pistonFacings = new Direction[]{Direction.UP, Direction.DOWN, Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST};
    public transient Direction[] redstoneTorchDirections = new Direction[]{Direction.UP, Direction.DOWN, Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST};
    public transient Direction[] redstoneTorchFacings = new Direction[]{Direction.UP, Direction.DOWN, Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST};

    public static List<String> getDefaultBlockWhitelist() {
        var list = new ArrayList<String>();
        list.add(BlockUtils.getKeyString(Blocks.BEDROCK));                  // Бедрок
        list.add(BlockUtils.getKeyString(Blocks.BARRIER));                  // Барьер
        list.add(BlockUtils.getKeyString(Blocks.PLAYER_HEAD));              // Голова игрока
        list.add(BlockUtils.getKeyString(Blocks.PLAYER_WALL_HEAD));         // Голова игрока на стене
        return list;
    }

    public static List<String> getDefaultBlockBlacklistServer() {
        return new ArrayList<String>();
    }


    public boolean isAllowBlock(Block block) {
        var mc = Minecraft.getInstance();
        // Проверка серверного чёрного списка блоков
        if (!mc.isLocalServer()) {
            for (var defaultBlockBlack : blockBlacklistServer) {
                if (BlockUtils.getKeyString(block).equals(defaultBlockBlack)) {
                    return false;
                }
            }
        }
        // Проверка пользовательского белого списка блоков
        for (var blockBlack : blockWhitelist) {
            if (BlockUtils.getKeyString(block).equals(blockBlack)) {
                return true;
            }
        }
        return false;
    }

    public boolean isFloorsBlacklist(BlockPos pos) {
        if (!floorsBlacklist.isEmpty()) {  // Ограничение по высоте (слоям)
            return floorsBlacklist.contains(pos.getY());
        }
        return false;
    }

    public void save() {
        ConfigManager.getInstance().saveConfig();
    }


    public static Config getInstance() {
        return ConfigManager.getInstance().getConfig();
    }
}
 
