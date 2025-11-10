// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UpdateAction.java

package org.apache.commons.math3.ml.neuralnet;


// Referenced classes of package org.apache.commons.math3.ml.neuralnet:
//            Network

public interface UpdateAction
{

    public abstract void update(Network network, double ad[]);
}
