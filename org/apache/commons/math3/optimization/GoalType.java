// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GoalType.java

package org.apache.commons.math3.optimization;

import java.io.Serializable;

/**
 * @deprecated Class GoalType is deprecated
 */

public final class GoalType extends Enum
    implements Serializable
{

    public static GoalType[] values()
    {
        return (GoalType[])$VALUES.clone();
    }

    public static GoalType valueOf(String name)
    {
        return (GoalType)Enum.valueOf(org/apache/commons/math3/optimization/GoalType, name);
    }

    private GoalType(String s, int i)
    {
        super(s, i);
    }

    public static final GoalType MAXIMIZE;
    public static final GoalType MINIMIZE;
    private static final GoalType $VALUES[];

    static 
    {
        MAXIMIZE = new GoalType("MAXIMIZE", 0);
        MINIMIZE = new GoalType("MINIMIZE", 1);
        $VALUES = (new GoalType[] {
            MAXIMIZE, MINIMIZE
        });
    }
}
