package com.madafue.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class ShorthandConfig {

    private static Map<String, String> aliases = new HashMap<>();

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("shorthand.json");


    public static void load(){
        File configFile = CONFIG_PATH.toFile();
        if(!configFile.exists()){
            aliases = new HashMap<>();
            return;
        }

        try(FileReader reader = new FileReader(configFile)){

        } catch (IOException e){
            System.err.println("Could not load Shorthand config: " + e.getMessage());
            aliases = new HashMap<>();
        }
    }

    public static void save(){
        try (FileWriter writer = new FileWriter(CONFIG_PATH.toFile())){
            GSON.toJson(aliases, writer);
        }
        catch (IOException e){
            System.err.println("Could not save Shorthand config: " + e.getMessage());
        }
    }

    //safety public good idea methods

    public static Map<String, String> getAliases(){
        return aliases;
    }

    public static void addAlias(String alias, String value){
        aliases.put(alias, value);
        save();
    }

    public static boolean removeAlias(String alias){
        if(aliases.containsKey(alias)){
            aliases.remove(alias);
            save();
            return true;
        }
        return false;
    }

    public static boolean hasAlias(String alias){
        return aliases.containsKey(alias);
    }

}
