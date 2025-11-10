// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Method.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

// Referenced classes of package jas:
//            GenericAttr, jasError, ClassEnv, CodeAttr, 
//            ExceptAttr, SyntheticAttr, DeprecatedAttr, SignatureAttr, 
//            VisibilityAnnotationAttr, ParameterVisibilityAnnotationAttr, AnnotationDefaultAttr, CP

public class Method
{

    public Method(short macc, CP name, CP sig, CodeAttr cd, ExceptAttr ex)
    {
        synthAttr = null;
        deprAttr = null;
        sigAttr = null;
        vis_annot_attr = null;
        invis_annot_attr = null;
        param_vis_annot_attr = null;
        param_invis_annot_attr = null;
        annotDef = null;
        genericAttrs = new Vector();
        acc = macc;
        this.name = name;
        this.sig = sig;
        code = cd;
        excepts = ex;
    }

    public Method(short macc, CP name, CP sig, CodeAttr cd, ExceptAttr ex, SyntheticAttr synth)
    {
        synthAttr = null;
        deprAttr = null;
        sigAttr = null;
        vis_annot_attr = null;
        invis_annot_attr = null;
        param_vis_annot_attr = null;
        param_invis_annot_attr = null;
        annotDef = null;
        genericAttrs = new Vector();
        acc = macc;
        this.name = name;
        this.sig = sig;
        code = cd;
        excepts = ex;
        synthAttr = synth;
    }

    public void addGenericAttr(GenericAttr g)
    {
        genericAttrs.addElement(g);
    }

    public void addDeprecatedAttr(DeprecatedAttr d)
    {
        deprAttr = d;
    }

    public void addSignatureAttr(SignatureAttr s)
    {
        sigAttr = s;
    }

    public void addVisAnnotationAttr(VisibilityAnnotationAttr v)
    {
        vis_annot_attr = v;
    }

    public void addInvisAnnotationAttr(VisibilityAnnotationAttr v)
    {
        invis_annot_attr = v;
    }

    public void addVisParamAnnotationAttr(ParameterVisibilityAnnotationAttr v)
    {
        param_vis_annot_attr = v;
    }

    public void addInvisParamAnnotationAttr(ParameterVisibilityAnnotationAttr v)
    {
        param_invis_annot_attr = v;
    }

    public void addAnnotationDef(AnnotationDefaultAttr v)
    {
        annotDef = v;
    }

    void resolve(ClassEnv e)
    {
        e.addCPItem(name);
        e.addCPItem(sig);
        if(code != null)
            code.resolve(e);
        if(excepts != null)
            excepts.resolve(e);
        if(synthAttr != null)
            synthAttr.resolve(e);
        if(deprAttr != null)
            deprAttr.resolve(e);
        if(sigAttr != null)
            sigAttr.resolve(e);
        if(vis_annot_attr != null)
            vis_annot_attr.resolve(e);
        if(invis_annot_attr != null)
            invis_annot_attr.resolve(e);
        if(param_vis_annot_attr != null)
            param_vis_annot_attr.resolve(e);
        if(param_invis_annot_attr != null)
            param_invis_annot_attr.resolve(e);
        if(annotDef != null)
            annotDef.resolve(e);
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        short cnt = 0;
        out.writeShort(acc);
        out.writeShort(e.getCPIndex(name));
        out.writeShort(e.getCPIndex(sig));
        if(code != null)
            cnt++;
        if(excepts != null)
            cnt++;
        cnt += genericAttrs.size();
        if(synthAttr != null)
            cnt++;
        if(deprAttr != null)
            cnt++;
        if(sigAttr != null)
            cnt++;
        if(vis_annot_attr != null)
            cnt++;
        if(invis_annot_attr != null)
            cnt++;
        if(param_vis_annot_attr != null)
            cnt++;
        if(param_invis_annot_attr != null)
            cnt++;
        if(annotDef != null)
            cnt++;
        out.writeShort(cnt);
        if(code != null)
            code.write(e, out);
        if(excepts != null)
            excepts.write(e, out);
        if(synthAttr != null)
            synthAttr.write(e, out);
        if(deprAttr != null)
            deprAttr.write(e, out);
        if(sigAttr != null)
            sigAttr.write(e, out);
        if(vis_annot_attr != null)
            vis_annot_attr.write(e, out);
        if(invis_annot_attr != null)
            invis_annot_attr.write(e, out);
        if(param_vis_annot_attr != null)
            param_vis_annot_attr.write(e, out);
        if(param_invis_annot_attr != null)
            param_invis_annot_attr.write(e, out);
        if(annotDef != null)
            annotDef.write(e, out);
        for(Enumeration enu = genericAttrs.elements(); enu.hasMoreElements(); ((GenericAttr)enu.nextElement()).write(e, out));
    }

    short acc;
    CP name;
    CP sig;
    CodeAttr code;
    ExceptAttr excepts;
    SyntheticAttr synthAttr;
    DeprecatedAttr deprAttr;
    SignatureAttr sigAttr;
    VisibilityAnnotationAttr vis_annot_attr;
    VisibilityAnnotationAttr invis_annot_attr;
    ParameterVisibilityAnnotationAttr param_vis_annot_attr;
    ParameterVisibilityAnnotationAttr param_invis_annot_attr;
    AnnotationDefaultAttr annotDef;
    Vector genericAttrs;
}
