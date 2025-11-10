// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Enum.java

package polyglot.util;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

// Referenced classes of package polyglot.util:
//            InternalCompilerError

public class Enum
    implements Serializable
{
    private static class EnumKey
    {

        public boolean equals(Object o)
        {
            return (o instanceof EnumKey) && e.name.equals(((EnumKey)o).e.name) && e.getClass() == ((EnumKey)o).e.getClass();
        }

        public int hashCode()
        {
            return e.getClass().hashCode() ^ e.name.hashCode();
        }

        public String toString()
        {
            return e.toString();
        }

        Enum e;

        EnumKey(Enum e)
        {
            this.e = e;
        }
    }


    protected Enum(String name)
    {
        this.name = name;
        if(intern() != this)
            throw new InternalCompilerError("Duplicate enum \"" + name + "\"");
        else
            return;
    }

    private Enum()
    {
    }

    public int hashCode()
    {
        return name.hashCode();
    }

    public boolean equals(Object o)
    {
        return this == o;
    }

    public String toString()
    {
        return name;
    }

    public Enum intern()
    {
        EnumKey k = new EnumKey(this);
        Enum e = (Enum)cache.get(k);
        if(e == null)
        {
            cache.put(k, this);
            return this;
        } else
        {
            return e;
        }
    }

    private String name;
    private static Map cache = new HashMap();


}
