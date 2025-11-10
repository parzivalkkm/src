// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderSwitchElement.java

package org.jf.dexlib2.builder.instruction;

import org.jf.dexlib2.builder.*;
import org.jf.dexlib2.iface.instruction.SwitchElement;

public class BuilderSwitchElement
    implements SwitchElement
{

    public BuilderSwitchElement(BuilderSwitchPayload parent, int key, Label target)
    {
        this.parent = parent;
        this.key = key;
        this.target = target;
    }

    public int getKey()
    {
        return key;
    }

    public int getOffset()
    {
        return target.getCodeAddress() - parent.getReferrer().getCodeAddress();
    }

    public Label getTarget()
    {
        return target;
    }

    BuilderSwitchPayload parent;
    private final int key;
    private final Label target;
}
