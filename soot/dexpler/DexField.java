// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexField.java

package soot.dexpler;

import org.jf.dexlib2.iface.Field;
import org.jf.dexlib2.iface.value.*;
import soot.Scene;
import soot.SootField;
import soot.tagkit.*;

// Referenced classes of package soot.dexpler:
//            DexType

public class DexField
{

    private DexField()
    {
    }

    private static void addConstantTag(SootField df, Field sf)
    {
        Tag tag = null;
        EncodedValue ev = sf.getInitialValue();
        if(ev instanceof BooleanEncodedValue)
            tag = new IntegerConstantValueTag(((BooleanEncodedValue)ev).getValue() ? 1 : 0);
        else
        if(ev instanceof ByteEncodedValue)
            tag = new IntegerConstantValueTag(((ByteEncodedValue)ev).getValue());
        else
        if(ev instanceof CharEncodedValue)
            tag = new IntegerConstantValueTag(((CharEncodedValue)ev).getValue());
        else
        if(ev instanceof DoubleEncodedValue)
            tag = new DoubleConstantValueTag(((DoubleEncodedValue)ev).getValue());
        else
        if(ev instanceof FloatEncodedValue)
            tag = new FloatConstantValueTag(((FloatEncodedValue)ev).getValue());
        else
        if(ev instanceof IntEncodedValue)
            tag = new IntegerConstantValueTag(((IntEncodedValue)ev).getValue());
        else
        if(ev instanceof LongEncodedValue)
            tag = new LongConstantValueTag(((LongEncodedValue)ev).getValue());
        else
        if(ev instanceof ShortEncodedValue)
            tag = new IntegerConstantValueTag(((ShortEncodedValue)ev).getValue());
        else
        if(ev instanceof StringEncodedValue)
            tag = new StringConstantValueTag(((StringEncodedValue)ev).getValue());
        if(tag != null)
            df.addTag(tag);
    }

    public static SootField makeSootField(Field f)
    {
        String name = f.getName();
        soot.Type type = DexType.toSoot(f.getType());
        int flags = f.getAccessFlags();
        SootField sf = Scene.v().makeSootField(name, type, flags);
        addConstantTag(sf, f);
        return sf;
    }
}
