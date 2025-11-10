// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TryCatchTag.java

package soot.tagkit;

import java.util.HashMap;
import java.util.Map;
import soot.Unit;

// Referenced classes of package soot.tagkit:
//            Tag, AttributeValueException

public class TryCatchTag
    implements Tag
{

    public TryCatchTag()
    {
        handlerUnitToFallThroughUnit = new HashMap();
    }

    public void register(Unit handler, Unit fallThrough)
    {
        handlerUnitToFallThroughUnit.put(handler, fallThrough);
    }

    public Unit getFallThroughUnitOf(Unit handlerUnit)
    {
        return (Unit)handlerUnitToFallThroughUnit.get(handlerUnit);
    }

    public String getName()
    {
        return "TryCatchTag";
    }

    public byte[] getValue()
        throws AttributeValueException
    {
        throw new UnsupportedOperationException();
    }

    public static final String NAME = "TryCatchTag";
    protected Map handlerUnitToFallThroughUnit;
}
