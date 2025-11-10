// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Field.java

package polyglot.types.reflect;

import java.io.*;
import polyglot.types.*;

// Referenced classes of package polyglot.types.reflect:
//            Attribute, ConstantValue, ClassFile, Constant

public class Field
{

    boolean isString(Type t)
    {
        return t.isClass() && t.toClass().isTopLevel() && t.toClass().fullName().equals("java.lang.String");
    }

    public int modifiers()
    {
        return modifiers;
    }

    public FieldInstance fieldInstance(TypeSystem ts, ClassType ct)
    {
        String name = (String)clazz.constants[this.name].value();
        String type = (String)clazz.constants[this.type].value();
        FieldInstance fi = ts.fieldInstance(ct.position(), ct, ts.flagsForBits(modifiers), clazz.typeForString(ts, type), name);
        Constant c = constantValue();
        if(c != null)
        {
            Object o = null;
            try
            {
                switch(c.tag())
                {
                case 8: // '\b'
                    o = getString();
                    break;

                case 3: // '\003'
                    o = new Integer(getInt());
                    break;

                case 5: // '\005'
                    o = new Long(getLong());
                    break;

                case 4: // '\004'
                    o = new Float(getFloat());
                    break;

                case 6: // '\006'
                    o = new Double(getDouble());
                    break;
                }
            }
            catch(SemanticException e)
            {
                throw new ClassFormatError("Unexpected constant pool entry.");
            }
            if(o != null)
                return fi.constantValue(o);
        }
        return fi;
    }

    boolean isSynthetic()
    {
        return synthetic;
    }

    Constant constantValue()
    {
        if(constantValue != null)
        {
            int index = constantValue.index;
            return clazz.constants[index];
        } else
        {
            return null;
        }
    }

    int getInt()
        throws SemanticException
    {
        Constant c = constantValue();
        if(c != null && c.tag() == 3)
        {
            Integer v = (Integer)c.value();
            return v.intValue();
        } else
        {
            throw new SemanticException("Could not find expected constant pool entry with tag INTEGER.");
        }
    }

    float getFloat()
        throws SemanticException
    {
        Constant c = constantValue();
        if(c != null && c.tag() == 4)
        {
            Float v = (Float)c.value();
            return v.floatValue();
        } else
        {
            throw new SemanticException("Could not find expected constant pool entry with tag FLOAT.");
        }
    }

    double getDouble()
        throws SemanticException
    {
        Constant c = constantValue();
        if(c != null && c.tag() == 6)
        {
            Double v = (Double)c.value();
            return v.doubleValue();
        } else
        {
            throw new SemanticException("Could not find expected constant pool entry with tag DOUBLE.");
        }
    }

    long getLong()
        throws SemanticException
    {
        Constant c = constantValue();
        if(c != null && c.tag() == 5)
        {
            Long v = (Long)c.value();
            return v.longValue();
        } else
        {
            throw new SemanticException("Could not find expected constant pool entry with tag LONG.");
        }
    }

    String getString()
        throws SemanticException
    {
        Constant c = constantValue();
        if(c != null && c.tag() == 8)
        {
            Integer i = (Integer)c.value();
            c = clazz.constants[i.intValue()];
            if(c != null && c.tag() == 1)
            {
                String v = (String)c.value();
                return v;
            }
        }
        throw new SemanticException("Could not find expected constant pool entry with tag STRING or UTF8.");
    }

    String name()
    {
        return (String)clazz.constants[name].value();
    }

    Field(DataInputStream in, ClassFile clazz)
        throws IOException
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
                if("ConstantValue".equals(name.value()))
                {
                    constantValue = new ConstantValue(in, nameIndex, length);
                    attrs[i] = constantValue;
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

    DataInputStream in;
    ClassFile clazz;
    int modifiers;
    int name;
    int type;
    Attribute attrs[];
    ConstantValue constantValue;
    boolean synthetic;
}
