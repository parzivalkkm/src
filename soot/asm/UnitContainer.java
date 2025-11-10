// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnitContainer.java

package soot.asm;

import java.util.List;
import soot.*;
import soot.tagkit.Host;
import soot.tagkit.Tag;
import soot.util.Switch;

class UnitContainer
    implements Unit
{

    transient UnitContainer(Unit units[])
    {
        this.units = units;
    }

    Unit getFirstUnit()
    {
        Unit ret;
        for(ret = units[0]; ret instanceof UnitContainer; ret = ((UnitContainer)ret).units[0]);
        return ret;
    }

    public Object clone()
    {
        throw new UnsupportedOperationException();
    }

    public void apply(Switch sw)
    {
        throw new UnsupportedOperationException();
    }

    public List getTags()
    {
        throw new UnsupportedOperationException();
    }

    public Tag getTag(String aName)
    {
        throw new UnsupportedOperationException();
    }

    public void addTag(Tag t)
    {
        throw new UnsupportedOperationException();
    }

    public void removeTag(String name)
    {
        throw new UnsupportedOperationException();
    }

    public boolean hasTag(String aName)
    {
        throw new UnsupportedOperationException();
    }

    public void removeAllTags()
    {
        throw new UnsupportedOperationException();
    }

    public void addAllTagsOf(Host h)
    {
        throw new UnsupportedOperationException();
    }

    public List getUseBoxes()
    {
        throw new UnsupportedOperationException();
    }

    public List getDefBoxes()
    {
        throw new UnsupportedOperationException();
    }

    public List getUnitBoxes()
    {
        throw new UnsupportedOperationException();
    }

    public List getBoxesPointingToThis()
    {
        throw new UnsupportedOperationException();
    }

    public void addBoxPointingToThis(UnitBox b)
    {
        throw new UnsupportedOperationException();
    }

    public void removeBoxPointingToThis(UnitBox b)
    {
        throw new UnsupportedOperationException();
    }

    public void clearUnitBoxes()
    {
        throw new UnsupportedOperationException();
    }

    public List getUseAndDefBoxes()
    {
        throw new UnsupportedOperationException();
    }

    public boolean fallsThrough()
    {
        throw new UnsupportedOperationException();
    }

    public boolean branches()
    {
        throw new UnsupportedOperationException();
    }

    public void toString(UnitPrinter up)
    {
        throw new UnsupportedOperationException();
    }

    public void redirectJumpsToThisTo(Unit newLocation)
    {
        throw new UnsupportedOperationException();
    }

    public int getJavaSourceStartLineNumber()
    {
        throw new UnsupportedOperationException();
    }

    public int getJavaSourceStartColumnNumber()
    {
        throw new UnsupportedOperationException();
    }

    final Unit units[];
}
