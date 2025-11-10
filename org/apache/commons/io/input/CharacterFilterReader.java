// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharacterFilterReader.java

package org.apache.commons.io.input;

import java.io.Reader;

// Referenced classes of package org.apache.commons.io.input:
//            AbstractCharacterFilterReader

public class CharacterFilterReader extends AbstractCharacterFilterReader
{

    public CharacterFilterReader(Reader reader, int skip)
    {
        super(reader);
        this.skip = skip;
    }

    protected boolean filter(int ch)
    {
        return ch == skip;
    }

    private final int skip;
}
