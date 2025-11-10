// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProcessManifest.java

package soot.jimple.infoflow.android.manifest;

import java.io.*;
import org.xmlpull.v1.XmlPullParserException;
import soot.jimple.infoflow.android.axml.AXmlNode;
import soot.jimple.infoflow.android.manifest.binary.BinaryManifestActivity;
import soot.jimple.infoflow.android.manifest.binary.BinaryManifestBroadcastReceiver;
import soot.jimple.infoflow.android.manifest.binary.BinaryManifestContentProvider;
import soot.jimple.infoflow.android.manifest.binary.BinaryManifestService;
import soot.jimple.infoflow.android.resources.ARSCFileParser;

// Referenced classes of package soot.jimple.infoflow.android.manifest:
//            BaseProcessManifest, IService, IContentProvider, IBroadcastReceiver, 
//            IActivity

public class ProcessManifest extends BaseProcessManifest
{

    public ProcessManifest(File apkFile, ARSCFileParser arscParser)
        throws IOException, XmlPullParserException
    {
        super(apkFile, arscParser);
    }

    public ProcessManifest(File apkFile)
        throws IOException, XmlPullParserException
    {
        super(apkFile);
    }

    public ProcessManifest(InputStream manifestIS, ARSCFileParser arscParser)
        throws IOException, XmlPullParserException
    {
        super(manifestIS, arscParser);
    }

    public ProcessManifest(String apkPath)
        throws IOException, XmlPullParserException
    {
        super(apkPath);
    }

    protected BaseProcessManifest.IComponentFactory createComponentFactory()
    {
        return new BaseProcessManifest.IComponentFactory() {

            public BinaryManifestActivity createActivity(AXmlNode node)
            {
                return new BinaryManifestActivity(node, ProcessManifest.this);
            }

            public BinaryManifestBroadcastReceiver createBroadcastReceiver(AXmlNode node)
            {
                return new BinaryManifestBroadcastReceiver(node, ProcessManifest.this);
            }

            public BinaryManifestContentProvider createContentProvider(AXmlNode node)
            {
                return new BinaryManifestContentProvider(node, ProcessManifest.this);
            }

            public BinaryManifestService createService(AXmlNode node)
            {
                return new BinaryManifestService(node, ProcessManifest.this);
            }

            public volatile IService createService(AXmlNode axmlnode)
            {
                return createService(axmlnode);
            }

            public volatile IContentProvider createContentProvider(AXmlNode axmlnode)
            {
                return createContentProvider(axmlnode);
            }

            public volatile IBroadcastReceiver createBroadcastReceiver(AXmlNode axmlnode)
            {
                return createBroadcastReceiver(axmlnode);
            }

            public volatile IActivity createActivity(AXmlNode axmlnode)
            {
                return createActivity(axmlnode);
            }

            final ProcessManifest this$0;

            
            {
                this.this$0 = ProcessManifest.this;
                super();
            }
        }
;
    }
}
