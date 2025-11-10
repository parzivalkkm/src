// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Message.scala

package scala.collection.script;

import scala.Product;
import scala.Serializable;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.collection.script:
//            Message, Location, NoLo$

public class Include
    implements Message, Product, Serializable
{

    public Location location()
    {
        return location;
    }

    public Object elem()
    {
        return elem;
    }

    public Include copy(Location location, Object elem)
    {
        return new Include(location, elem);
    }

    public Location copy$default$1()
    {
        return location();
    }

    public Object copy$default$2()
    {
        return elem();
    }

    public String productPrefix()
    {
        return "Include";
    }

    public int productArity()
    {
        return 2;
    }

    public Object productElement(int x$1)
    {
        x$1;
        JVM INSTR tableswitch 0 1: default 24
    //                   0 46
    //                   1 39;
           goto _L1 _L2 _L3
_L1:
        throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
_L3:
        elem();
          goto _L4
_L2:
        location();
_L4:
        return;
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof Include;
    }

    public int hashCode()
    {
        return ScalaRunTime$.MODULE$._hashCode(this);
    }

    public String toString()
    {
        return ScalaRunTime$.MODULE$._toString(this);
    }

    public boolean equals(Object x$1)
    {
        if(this == x$1) goto _L2; else goto _L1
_L1:
        boolean flag;
        if(x$1 instanceof Include)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        Location location1;
        Include include;
        Location location2;
        include = (Include)x$1;
        location2 = location();
        location2;
        location2;
        location1 = include.location();
        JVM INSTR ifnonnull 51;
           goto _L5 _L6
_L5:
        JVM INSTR pop ;
        if(location1 == null) goto _L8; else goto _L7
_L6:
        location1;
        equals();
        JVM INSTR ifeq 155;
           goto _L8 _L7
_L8:
        Object obj;
        Object obj1;
        Object obj2;
        obj2 = elem();
        obj1 = include.elem();
        obj = obj2;
        if((obj2 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false) || !include.canEqual(this)) goto _L7; else goto _L9
_L9:
        if(true) goto _L2; else goto _L4
_L7:
        if(true) goto _L4; else goto _L2
_L2:
        true;
          goto _L10
_L4:
        false;
_L10:
        return;
    }

    public Include(Location location, Object elem)
    {
        this.location = location;
        this.elem = elem;
        super();
        scala.Product.class.$init$(this);
    }

    public Include(Object elem)
    {
        this(((Location) (NoLo$.MODULE$)), elem);
    }

    private final Location location;
    private final Object elem;
}
