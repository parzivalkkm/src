// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlowDroidEssentialMethodTag.java

package soot.jimple.infoflow.cfg;

import soot.tagkit.AttributeValueException;
import soot.tagkit.Tag;

public class FlowDroidEssentialMethodTag
    implements Tag
{

    public FlowDroidEssentialMethodTag()
    {
    }

    public String getName()
    {
        return "fd_essential_method";
    }

    public byte[] getValue()
        throws AttributeValueException
    {
        return null;
    }

    public static final String TAG_NAME = "fd_essential_method";
}
