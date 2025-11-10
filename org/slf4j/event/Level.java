// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Level.java

package org.slf4j.event;


// Referenced classes of package org.slf4j.event:
//            EventConstants

public final class Level extends Enum
{

    public static Level[] values()
    {
        return (Level[])$VALUES.clone();
    }

    public static Level valueOf(String name)
    {
        return (Level)Enum.valueOf(org/slf4j/event/Level, name);
    }

    private Level(String s1, int j, int i, String s)
    {
        super(s1, j);
        levelInt = i;
        levelStr = s;
    }

    public int toInt()
    {
        return levelInt;
    }

    public static Level intToLevel(int levelInt)
    {
        switch(levelInt)
        {
        case 0: // '\0'
            return TRACE;

        case 10: // '\n'
            return DEBUG;

        case 20: // '\024'
            return INFO;

        case 30: // '\036'
            return WARN;

        case 40: // '('
            return ERROR;
        }
        throw new IllegalArgumentException((new StringBuilder()).append("Level integer [").append(levelInt).append("] not recognized.").toString());
    }

    public String toString()
    {
        return levelStr;
    }

    private static Level[] $values()
    {
        return (new Level[] {
            ERROR, WARN, INFO, DEBUG, TRACE
        });
    }

    public static final Level ERROR = new Level("ERROR", 0, 40, "ERROR");
    public static final Level WARN = new Level("WARN", 1, 30, "WARN");
    public static final Level INFO = new Level("INFO", 2, 20, "INFO");
    public static final Level DEBUG = new Level("DEBUG", 3, 10, "DEBUG");
    public static final Level TRACE = new Level("TRACE", 4, 0, "TRACE");
    private final int levelInt;
    private final String levelStr;
    private static final Level $VALUES[] = $values();

}
