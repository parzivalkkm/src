// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringAdd.scala

package scala.runtime;

import scala.collection.mutable.StringBuilder;

// Referenced classes of package scala.runtime:
//            StringAdd, BoxesRunTime

public final class StringAdd$
{

    public final String $plus$extension(Object $this, String other)
    {
        return (new StringBuilder()).append(String.valueOf($this)).append(other).toString();
    }

    public final int hashCode$extension(Object $this)
    {
        return $this.hashCode();
    }

    public final boolean equals$extension(Object $this, Object x$1)
    {
        boolean flag;
        if(x$1 instanceof StringAdd)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L2; else goto _L1
_L1:
        Object obj = x$1 != null ? ((StringAdd)x$1).self() : null;
        if($this != obj ? $this != null ? ($this instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)$this, obj) : ($this instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)$this, obj) : !$this.equals(obj) : true : false) goto _L2; else goto _L3
_L3:
        true;
          goto _L4
_L2:
        false;
_L4:
        return;
    }

    private StringAdd$()
    {
    }

    public static final StringAdd$ MODULE$ = this;

    static 
    {
        new StringAdd$();
    }
}
