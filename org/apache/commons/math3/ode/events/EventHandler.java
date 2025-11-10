// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EventHandler.java

package org.apache.commons.math3.ode.events;


public interface EventHandler
{
    public static final class Action extends Enum
    {

        public static Action[] values()
        {
            return (Action[])$VALUES.clone();
        }

        public static Action valueOf(String name)
        {
            return (Action)Enum.valueOf(org/apache/commons/math3/ode/events/EventHandler$Action, name);
        }

        public static final Action STOP;
        public static final Action RESET_STATE;
        public static final Action RESET_DERIVATIVES;
        public static final Action CONTINUE;
        private static final Action $VALUES[];

        static 
        {
            STOP = new Action("STOP", 0);
            RESET_STATE = new Action("RESET_STATE", 1);
            RESET_DERIVATIVES = new Action("RESET_DERIVATIVES", 2);
            CONTINUE = new Action("CONTINUE", 3);
            $VALUES = (new Action[] {
                STOP, RESET_STATE, RESET_DERIVATIVES, CONTINUE
            });
        }

        private Action(String s, int i)
        {
            super(s, i);
        }
    }


    public abstract void init(double d, double ad[], double d1);

    public abstract double g(double d, double ad[]);

    public abstract Action eventOccurred(double d, double ad[], boolean flag);

    public abstract void resetState(double d, double ad[]);
}
