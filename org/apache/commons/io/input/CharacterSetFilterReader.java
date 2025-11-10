// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharacterSetFilterReader.java

package org.apache.commons.io.input;

import java.io.Reader;
import java.util.Collections;
import java.util.Set;

// Referenced classes of package org.apache.commons.io.input:
//            AbstractCharacterFilterReader

public class CharacterSetFilterReader extends AbstractCharacterFilterReader
{

    public CharacterSetFilterReader(Reader reader, Set skip)
    {
        super(reader);
        skipSet = skip != null ? Collections.unmodifiableSet(skip) : EMPTY_SET;
    }

    protected boolean filter(int ch)
    {
        return skipSet.contains(Integer.valueOf(ch));
    }

    private static final Set EMPTY_SET = Collections.emptySet();
    private final Set skipSet;

}
