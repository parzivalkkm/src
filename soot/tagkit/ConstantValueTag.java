// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstantValueTag.java

package soot.tagkit;

import java.util.Arrays;
import soot.jimple.Constant;

// Referenced classes of package soot.tagkit:
//            Tag

public abstract class ConstantValueTag
    implements Tag
{

    protected ConstantValueTag(byte bytes[])
    {
        this.bytes = bytes;
    }

    public byte[] getValue()
    {
        return bytes;
    }

    public abstract Constant getConstant();

    public abstract String toString();

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + Arrays.hashCode(bytes);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null || getClass() != obj.getClass())
        {
            return false;
        } else
        {
            ConstantValueTag other = (ConstantValueTag)obj;
            return Arrays.equals(bytes, other.bytes);
        }
    }

    protected final byte bytes[];
}
