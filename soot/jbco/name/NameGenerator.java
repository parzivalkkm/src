// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NameGenerator.java

package soot.jbco.name;


public interface NameGenerator
{

    public abstract String generateName(int i);

    public static final int NAME_MAX_LENGTH = 21845;
}
