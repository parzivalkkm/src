// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Method.java

package polyglot.types.reflect;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import polyglot.types.*;

// Referenced classes of package polyglot.types.reflect:
//            Attribute, Exceptions, ClassFile, Constant, 
//            Field

public class Method
{

    public Method(DataInputStream in, ClassFile clazz)
    {
        this.clazz = clazz;
        this.in = in;
    }

    public void initialize()
        throws IOException
    {
        modifiers = in.readUnsignedShort();
        this.name = in.readUnsignedShort();
        type = in.readUnsignedShort();
        int numAttributes = in.readUnsignedShort();
        attrs = new Attribute[numAttributes];
        for(int i = 0; i < numAttributes; i++)
        {
            int nameIndex = in.readUnsignedShort();
            int length = in.readInt();
            Constant name = clazz.constants[nameIndex];
            if(name != null)
            {
                if("Exceptions".equals(name.value()))
                {
                    exceptions = new Exceptions(clazz, in, nameIndex, length);
                    attrs[i] = exceptions;
                }
                if("Synthetic".equals(name.value()))
                    synthetic = true;
            }
            if(attrs[i] != null)
                continue;
            long n = in.skip(length);
            if(n != (long)length)
                throw new EOFException();
        }

    }

    boolean isSynthetic()
    {
        return synthetic;
    }

    String name()
    {
        return (String)clazz.constants[name].value();
    }

    public MethodInstance methodInstance(TypeSystem ts, ClassType ct)
    {
        String name = (String)clazz.constants[this.name].value();
        String type = (String)clazz.constants[this.type].value();
        if(type.charAt(0) != '(')
            throw new ClassFormatError("Bad method type descriptor.");
        int index = type.indexOf(')', 1);
        List argTypes = clazz.typeListForString(ts, type.substring(1, index));
        polyglot.types.Type returnType = clazz.typeForString(ts, type.substring(index + 1));
        List excTypes = new ArrayList();
        if(exceptions != null)
        {
            for(int i = 0; i < exceptions.exceptions.length; i++)
            {
                String s = clazz.classNameCP(exceptions.exceptions[i]);
                excTypes.add(clazz.quietTypeForName(ts, s));
            }

        }
        return ts.methodInstance(ct.position(), ct, ts.flagsForBits(modifiers), returnType, name, argTypes, excTypes);
    }

    public ConstructorInstance constructorInstance(TypeSystem ts, ClassType ct, Field fields[])
    {
        MethodInstance mi = methodInstance(ts, ct);
        List formals = mi.formalTypes();
        if(ct.isInnerClass())
        {
            int numSynthetic = 0;
            for(int i = 0; i < fields.length; i++)
                if(fields[i].isSynthetic())
                    numSynthetic++;

            if(numSynthetic <= formals.size())
                formals = formals.subList(numSynthetic, formals.size());
        }
        return ts.constructorInstance(mi.position(), ct, mi.flags(), formals, mi.throwTypes());
    }

    protected ClassFile clazz;
    protected DataInputStream in;
    protected int modifiers;
    protected int name;
    protected int type;
    protected Attribute attrs[];
    protected Exceptions exceptions;
    protected boolean synthetic;
}
