// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimulatedCodeElementTag.java

package soot.jimple.infoflow.entryPointCreators;

import soot.tagkit.AttributeValueException;
import soot.tagkit.Tag;

public class SimulatedCodeElementTag
    implements Tag
{

    private SimulatedCodeElementTag()
    {
    }

    public String getName()
    {
        return "SimulatedCodeElementTag";
    }

    public byte[] getValue()
        throws AttributeValueException
    {
        return null;
    }

    public static final String TAG_NAME = "SimulatedCodeElementTag";
    public static SimulatedCodeElementTag TAG = new SimulatedCodeElementTag();

}
