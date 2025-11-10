// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Atom.scala

package scala.xml;

import scala.*;
import scala.collection.Seq;
import scala.collection.Seq$;
import scala.collection.generic.GenericCompanion;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.xml:
//            SpecialNode, Equality, Utility$

public class Atom extends SpecialNode
    implements Serializable
{

    public Object data()
    {
        return data;
    }

    public Seq basisForHashCode()
    {
        return (Seq)Seq$.MODULE$.apply(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            data()
        }))));
    }

    public boolean strict_$eq$eq(Equality other)
    {
        boolean flag;
        Object obj2;
        if(other instanceof Atom)
        {
            Atom atom = (Atom)other;
            Object obj;
            Object obj1;
            obj2 = data();
            obj1 = atom.data();
            obj = obj2;
            if(obj2 != obj1 ? obj != null ? (obj instanceof Number) ? BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? BoxesRunTime.equalsCharObject((Character)obj, obj1) : obj.equals(obj1) : false : true)
                flag = true;
            else
                flag = false;
        } else
        {
            flag = false;
        }
        return flag;
    }

    public boolean canEqual(Object other)
    {
        boolean flag;
        if(other instanceof Atom)
            flag = true;
        else
            flag = false;
        return flag;
    }

    public final boolean doCollectNamespaces()
    {
        return false;
    }

    public final boolean doTransform()
    {
        return false;
    }

    public String label()
    {
        return "#PCDATA";
    }

    public StringBuilder buildString(StringBuilder sb)
    {
        return Utility$.MODULE$.escape(data().toString(), sb);
    }

    public String text()
    {
        return data().toString();
    }

    public Atom(Object data)
    {
        this.data = data;
        super();
        if(data == null)
            throw new IllegalArgumentException((new StringBuilder()).append("cannot construct ").append(getClass().getSimpleName()).append(" with null").toString());
        else
            return;
    }

    private final Object data;
}
