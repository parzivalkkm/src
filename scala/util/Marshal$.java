// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Marshal.scala

package scala.util;

import java.io.*;
import scala.collection.mutable.StringBuilder;
import scala.reflect.ClassTag;

/**
 * @deprecated Class Marshal$ is deprecated
 */

public final class Marshal$
{

    public byte[] dump(Object o, ClassTag t)
    {
        ByteArrayOutputStream ba = new ByteArrayOutputStream(512);
        ObjectOutputStream out = new ObjectOutputStream(ba);
        out.writeObject(t);
        out.writeObject(o);
        out.close();
        return ba.toByteArray();
    }

    public Object load(byte buffer[], ClassTag expected)
        throws IOException, ClassCastException, ClassNotFoundException
    {
        ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(buffer));
        ClassTag found = (ClassTag)in.readObject();
        try
        {
            found.runtimeClass().asSubclass(expected.runtimeClass());
            return in.readObject();
        }
        catch(ClassCastException _ex)
        {
            in.close();
        }
        throw new ClassCastException((new StringBuilder()).append("type mismatch;\n found   : ").append(found).append("\n required: ").append(expected).toString());
    }

    private Marshal$()
    {
    }

    public static final Marshal$ MODULE$ = this;

    static 
    {
        new Marshal$();
    }
}
