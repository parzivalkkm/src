// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableLineNumber.java

package org.jf.dexlib2.immutable.debug;

import org.jf.dexlib2.DebugItemType;
import org.jf.dexlib2.iface.debug.LineNumber;

// Referenced classes of package org.jf.dexlib2.immutable.debug:
//            ImmutableDebugItem

public class ImmutableLineNumber extends ImmutableDebugItem
    implements LineNumber
{

    public ImmutableLineNumber(int codeAddress, int lineNumber)
    {
        super(codeAddress);
        this.lineNumber = lineNumber;
    }

    public static ImmutableLineNumber of(LineNumber lineNumber)
    {
        if(lineNumber instanceof ImmutableLineNumber)
            return (ImmutableLineNumber)lineNumber;
        else
            return new ImmutableLineNumber(lineNumber.getCodeAddress(), lineNumber.getLineNumber());
    }

    public int getLineNumber()
    {
        return lineNumber;
    }

    public int getDebugItemType()
    {
        return 10;
    }

    protected final int lineNumber;
}
