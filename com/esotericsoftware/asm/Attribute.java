// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.esotericsoftware.asm;


// Referenced classes of package com.esotericsoftware.asm:
//            ClassReader, ByteVector, ClassWriter, Label

public class Attribute
{

    protected Attribute(String s)
    {
        type = s;
    }

    public boolean isUnknown()
    {
        return true;
    }

    public boolean isCodeAttribute()
    {
        return false;
    }

    protected Label[] getLabels()
    {
        return null;
    }

    protected Attribute read(ClassReader classreader, int i, int j, char ac[], int k, Label alabel[])
    {
        Attribute attribute = new Attribute(type);
        attribute.b = new byte[j];
        System.arraycopy(classreader.b, i, attribute.b, 0, j);
        return attribute;
    }

    protected ByteVector write(ClassWriter classwriter, byte abyte0[], int i, int j, int k)
    {
        ByteVector bytevector = new ByteVector();
        bytevector.a = b;
        bytevector.b = b.length;
        return bytevector;
    }

    final int a()
    {
        int i = 0;
        for(Attribute attribute = this; attribute != null; attribute = attribute.a)
            i++;

        return i;
    }

    final int a(ClassWriter classwriter, byte abyte0[], int i, int j, int k)
    {
        Attribute attribute = this;
        int l = 0;
        for(; attribute != null; attribute = attribute.a)
        {
            classwriter.newUTF8(attribute.type);
            l += attribute.write(classwriter, abyte0, i, j, k).b + 6;
        }

        return l;
    }

    final void a(ClassWriter classwriter, byte abyte0[], int i, int j, int k, ByteVector bytevector)
    {
        for(Attribute attribute = this; attribute != null; attribute = attribute.a)
        {
            ByteVector bytevector1 = attribute.write(classwriter, abyte0, i, j, k);
            bytevector.putShort(classwriter.newUTF8(attribute.type)).putInt(bytevector1.b);
            bytevector.putByteArray(bytevector1.a, 0, bytevector1.b);
        }

    }

    public final String type;
    byte b[];
    Attribute a;
}
