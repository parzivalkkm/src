// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TLinkableAdapter.java

package gnu.trove.list;


// Referenced classes of package gnu.trove.list:
//            TLinkable

public abstract class TLinkableAdapter
    implements TLinkable
{

    public TLinkableAdapter()
    {
    }

    public TLinkable getNext()
    {
        return next;
    }

    public void setNext(TLinkable next)
    {
        this.next = next;
    }

    public TLinkable getPrevious()
    {
        return prev;
    }

    public void setPrevious(TLinkable prev)
    {
        this.prev = prev;
    }

    private volatile TLinkable next;
    private volatile TLinkable prev;
}
