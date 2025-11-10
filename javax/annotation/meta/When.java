// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   When.java

package javax.annotation.meta;


public final class When extends Enum
{

    public static When[] values()
    {
        return (When[])$VALUES.clone();
    }

    public static When valueOf(String name)
    {
        return (When)Enum.valueOf(javax/annotation/meta/When, name);
    }

    private When(String s, int i)
    {
        super(s, i);
    }

    public static final When ALWAYS;
    public static final When UNKNOWN;
    public static final When MAYBE;
    public static final When NEVER;
    private static final When $VALUES[];

    static 
    {
        ALWAYS = new When("ALWAYS", 0);
        UNKNOWN = new When("UNKNOWN", 1);
        MAYBE = new When("MAYBE", 2);
        NEVER = new When("NEVER", 3);
        $VALUES = (new When[] {
            ALWAYS, UNKNOWN, MAYBE, NEVER
        });
    }
}
