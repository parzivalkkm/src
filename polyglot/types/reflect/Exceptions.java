// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Exceptions.java

package polyglot.types.reflect;

import java.io.DataInputStream;
import java.io.IOException;

// Referenced classes of package polyglot.types.reflect:
//            Attribute, ClassFile

public class Exceptions extends Attribute
{

    public Exceptions(ClassFile clazz, int nameIndex, int exceptions[])
    {
        super(nameIndex, 2 * exceptions.length + 2);
        this.clazz = clazz;
        this.exceptions = exceptions;
    }

    public Exceptions(ClassFile clazz, DataInputStream in, int nameIndex, int length)
        throws IOException
    {
        super(nameIndex, length);
        this.clazz = clazz;
        int count = in.readUnsignedShort();
        exceptions = new int[count];
        for(int i = 0; i < count; i++)
            exceptions[i] = in.readUnsignedShort();

    }

    int exceptions[];
    ClassFile clazz;
}
