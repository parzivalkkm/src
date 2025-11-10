// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FIFOQueue.java

package soot.jimple.spark.ondemand.genericutil;


public final class FIFOQueue
{

    public FIFOQueue(int initialSize_)
    {
        _buf = new Object[initialSize_];
    }

    public FIFOQueue()
    {
        this(10);
    }

    public boolean push(Object obj_)
    {
        return add(obj_);
    }

    public boolean add(Object obj_)
    {
        _buf[_bottom] = obj_;
        _bottom = _bottom != _buf.length - 1 ? _bottom + 1 : 0;
        if(_bottom == _top)
        {
            int oldLen = _buf.length;
            int newLen = oldLen * 2;
            Object newBuf[] = new Object[newLen];
            int topToEnd = oldLen - _top;
            int newTop = newLen - topToEnd;
            System.arraycopy(((Object) (_buf)), 0, ((Object) (newBuf)), 0, _top);
            System.arraycopy(((Object) (_buf)), _top, ((Object) (newBuf)), newTop, topToEnd);
            _buf = newBuf;
            _top = newTop;
            return true;
        } else
        {
            return false;
        }
    }

    public Object pop()
    {
        return remove();
    }

    public Object remove()
    {
        if(_bottom == _top)
        {
            return null;
        } else
        {
            Object ret = _buf[_top];
            _top = _top != _buf.length - 1 ? _top + 1 : 0;
            return ret;
        }
    }

    public boolean isEmpty()
    {
        return _bottom == _top;
    }

    public String toString()
    {
        return (new StringBuilder()).append(_bottom).append(" ").append(_top).toString();
    }

    public void clear()
    {
        _bottom = 0;
        _top = 0;
    }

    private Object _buf[];
    private int _top;
    private int _bottom;
}
