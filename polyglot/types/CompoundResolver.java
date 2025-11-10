// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CompoundResolver.java

package polyglot.types;


// Referenced classes of package polyglot.types:
//            NoClassException, TopLevelResolver, SemanticException, Named

public class CompoundResolver
    implements TopLevelResolver
{

    public CompoundResolver(TopLevelResolver head, TopLevelResolver tail)
    {
        this.head = head;
        this.tail = tail;
    }

    public String toString()
    {
        return "(compound " + head + " " + tail + ")";
    }

    public boolean packageExists(String name)
    {
        return head.packageExists(name) || tail.packageExists(name);
    }

    public Named find(String name)
        throws SemanticException
    {
        return head.find(name);
        NoClassException e;
        e;
        return tail.find(name);
    }

    TopLevelResolver head;
    TopLevelResolver tail;
}
