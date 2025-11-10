// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CodeAttr.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.*;

// Referenced classes of package jas:
//            Label, jasError, GenericAttr, Insn, 
//            AsciiCP, CodeAttributeDecoder, ClassEnv, Catchtable, 
//            LineTableAttr, LocalVarTableAttr, CP

public class CodeAttr
{

    public CodeAttr()
    {
        sootAttrNames = new Vector();
        sootAttrValues = new Vector();
        stack_size = 1;
        num_locals = 1;
        ctb = null;
        insns = new Vector();
        generic = new Vector();
    }

    public void setCatchtable(Catchtable ctb)
    {
        this.ctb = ctb;
    }

    public void setLineTable(LineTableAttr ltab)
    {
        this.ltab = ltab;
    }

    public void setLocalVarTable(LocalVarTableAttr lvar)
    {
        this.lvar = lvar;
    }

    public void addGenericAttr(GenericAttr g)
    {
        generic.addElement(g);
    }

    public void addSootCodeAttr(String name, String value)
    {
        sootAttrNames.addElement(name);
        sootAttrValues.addElement(value);
    }

    Label getLabel(String name)
    {
        Label lab = (Label)labels.get(name);
        if(lab == null)
        {
            lab = new Label(name);
            labels.put(name, lab);
        }
        return lab;
    }

    public void setLabelTable(Hashtable labelTable)
    {
        labels = labelTable;
    }

    private int processSootAttributes()
    {
        Hashtable labelToPc;
        int totalSize;
        Enumeration enumeration;
        Enumeration nameEnum;
        labelToPc = new Hashtable();
        totalSize = 0;
        enumeration = sootAttrValues.elements();
        nameEnum = sootAttrNames.elements();
_L7:
        String attrValue;
        String attrName;
        boolean isLabel;
        StringTokenizer st;
        if(!enumeration.hasMoreElements())
            break; /* Loop/switch isn't completed */
        attrValue = (String)enumeration.nextElement();
        attrName = (String)nameEnum.nextElement();
        isLabel = false;
        st = new StringTokenizer(attrValue, "%", true);
_L3:
        String token;
        if(!st.hasMoreTokens())
            break MISSING_BLOCK_LABEL_185;
        token = (String)st.nextElement();
        if(!token.equals("%")) goto _L2; else goto _L1
_L1:
        isLabel = !isLabel;
          goto _L3
_L2:
        if(!isLabel) goto _L3; else goto _L4
_L4:
        Integer i = (Integer)labelToPc.get(token);
        if(i != null) goto _L3; else goto _L5
_L5:
        labelToPc.put(token, new Integer(getPc(getLabel(token))));
          goto _L3
        jasError e;
        e;
        throw new RuntimeException(e.toString());
        byte data[] = CodeAttributeDecoder.decode(attrValue, labelToPc);
        GenericAttr ga = new GenericAttr(attrName, data);
        totalSize += ga.size();
        addGenericAttr(ga);
        if(true) goto _L7; else goto _L6
_L6:
        sootAttrNames.removeAllElements();
        sootAttrValues.removeAllElements();
        return totalSize;
    }

    public void addInsn(Insn insn)
    {
        insns.addElement(insn);
    }

    public void setStackSize(short stack_size)
    {
        this.stack_size = stack_size;
    }

    public void setVarSize(short num_vars)
    {
        num_locals = num_vars;
    }

    void resolve(ClassEnv e)
    {
        e.addCPItem(attr);
        Insn i;
        for(Enumeration en = insns.elements(); en.hasMoreElements(); i.resolve(e))
            i = (Insn)(Insn)en.nextElement();

        if(ctb != null)
            ctb.resolve(e);
        if(ltab != null)
            ltab.resolve(e);
        if(lvar != null)
            lvar.resolve(e);
        GenericAttr gattr;
        for(Enumeration gen = generic.elements(); gen.hasMoreElements(); gattr.resolve(e))
            gattr = (GenericAttr)gen.nextElement();

    }

    public int getPc(Insn i)
        throws jasError
    {
        if(insn_pc == null)
            throw new jasError("Internal error, insn_pc has not been initialized");
        Integer tmp;
        if(i instanceof Label)
            tmp = (Integer)(Integer)insn_pc.get(((Label)i).id);
        else
            tmp = (Integer)(Integer)insn_pc.get(i);
        if(tmp == null)
            throw new jasError((new StringBuilder()).append(i).append(" has not been added to the code").toString());
        else
            return tmp.intValue();
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        int code_size = 0;
        insn_pc = new Hashtable();
        for(Enumeration en = insns.elements(); en.hasMoreElements();)
        {
            Insn now = (Insn)(Insn)en.nextElement();
            if(now instanceof Label)
                insn_pc.put(((Label)now).id, new Integer(code_size));
            else
                insn_pc.put(now, new Integer(code_size));
            code_size += now.size(e, this);
        }

        int total_size = code_size;
        if(ctb != null)
            total_size += ctb.size();
        if(ltab != null)
            total_size += ltab.size();
        if(lvar != null)
            total_size += lvar.size();
        for(Enumeration gen = generic.elements(); gen.hasMoreElements();)
        {
            GenericAttr gattr = (GenericAttr)(GenericAttr)gen.nextElement();
            total_size += gattr.size();
        }

        total_size += processSootAttributes();
        total_size += 12;
        out.writeShort(e.getCPIndex(attr));
        out.writeInt(total_size);
        out.writeShort(stack_size);
        out.writeShort(num_locals);
        out.writeInt(code_size);
        Insn now;
        for(Enumeration en = insns.elements(); en.hasMoreElements(); now.write(e, this, out))
            now = (Insn)(Insn)en.nextElement();

        if(ctb != null)
            ctb.write(e, this, out);
        else
            out.writeShort(0);
        short extra = 0;
        if(ltab != null)
            extra++;
        if(lvar != null)
            extra++;
        extra += generic.size();
        out.writeShort(extra);
        if(ltab != null)
            ltab.write(e, this, out);
        if(lvar != null)
            lvar.write(e, this, out);
        GenericAttr gattr;
        for(Enumeration gen = generic.elements(); gen.hasMoreElements(); gattr.write(e, out))
            gattr = (GenericAttr)gen.nextElement();

    }

    public String toString()
    {
        return "<#code-attr>";
    }

    static CP attr = new AsciiCP("Code");
    short stack_size;
    short num_locals;
    int code_size;
    Vector insns;
    Hashtable insn_pc;
    Catchtable ctb;
    LineTableAttr ltab;
    LocalVarTableAttr lvar;
    Vector generic;
    Vector sootAttrNames;
    Vector sootAttrValues;
    Hashtable labels;

}
