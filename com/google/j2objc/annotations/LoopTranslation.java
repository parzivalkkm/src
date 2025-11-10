// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LoopTranslation.java

package com.google.j2objc.annotations;

import java.lang.annotation.Annotation;

public interface LoopTranslation
    extends Annotation
{
    public static final class LoopStyle extends Enum
    {

        public static LoopStyle[] values()
        {
            return (LoopStyle[])$VALUES.clone();
        }

        public static LoopStyle valueOf(String name)
        {
            return (LoopStyle)Enum.valueOf(com/google/j2objc/annotations/LoopTranslation$LoopStyle, name);
        }

        public static final LoopStyle JAVA_ITERATOR;
        public static final LoopStyle FAST_ENUMERATION;
        private static final LoopStyle $VALUES[];

        static 
        {
            JAVA_ITERATOR = new LoopStyle("JAVA_ITERATOR", 0);
            FAST_ENUMERATION = new LoopStyle("FAST_ENUMERATION", 1);
            $VALUES = (new LoopStyle[] {
                JAVA_ITERATOR, FAST_ENUMERATION
            });
        }

        private LoopStyle(String s, int i)
        {
            super(s, i);
        }
    }


    public abstract LoopStyle value();
}
