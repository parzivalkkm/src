// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractTrap.java

package soot;

import java.io.*;
import java.util.*;

// Referenced classes of package soot:
//            UnitBox, Trap, Scene, SootClass, 
//            Unit

public class AbstractTrap
    implements Trap, Serializable
{

    protected AbstractTrap(SootClass exception, UnitBox beginUnitBox, UnitBox endUnitBox, UnitBox handlerUnitBox)
    {
        this.exception = exception;
        this.beginUnitBox = beginUnitBox;
        this.endUnitBox = endUnitBox;
        this.handlerUnitBox = handlerUnitBox;
        unitBoxes = Collections.unmodifiableList(Arrays.asList(new UnitBox[] {
            beginUnitBox, endUnitBox, handlerUnitBox
        }));
    }

    public Unit getBeginUnit()
    {
        return beginUnitBox.getUnit();
    }

    public Unit getEndUnit()
    {
        return endUnitBox.getUnit();
    }

    public Unit getHandlerUnit()
    {
        return handlerUnitBox.getUnit();
    }

    public UnitBox getHandlerUnitBox()
    {
        return handlerUnitBox;
    }

    public UnitBox getBeginUnitBox()
    {
        return beginUnitBox;
    }

    public UnitBox getEndUnitBox()
    {
        return endUnitBox;
    }

    public List getUnitBoxes()
    {
        return unitBoxes;
    }

    public void clearUnitBoxes()
    {
        UnitBox box;
        for(Iterator iterator = getUnitBoxes().iterator(); iterator.hasNext(); box.setUnit(null))
            box = (UnitBox)iterator.next();

    }

    public SootClass getException()
    {
        return exception;
    }

    public void setBeginUnit(Unit beginUnit)
    {
        beginUnitBox.setUnit(beginUnit);
    }

    public void setEndUnit(Unit endUnit)
    {
        endUnitBox.setUnit(endUnit);
    }

    public void setHandlerUnit(Unit handlerUnit)
    {
        handlerUnitBox.setUnit(handlerUnit);
    }

    public void setException(SootClass exception)
    {
        this.exception = exception;
    }

    public Object clone()
    {
        throw new RuntimeException();
    }

    private void readObject(ObjectInputStream in)
        throws IOException, ClassNotFoundException
    {
        in.defaultReadObject();
        exception = Scene.v().getSootClass((String)in.readObject());
    }

    private void writeObject(ObjectOutputStream out)
        throws IOException
    {
        out.defaultWriteObject();
        out.writeObject(exception.getName());
    }

    protected transient SootClass exception;
    protected UnitBox beginUnitBox;
    protected UnitBox endUnitBox;
    protected UnitBox handlerUnitBox;
    protected List unitBoxes;
}
