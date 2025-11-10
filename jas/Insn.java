// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Insn.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            jasError, ByteOperand, ShortOperand, UnsignedByteOperand, 
//            UnsignedByteWideOperand, LabelOperand, CPOperand, PaddedCPOperand, 
//            LdcOperand, RuntimeConstants, Label, CP, 
//            InsnOperand, ClassEnv, CodeAttr

public class Insn
    implements RuntimeConstants
{

    Insn()
    {
    }

    public Insn(int opc)
        throws jasError
    {
        if(opcLengths[opc] == 1)
        {
            operand = null;
            this.opc = opc;
            return;
        } else
        {
            throw new jasError((new StringBuilder()).append(opcNames[opc]).append(" cannot be used without more parameters").toString());
        }
    }

    public Insn(int opc, int val)
        throws jasError
    {
        this.opc = opc;
        switch(opc)
        {
        case 16: // '\020'
            operand = new ByteOperand(val);
            break;

        case 17: // '\021'
            operand = new ShortOperand(val);
            break;

        case 188: 
            operand = new UnsignedByteOperand(val);
            break;

        case 21: // '\025'
        case 22: // '\026'
        case 23: // '\027'
        case 24: // '\030'
        case 25: // '\031'
        case 54: // '6'
        case 55: // '7'
        case 56: // '8'
        case 57: // '9'
        case 58: // ':'
        case 169: 
            operand = new UnsignedByteWideOperand(val);
            break;

        default:
            throw new jasError((new StringBuilder()).append(opcNames[opc]).append(" does not take a numeric argument").toString());
        }
    }

    public Insn(int opc, Label target)
        throws jasError
    {
        this.opc = opc;
        switch(opc)
        {
        case 153: 
        case 154: 
        case 155: 
        case 156: 
        case 157: 
        case 158: 
        case 159: 
        case 160: 
        case 161: 
        case 162: 
        case 163: 
        case 164: 
        case 165: 
        case 166: 
        case 167: 
        case 168: 
        case 198: 
        case 199: 
            operand = new LabelOperand(target, this);
            break;

        case 200: 
        case 201: 
            operand = new LabelOperand(target, this, true);
            break;

        case 169: 
        case 170: 
        case 171: 
        case 172: 
        case 173: 
        case 174: 
        case 175: 
        case 176: 
        case 177: 
        case 178: 
        case 179: 
        case 180: 
        case 181: 
        case 182: 
        case 183: 
        case 184: 
        case 185: 
        case 186: 
        case 187: 
        case 188: 
        case 189: 
        case 190: 
        case 191: 
        case 192: 
        case 193: 
        case 194: 
        case 195: 
        case 196: 
        case 197: 
        default:
            throw new jasError((new StringBuilder()).append(opcNames[opc]).append(" does not take a label as its argument").toString());
        }
    }

    public Insn(int opc, CP arg)
        throws jasError
    {
        this.opc = opc;
        switch(opc)
        {
        case 178: 
        case 179: 
        case 180: 
        case 181: 
        case 182: 
        case 183: 
        case 184: 
        case 187: 
        case 189: 
        case 192: 
        case 193: 
            operand = new CPOperand(arg);
            break;

        case 186: 
            operand = new PaddedCPOperand(arg);
            break;

        case 19: // '\023'
        case 20: // '\024'
            operand = new LdcOperand(this, arg);
            break;

        case 18: // '\022'
            operand = new LdcOperand(this, arg, false);
            break;

        default:
            throw new jasError((new StringBuilder()).append(opcNames[opc]).append(" does not take a CP item as an argument").toString());
        }
    }

    void resolve(ClassEnv e)
    {
        if(operand != null)
            operand.resolve(e);
    }

    void write(ClassEnv e, CodeAttr ce, DataOutputStream out)
        throws IOException, jasError
    {
        if(operand != null)
            operand.writePrefix(e, ce, out);
        out.writeByte((byte)opc);
        if(operand != null)
            operand.write(e, ce, out);
    }

    int size(ClassEnv e, CodeAttr ce)
        throws jasError
    {
        if(operand == null)
            return 1;
        else
            return 1 + operand.size(e, ce);
    }

    int opc;
    InsnOperand operand;
}
