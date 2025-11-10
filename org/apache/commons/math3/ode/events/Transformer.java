// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Transformer.java

package org.apache.commons.math3.ode.events;

import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Precision;

abstract class Transformer extends Enum
{

    public static Transformer[] values()
    {
        return (Transformer[])$VALUES.clone();
    }

    public static Transformer valueOf(String name)
    {
        return (Transformer)Enum.valueOf(org/apache/commons/math3/ode/events/Transformer, name);
    }

    private Transformer(String s, int i)
    {
        super(s, i);
    }

    protected abstract double transformed(double d);


    public static final Transformer UNINITIALIZED;
    public static final Transformer PLUS;
    public static final Transformer MINUS;
    public static final Transformer MIN;
    public static final Transformer MAX;
    private static final Transformer $VALUES[];

    static 
    {
        UNINITIALIZED = new Transformer("UNINITIALIZED", 0) {

            protected double transformed(double g)
            {
                return 0.0D;
            }

        }
;
        PLUS = new Transformer("PLUS", 1) {

            protected double transformed(double g)
            {
                return g;
            }

        }
;
        MINUS = new Transformer("MINUS", 2) {

            protected double transformed(double g)
            {
                return -g;
            }

        }
;
        MIN = new Transformer("MIN", 3) {

            protected double transformed(double g)
            {
                return FastMath.min(-Precision.SAFE_MIN, FastMath.min(-g, g));
            }

        }
;
        MAX = new Transformer("MAX", 4) {

            protected double transformed(double g)
            {
                return FastMath.max(Precision.SAFE_MIN, FastMath.max(-g, g));
            }

        }
;
        $VALUES = (new Transformer[] {
            UNINITIALIZED, PLUS, MINUS, MIN, MAX
        });
    }
}
