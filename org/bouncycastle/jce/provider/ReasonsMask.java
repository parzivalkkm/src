// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;


class ReasonsMask
{

    ReasonsMask(int i)
    {
        _reasons = i;
    }

    ReasonsMask()
    {
        this(0);
    }

    void addReasons(ReasonsMask reasonsmask)
    {
        _reasons = _reasons | reasonsmask.getReasons();
    }

    boolean isAllReasons()
    {
        return _reasons == allReasons._reasons;
    }

    ReasonsMask intersect(ReasonsMask reasonsmask)
    {
        ReasonsMask reasonsmask1 = new ReasonsMask();
        reasonsmask1.addReasons(new ReasonsMask(_reasons & reasonsmask.getReasons()));
        return reasonsmask1;
    }

    boolean hasNewReasons(ReasonsMask reasonsmask)
    {
        return (_reasons | reasonsmask.getReasons() ^ _reasons) != 0;
    }

    int getReasons()
    {
        return _reasons;
    }

    private int _reasons;
    static final ReasonsMask allReasons = new ReasonsMask(33023);

}
