// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassEnv.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.*;

// Referenced classes of package jas:
//            RuntimeConstants, Method, Var, CP, 
//            LongCP, DoubleCP, GenericAttr, AsciiCP, 
//            SyntheticAttr, SourceAttr, jasError, BootstrapMethodsAttribute, 
//            DeprecatedAttr, SignatureAttr, EnclMethAttr, VisibilityAnnotationAttr, 
//            InnerClassAttr, CodeAttr, ExceptAttr, MethodHandleCP

public class ClassEnv
    implements RuntimeConstants
{

    public ClassEnv()
    {
        source = null;
        deprAttr = null;
        sigAttr = null;
        visAnnotAttr = null;
        invisAnnotAttr = null;
        bsm_attr = null;
        magic = 0xcafebabe;
        version_lo = 0;
        version_hi = 46;
        cpe = new Hashtable();
        cpe_index = null;
        interfaces = new Vector();
        vars = new Vector();
        methods = new Vector();
        generic = new Vector();
        bsm_attr = null;
    }

    public void requireJava1_4()
    {
        version_lo = (short)Math.max(version_lo, 0);
        version_hi = (short)Math.max(version_hi, 48);
    }

    public void requireJava5()
    {
        version_lo = (short)Math.max(version_lo, 0);
        version_hi = (short)Math.max(version_hi, 49);
    }

    public void requireJava6()
    {
        version_lo = (short)Math.max(version_lo, 0);
        version_hi = (short)Math.max(version_hi, 50);
    }

    public void requireJava7()
    {
        version_lo = (short)Math.max(version_lo, 0);
        version_hi = (short)Math.max(version_hi, 51);
    }

    public void setClass(CP name)
    {
        this_class = name;
        addCPItem(name);
    }

    public void setNoSuperClass()
    {
        hasSuperClass = false;
    }

    public void setSuperClass(CP name)
    {
        hasSuperClass = true;
        super_class = name;
        addCPItem(name);
    }

    public void setClassAccess(short access)
    {
        class_access = access;
    }

    public void addInterface(CP ifc)
    {
        addCPItem(ifc);
        interfaces.addElement(ifc);
    }

    public void addInterface(CP ilist[])
    {
        for(int i = 0; i < ilist.length; i++)
        {
            interfaces.addElement(ilist[i]);
            addCPItem(ilist[i]);
        }

    }

    public void addField(Var v)
    {
        vars.addElement(v);
        v.resolve(this);
    }

    public void write(DataOutputStream out)
        throws IOException, jasError
    {
        boolean needAnno = false;
        if(visAnnotAttr != null || invisAnnotAttr != null)
            needAnno = true;
        Iterator i = methods.iterator();
        do
        {
            if(!i.hasNext())
                break;
            Method m = (Method)i.next();
            if(m.invis_annot_attr != null || m.vis_annot_attr != null || m.param_invis_annot_attr != null || m.param_vis_annot_attr != null)
                needAnno = true;
        } while(true);
        i = vars.iterator();
        do
        {
            if(!i.hasNext())
                break;
            Var f = (Var)i.next();
            if(f.invis_annot_attr != null || f.vis_annot_attr != null)
                needAnno = true;
        } while(true);
        if(needAnno)
            requireJava1_4();
        out.writeInt(magic);
        out.writeShort(version_lo);
        out.writeShort(version_hi);
        int curidx = 1;
        cpe_index = new Hashtable();
        Enumeration e = cpe.elements();
        do
        {
            if(!e.hasMoreElements())
                break;
            CP tmp = (CP)(CP)e.nextElement();
            cpe_index.put(tmp.getUniq(), new Integer(curidx));
            curidx++;
            if((tmp instanceof LongCP) || (tmp instanceof DoubleCP))
                curidx++;
        } while(true);
        out.writeShort((short)curidx);
        CP now;
        for(e = cpe.elements(); e.hasMoreElements(); now.write(this, out))
            now = (CP)(CP)e.nextElement();

        out.writeShort(class_access);
        out.writeShort(getCPIndex(this_class));
        if(hasSuperClass)
            out.writeShort(getCPIndex(super_class));
        else
            out.writeShort(0);
        out.writeShort(interfaces.size());
        CP c;
        for(e = interfaces.elements(); e.hasMoreElements(); out.writeShort(getCPIndex(c)))
            c = (CP)(CP)e.nextElement();

        out.writeShort(vars.size());
        Var v;
        for(e = vars.elements(); e.hasMoreElements(); v.write(this, out))
            v = (Var)(Var)e.nextElement();

        out.writeShort(methods.size());
        Method m;
        for(e = methods.elements(); e.hasMoreElements(); m.write(this, out))
            m = (Method)(Method)e.nextElement();

        short numExtra = 0;
        if(source != null)
            numExtra = 1;
        numExtra += generic.size();
        if(inner_class_attr != null)
            numExtra++;
        if(isClassSynth())
            numExtra++;
        if(deprAttr != null)
            numExtra++;
        if(sigAttr != null)
            numExtra++;
        if(visAnnotAttr != null)
            numExtra++;
        if(invisAnnotAttr != null)
            numExtra++;
        if(encl_meth_attr != null)
            numExtra++;
        if(bsm_attr != null)
            numExtra++;
        out.writeShort(numExtra);
        if(source != null)
            source.write(this, out);
        GenericAttr gattr;
        for(Enumeration gen = generic.elements(); gen.hasMoreElements(); gattr.write(this, out))
            gattr = (GenericAttr)gen.nextElement();

        if(isClassSynth())
            synthAttr.write(this, out);
        if(deprAttr != null)
            deprAttr.write(this, out);
        if(sigAttr != null)
            sigAttr.write(this, out);
        if(encl_meth_attr != null)
            encl_meth_attr.write(this, out);
        if(visAnnotAttr != null)
            visAnnotAttr.write(this, out);
        if(invisAnnotAttr != null)
            invisAnnotAttr.write(this, out);
        if(inner_class_attr != null)
            inner_class_attr.write(this, out);
        if(bsm_attr != null)
            bsm_attr.write(this, out);
        out.flush();
    }

    public void addCPItem(CP cp)
    {
        String uniq = cp.getUniq();
        CP intern;
        if((intern = (CP)(CP)cpe.get(uniq)) == null)
        {
            cpe.put(uniq, cp);
            cp.resolve(this);
        }
    }

    public void addMethod(short acc, String name, String sig, CodeAttr code, ExceptAttr ex)
    {
        Method x = new Method(acc, new AsciiCP(name), new AsciiCP(sig), code, ex);
        x.resolve(this);
        methods.addElement(x);
    }

    public void setClassSynth(boolean b)
    {
        classSynth = b;
        synthAttr = new SyntheticAttr();
        synthAttr.resolve(this);
    }

    public boolean isClassSynth()
    {
        return classSynth;
    }

    public void setClassDepr(DeprecatedAttr d)
    {
        deprAttr = d;
        deprAttr.resolve(this);
    }

    public void setClassSigAttr(SignatureAttr s)
    {
        sigAttr = s;
        sigAttr.resolve(this);
    }

    public void setClassAnnotAttrVis(VisibilityAnnotationAttr s)
    {
        visAnnotAttr = s;
        visAnnotAttr.resolve(this);
    }

    public void setClassAnnotAttrInvis(VisibilityAnnotationAttr s)
    {
        invisAnnotAttr = s;
        invisAnnotAttr.resolve(this);
    }

    public void finishInnerClassAttr(InnerClassAttr attr)
    {
        inner_class_attr = attr;
        inner_class_attr.resolve(this);
    }

    public void addEnclMethAttr(EnclMethAttr attr)
    {
        encl_meth_attr = attr;
        encl_meth_attr.resolve(this);
    }

    public void setSource(SourceAttr source)
    {
        this.source = source;
        source.resolve(this);
    }

    public void setSource(String source)
    {
        if(source == null)
        {
            this.source = null;
        } else
        {
            this.source = new SourceAttr(source);
            this.source.resolve(this);
        }
    }

    public void addGenericAttr(GenericAttr g)
    {
        generic.addElement(g);
        g.resolve(this);
    }

    public void addMethod(Method m)
    {
        m.resolve(this);
        methods.addElement(m);
    }

    int getCPIndex(CP cp)
        throws jasError
    {
        if(cpe_index == null)
            throw new jasError("Internal error: CPE index has not been generated");
        Integer idx = (Integer)(Integer)cpe_index.get(cp.getUniq());
        if(idx == null)
            throw new jasError((new StringBuilder()).append("Item ").append(cp).append(" not in the class").toString());
        else
            return idx.intValue();
    }

    public int addBootstrapMethod(MethodHandleCP bsm, CP argCPs[])
    {
        addCPItem(bsm);
        CP acp[] = argCPs;
        int i = acp.length;
        for(int j = 0; j < i; j++)
        {
            CP cp = acp[j];
            addCPItem(cp);
        }

        if(bsm_attr == null)
        {
            bsm_attr = new BootstrapMethodsAttribute();
            bsm_attr.resolve(this);
        }
        requireJava7();
        return bsm_attr.addEntry(bsm, argCPs);
    }

    int magic;
    short version_lo;
    short version_hi;
    CP this_class;
    CP super_class;
    short class_access;
    Hashtable cpe;
    Hashtable cpe_index;
    Vector interfaces;
    Vector vars;
    Vector methods;
    SourceAttr source;
    Vector generic;
    boolean hasSuperClass;
    InnerClassAttr inner_class_attr;
    boolean classSynth;
    SyntheticAttr synthAttr;
    DeprecatedAttr deprAttr;
    SignatureAttr sigAttr;
    VisibilityAnnotationAttr visAnnotAttr;
    VisibilityAnnotationAttr invisAnnotAttr;
    EnclMethAttr encl_meth_attr;
    BootstrapMethodsAttribute bsm_attr;
}
