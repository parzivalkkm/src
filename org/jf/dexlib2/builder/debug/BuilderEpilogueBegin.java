// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderEpilogueBegin.java

package org.jf.dexlib2.builder.debug;

import org.jf.dexlib2.DebugItemType;
import org.jf.dexlib2.builder.BuilderDebugItem;
import org.jf.dexlib2.iface.debug.EpilogueBegin;

public class BuilderEpilogueBegin extends BuilderDebugItem
    implements EpilogueBegin
{

    public BuilderEpilogueBegin()
    {
    }

    public int getDebugItemType()
    {
        return 8;
    }
}
