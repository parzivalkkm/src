// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReflectionSupport.java

package com.google.j2objc.annotations;

import java.lang.annotation.Annotation;

public interface ReflectionSupport
    extends Annotation
{
    public static final class Level extends Enum
    {

        public static Level[] values()
        {
            return (Level[])$VALUES.clone();
        }

        public static Level valueOf(String name)
        {
            return (Level)Enum.valueOf(com/google/j2objc/annotations/ReflectionSupport$Level, name);
        }

        public static final Level NATIVE_ONLY;
        public static final Level FULL;
        private static final Level $VALUES[];

        static 
        {
            NATIVE_ONLY = new Level("NATIVE_ONLY", 0);
            FULL = new Level("FULL", 1);
            $VALUES = (new Level[] {
                NATIVE_ONLY, FULL
            });
        }

        private Level(String s, int i)
        {
            super(s, i);
        }
    }


    public abstract Level value();
}
