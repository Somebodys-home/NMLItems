package io.github.NoOne.nMLItems;

import net.matrixcreations.libraries.MatrixColorAPI;

import java.util.ArrayList;
import java.util.List;

public class LoreFormatter {
    // returns a given string, broken down into separate strings by (length) into an array list
    public static ArrayList<String> linebreak(String string, int length) {
        ArrayList<String> breaks = new ArrayList<>();

        for (String string2 : string.split("\n")) {
            int startingIndex = 0;

            while (startingIndex < string2.length()) {
                // the ending index of the current string break is (length) or the length of the string
                int end = Math.min(string2.length(), startingIndex + length);

                // if there's more to the string, and it doesn't end on a space, move the end to the previous word
                if (end < string2.length() && string2.charAt(end) != ' ') {
                    int lastSpace = string2.lastIndexOf(' ', end);

                    if (lastSpace > startingIndex) {
                        end = lastSpace;
                    }
                }

                // actually getting that chunk of the string and making it gray
                String chunk = string2.substring(startingIndex, end).trim();

                // censoring swear words in abilities
                while (chunk.contains("&k")) {
                    int censorIndex = chunk.indexOf("&k");
                    String tempChunk = chunk.substring(censorIndex);
                    String censorWord = tempChunk.substring(0, tempChunk.indexOf(" ")); // the idea is the censored word would be "&kblah ", for example
                    String censoredWord = censorWord.replace("&", "§") + "§r§7";
                    int spaceIndex = tempChunk.indexOf(' ');

                    censorWord = spaceIndex == -1 ? tempChunk : tempChunk.substring(0, spaceIndex);
                    chunk = chunk.replace(censorWord, censoredWord);
                }

                breaks.add(chunk);
                startingIndex = end;

                while (startingIndex < string2.length() && string2.charAt(startingIndex) == ' ') {
                    startingIndex++;
                }
            }
        }

        return breaks;
    }

    public static ArrayList<String> linebreakLore(List<String> lore, int length) {
        return new ArrayList<>(){{
            for (String string2 : lore) {
                addAll(linebreak(string2, length));
            }
        }};
    }

    // colors every line of the given list of strings with the given string of color
    public static ArrayList<String> colorLore(List<String> lore, String color) {
        return new ArrayList<>(){{
            for (String string : lore) {
                add(MatrixColorAPI.process(color + string));
            }
        }};
    }


    public static String formatTime(int totalSeconds) {
        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;

        if (totalSeconds == 0) {
            return "";
        } else if (hours > 0) {
            return String.format("%02d:%02d:%02d", hours, minutes, seconds);
        } else {
            return String.format("%02d:%02d", minutes, seconds);
        }
    }
}
