// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JCommonXMLInfo.java

package org.jfree.xml;

import java.util.Arrays;
import org.jfree.JCommonInfo;
import org.jfree.ui.about.Contributor;
import org.jfree.ui.about.ProjectInfo;

public class JCommonXMLInfo extends ProjectInfo
{

    public static synchronized JCommonXMLInfo getInstance()
    {
        if(singleton == null)
            singleton = new JCommonXMLInfo();
        return singleton;
    }

    private JCommonXMLInfo()
    {
        JCommonInfo info = JCommonInfo.getInstance();
        setName("JCommon-XML");
        setVersion(info.getVersion());
        setInfo(info.getInfo());
        setCopyright(info.getCopyright());
        setLicenceName(info.getLicenceName());
        setLicenceText(info.getLicenceText());
        setContributors(Arrays.asList(new Contributor[] {
            new Contributor("David Gilbert", "david.gilbert@object-refinery.com"), new Contributor("Thomas Morgner", "taqua@users.sourceforge.net"), new Contributor("Peter Becker", "-")
        }));
        addLibrary(info);
    }

    private static JCommonXMLInfo singleton;
}
