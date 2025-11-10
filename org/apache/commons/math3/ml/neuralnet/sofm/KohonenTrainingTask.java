// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KohonenTrainingTask.java

package org.apache.commons.math3.ml.neuralnet.sofm;

import java.util.Iterator;
import org.apache.commons.math3.ml.neuralnet.Network;

// Referenced classes of package org.apache.commons.math3.ml.neuralnet.sofm:
//            KohonenUpdateAction

public class KohonenTrainingTask
    implements Runnable
{

    public KohonenTrainingTask(Network net, Iterator featuresIterator, KohonenUpdateAction updateAction)
    {
        this.net = net;
        this.featuresIterator = featuresIterator;
        this.updateAction = updateAction;
    }

    public void run()
    {
        for(; featuresIterator.hasNext(); updateAction.update(net, (double[])featuresIterator.next()));
    }

    private final Network net;
    private final Iterator featuresIterator;
    private final KohonenUpdateAction updateAction;
}
