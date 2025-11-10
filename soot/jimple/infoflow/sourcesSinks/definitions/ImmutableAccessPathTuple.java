// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableAccessPathTuple.java

package soot.jimple.infoflow.sourcesSinks.definitions;


// Referenced classes of package soot.jimple.infoflow.sourcesSinks.definitions:
//            AccessPathTuple

public class ImmutableAccessPathTuple extends AccessPathTuple
{

    public ImmutableAccessPathTuple(AccessPathTuple parent)
    {
        super(parent);
    }

    public void setDescription(String description)
    {
        throw new RuntimeException("Immutable object cannot be modified");
    }
}
