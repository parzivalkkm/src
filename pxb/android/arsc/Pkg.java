// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Pkg.java

package pxb.android.arsc;

import java.util.TreeMap;

// Referenced classes of package pxb.android.arsc:
//            Type, ResSpec

public class Pkg
{

    public Pkg(int id, String name)
    {
        types = new TreeMap();
        this.id = id;
        this.name = name;
    }

    public Type getType(int tid, String name, int entrySize)
    {
        Type type = (Type)types.get(Integer.valueOf(tid));
        if(type != null)
        {
            if(name != null)
            {
                if(type.name == null)
                    type.name = name;
                else
                if(!name.endsWith(type.name))
                    throw new RuntimeException();
                if(type.specs.length != entrySize)
                    throw new RuntimeException();
            }
        } else
        {
            type = new Type();
            type.id = tid;
            type.name = name;
            type.specs = new ResSpec[entrySize];
            types.put(Integer.valueOf(tid), type);
        }
        return type;
    }

    public final int id;
    public String name;
    public TreeMap types;
}
