// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Var.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

// Referenced classes of package jas:
//            GenericAttr, jasError, ClassEnv, ConstAttr, 
//            SyntheticAttr, DeprecatedAttr, SignatureAttr, VisibilityAnnotationAttr, 
//            CP

public class Var
{

    public Var(short vacc, CP name, CP sig, ConstAttr cattr)
    {
        synth_attr = null;
        dep_attr = null;
        sig_attr = null;
        vis_annot_attr = null;
        invis_annot_attr = null;
        genericAttrs = new Vector();
        var_acc = vacc;
        this.name = name;
        this.sig = sig;
        const_attr = cattr;
    }

    public Var(short vacc, CP name, CP sig, ConstAttr cattr, SyntheticAttr sattr)
    {
        synth_attr = null;
        dep_attr = null;
        sig_attr = null;
        vis_annot_attr = null;
        invis_annot_attr = null;
        genericAttrs = new Vector();
        var_acc = vacc;
        this.name = name;
        this.sig = sig;
        const_attr = cattr;
        synth_attr = sattr;
    }

    public void addGenericAttr(GenericAttr g)
    {
        genericAttrs.addElement(g);
    }

    public void addDeprecatedAttr(DeprecatedAttr d)
    {
        dep_attr = d;
    }

    public void addSignatureAttr(SignatureAttr s)
    {
        sig_attr = s;
    }

    public void addVisibilityAnnotationAttrVis(VisibilityAnnotationAttr v)
    {
        vis_annot_attr = v;
    }

    public void addVisibilityAnnotationAttrInvis(VisibilityAnnotationAttr v)
    {
        invis_annot_attr = v;
    }

    void resolve(ClassEnv e)
    {
        e.addCPItem(name);
        e.addCPItem(sig);
        if(const_attr != null)
            const_attr.resolve(e);
        if(synth_attr != null)
            synth_attr.resolve(e);
        if(dep_attr != null)
            dep_attr.resolve(e);
        if(sig_attr != null)
            sig_attr.resolve(e);
        if(vis_annot_attr != null)
            vis_annot_attr.resolve(e);
        if(invis_annot_attr != null)
            invis_annot_attr.resolve(e);
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeShort(var_acc);
        out.writeShort(e.getCPIndex(name));
        out.writeShort(e.getCPIndex(sig));
        int attrCnt = genericAttrs.size();
        if(const_attr != null)
            attrCnt++;
        if(synth_attr != null)
            attrCnt++;
        if(dep_attr != null)
            attrCnt++;
        if(sig_attr != null)
            attrCnt++;
        if(vis_annot_attr != null)
            attrCnt++;
        if(invis_annot_attr != null)
            attrCnt++;
        out.writeShort(attrCnt);
        if(const_attr != null)
            const_attr.write(e, out);
        if(synth_attr != null)
            synth_attr.write(e, out);
        if(dep_attr != null)
            dep_attr.write(e, out);
        if(sig_attr != null)
            sig_attr.write(e, out);
        if(vis_annot_attr != null)
            vis_annot_attr.write(e, out);
        if(invis_annot_attr != null)
            invis_annot_attr.write(e, out);
        for(Enumeration enu = genericAttrs.elements(); enu.hasMoreElements(); ((GenericAttr)enu.nextElement()).write(e, out));
    }

    short var_acc;
    CP name;
    CP sig;
    ConstAttr const_attr;
    SyntheticAttr synth_attr;
    DeprecatedAttr dep_attr;
    SignatureAttr sig_attr;
    VisibilityAnnotationAttr vis_annot_attr;
    VisibilityAnnotationAttr invis_annot_attr;
    Vector genericAttrs;
}
