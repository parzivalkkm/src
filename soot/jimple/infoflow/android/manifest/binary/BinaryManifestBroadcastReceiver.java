// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BinaryManifestBroadcastReceiver.java

package soot.jimple.infoflow.android.manifest.binary;

import soot.jimple.infoflow.android.axml.AXmlNode;
import soot.jimple.infoflow.android.manifest.BaseProcessManifest;
import soot.jimple.infoflow.android.manifest.IBroadcastReceiver;

// Referenced classes of package soot.jimple.infoflow.android.manifest.binary:
//            AbstractBinaryAndroidComponent

public class BinaryManifestBroadcastReceiver extends AbstractBinaryAndroidComponent
    implements IBroadcastReceiver
{

    public BinaryManifestBroadcastReceiver(AXmlNode node, BaseProcessManifest manifest)
    {
        super(node, manifest);
    }
}
