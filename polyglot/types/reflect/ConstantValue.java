// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstantValue.java

package polyglot.types.reflect;

import java.io.DataInputStream;
import java.io.IOException;

// Referenced classes of package polyglot.types.reflect:
//            Attribute

class ConstantValue extends Attribute
{

    ConstantValue(DataInputStream in, int nameIndex, int length)
        throws IOException
    {
        super(nameIndex, length);
        index = in.readUnsignedShort();
    }

    int index;
}
