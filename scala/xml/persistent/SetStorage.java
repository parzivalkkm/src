// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SetStorage.scala

package scala.xml.persistent;

import java.io.File;
import scala.Serializable;
import scala.collection.Iterator;
import scala.collection.mutable.HashSet;
import scala.runtime.AbstractFunction1;
import scala.xml.Node;

// Referenced classes of package scala.xml.persistent:
//            CachedFileStorage

public class SetStorage extends CachedFileStorage
{

    public HashSet scala$xml$persistent$SetStorage$$theSet()
    {
        return scala$xml$persistent$SetStorage$$theSet;
    }

    private void scala$xml$persistent$SetStorage$$theSet_$eq(HashSet x$1)
    {
        scala$xml$persistent$SetStorage$$theSet = x$1;
    }

    public void $plus$eq(Node e)
    {
        SetStorage setstorage = this;
        JVM INSTR monitorenter ;
        dirty_$eq(true);
        scala$xml$persistent$SetStorage$$theSet().$plus$eq(e);
        this;
        JVM INSTR monitorexit ;
        return;
        setstorage;
        JVM INSTR monitorexit ;
        throw ;
    }

    public void $minus$eq(Node e)
    {
        SetStorage setstorage = this;
        JVM INSTR monitorenter ;
        dirty_$eq(true);
        scala$xml$persistent$SetStorage$$theSet().$minus$eq(e);
        this;
        JVM INSTR monitorexit ;
        return;
        setstorage;
        JVM INSTR monitorexit ;
        throw ;
    }

    public synchronized Iterator nodes()
    {
        return scala$xml$persistent$SetStorage$$theSet().iterator();
    }

    public SetStorage(File file)
    {
        super(file);
        scala$xml$persistent$SetStorage$$theSet = new HashSet();
        Iterator it = super.initialNodes();
        dirty_$eq(it.hasNext());
        it.foreach(new Serializable() {

            public final HashSet apply(Node x)
            {
                return $outer.scala$xml$persistent$SetStorage$$theSet().$plus$eq(x);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Node)v1);
            }

            public static final long serialVersionUID = 0L;
            private final SetStorage $outer;

            public 
            {
                if(SetStorage.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = SetStorage.this;
                    super();
                    return;
                }
            }
        }
);
    }

    private HashSet scala$xml$persistent$SetStorage$$theSet;
}
