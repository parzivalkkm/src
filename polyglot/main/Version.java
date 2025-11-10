// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Version.java

package polyglot.main;


public abstract class Version
{

    public Version()
    {
    }

    public abstract String name();

    public abstract int major();

    public abstract int minor();

    public abstract int patch_level();

    public String toString()
    {
        return "" + major() + "." + minor() + "." + patch_level();
    }
}
