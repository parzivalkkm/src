// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractNameGenerator.java

package soot.jbco.name;

import soot.jbco.util.Rand;

// Referenced classes of package soot.jbco.name:
//            NameGenerator

public abstract class AbstractNameGenerator
    implements NameGenerator
{

    public AbstractNameGenerator()
    {
    }

    public String generateName(int size)
    {
        if(size > 21845)
            throw new IllegalArgumentException("Cannot generate junk name: too long for JVM.");
        char chars[][] = getChars();
        int index = Rand.getInt(chars.length);
        int length = chars[index].length;
        char newName[] = new char[size];
        do
            newName[0] = chars[index][Rand.getInt(length)];
        while(!Character.isJavaIdentifierStart(newName[0]));
        for(int i = 1; i < newName.length; i++)
        {
            int rand = Rand.getInt(length);
            newName[i] = chars[index][rand];
        }

        return String.valueOf(newName);
    }

    protected abstract char[][] getChars();
}
