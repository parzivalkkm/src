// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BinaryManifestContentProvider.java

package soot.jimple.infoflow.android.manifest.binary;

import soot.jimple.infoflow.android.axml.AXmlNode;
import soot.jimple.infoflow.android.manifest.BaseProcessManifest;
import soot.jimple.infoflow.android.manifest.IContentProvider;

// Referenced classes of package soot.jimple.infoflow.android.manifest.binary:
//            AbstractBinaryAndroidComponent

public class BinaryManifestContentProvider extends AbstractBinaryAndroidComponent
    implements IContentProvider
{

    public BinaryManifestContentProvider(AXmlNode node, BaseProcessManifest manifest)
    {
        super(node, manifest);
    }
}
