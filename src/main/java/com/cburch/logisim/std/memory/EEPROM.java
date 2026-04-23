// EEPROM.java

package com.cburch.logisim.std.memory;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

public class EEPROM {
    private static final Logger logger = Logger.getLogger(EEPROM.class.getName());
    private final Map<Integer, Byte> memory = new HashMap<>();
    private boolean writeProtectionEnabled;
    private int wornOutCells;
    private final int capacity;

    public EEPROM(int capacity) {
        this.capacity = capacity;
        this.wornOutCells = 0;
        this.writeProtectionEnabled = false;
        logger.info("Initialized EEPROM with capacity: " + capacity);
    }

    public void enableWriteProtection() {
        writeProtectionEnabled = true;
        logger.info("Write protection enabled.");
    }

    public void disableWriteProtection() {
        writeProtectionEnabled = false;
        logger.info("Write protection disabled.");
    }

    public void write(int address, byte value) {
        if (writeProtectionEnabled) {
            logger.warning("Write attempt to protected EEPROM.");
            throw new IllegalStateException("EEPROM is write-protected.");
        }
        if (address >= capacity) {
            logger.severe("Write attempt to out of bounds address: " + address);
            throw new IndexOutOfBoundsException("Address out of bounds: " + address);
        }
        if (memory.getOrDefault(address, (byte) 0) == value) {
            logger.info("No change at address: " + address + ", skipping write.");
            return;
        }
        memory.put(address, value);
        logger.info("Wrote value " + value + " to address " + address);
        if (Math.random() < 0.1) { // Simulate wear
            wornOutCells++;
            logger.warning("Worn-out cell detected at address: " + address);
        }
    }

    public byte read(int address) {
        if (address >= capacity) {
            logger.severe("Read attempt to out of bounds address: " + address);
            throw new IndexOutOfBoundsException("Address out of bounds: " + address);
        }
        logger.info("Read value from address " + address + ": " + memory.getOrDefault(address, (byte) 0));
        return memory.getOrDefault(address, (byte) 0);
    }

    public int getWornOutCells() {
        return wornOutCells;
    }

    public void logInstance() {
        logger.info("EEPROM instance status - Capacity: " + capacity + ", Worn-out Cells: " + wornOutCells);
    }
}