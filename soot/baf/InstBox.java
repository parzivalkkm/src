// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InstBox.java

package soot.baf;

import soot.AbstractUnitBox;
import soot.Unit;

// Referenced classes of package soot.baf:
//            Inst

class InstBox extends AbstractUnitBox
{

    InstBox(Inst s)
    {
        setUnit(s);
    }

    public boolean canContainUnit(Unit u)
    {
        return u == null || (u instanceof Inst);
    }
}
