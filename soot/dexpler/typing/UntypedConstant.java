// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UntypedConstant.java

package soot.dexpler.typing;

import soot.Type;
import soot.Value;
import soot.jimple.Constant;
import soot.util.Switch;

public abstract class UntypedConstant extends Constant
{

    public UntypedConstant()
    {
    }

    public Type getType()
    {
        throw new RuntimeException("no type yet!");
    }

    public void apply(Switch switch1)
    {
    }

    public abstract Value defineType(Type type);

    private static final long serialVersionUID = 0xf5b24ab20ff44d2dL;
}
