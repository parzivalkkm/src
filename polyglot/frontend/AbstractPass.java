// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractPass.java

package polyglot.frontend;


// Referenced classes of package polyglot.frontend:
//            Pass

public abstract class AbstractPass
    implements Pass
{

    public AbstractPass(Pass.ID id)
    {
        exclusive_time = 0L;
        inclusive_time = 0L;
        this.id = id;
    }

    public Pass.ID id()
    {
        return id;
    }

    public String name()
    {
        return id.toString();
    }

    public abstract boolean run();

    public void toggleTimers(boolean exclusive_only)
    {
        if(!exclusive_only)
            inclusive_time = System.currentTimeMillis() - inclusive_time;
        exclusive_time = System.currentTimeMillis() - exclusive_time;
    }

    public void resetTimers()
    {
        inclusive_time = 0L;
        exclusive_time = 0L;
    }

    public long exclusiveTime()
    {
        return exclusive_time;
    }

    public long inclusiveTime()
    {
        return inclusive_time;
    }

    public String toString()
    {
        return getClass().getName() + ":" + id;
    }

    protected Pass.ID id;
    protected long exclusive_time;
    protected long inclusive_time;
}
