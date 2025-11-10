// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderPrologueEnd.java

package org.jf.dexlib2.builder.debug;

import org.jf.dexlib2.DebugItemType;
import org.jf.dexlib2.builder.BuilderDebugItem;
import org.jf.dexlib2.iface.debug.PrologueEnd;

public class BuilderPrologueEnd extends BuilderDebugItem
    implements PrologueEnd
{

    public BuilderPrologueEnd()
    {
    }

    public int getDebugItemType()
    {
        return 7;
    }
}
