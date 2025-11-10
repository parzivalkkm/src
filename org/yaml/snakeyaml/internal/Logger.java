// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Logger.java

package org.yaml.snakeyaml.internal;


public class Logger
{
    public static final class Level extends Enum
    {

        public static Level[] values()
        {
            return (Level[])$VALUES.clone();
        }

        public static Level valueOf(String name)
        {
            return (Level)Enum.valueOf(org/yaml/snakeyaml/internal/Logger$Level, name);
        }

        public static final Level WARNING;
        private final java.util.logging.Level level;
        private static final Level $VALUES[];

        static 
        {
            WARNING = new Level("WARNING", 0, java.util.logging.Level.FINE);
            $VALUES = (new Level[] {
                WARNING
            });
        }


        private Level(String s, int i, java.util.logging.Level level)
        {
            super(s, i);
            this.level = level;
        }
    }


    private Logger(String name)
    {
        logger = java.util.logging.Logger.getLogger(name);
    }

    public static Logger getLogger(String name)
    {
        return new Logger(name);
    }

    public boolean isLoggable(Level level)
    {
        return logger.isLoggable(level.level);
    }

    public void warn(String msg)
    {
        logger.log(Level.WARNING.level, msg);
    }

    private final java.util.logging.Logger logger;
}
