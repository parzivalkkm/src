// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Spec.java

package ppg.spec;

import java.io.PrintStream;
import java.util.Vector;
import ppg.PPGError;
import ppg.code.*;
import ppg.parse.Unparse;

// Referenced classes of package ppg.spec:
//            PPGSpec, CUPSpec

public abstract class Spec
    implements Unparse
{

    public Spec()
    {
        initCode = null;
        actionCode = null;
        parserCode = null;
        scanCode = null;
        child = null;
    }

    public void setPkgName(String pkgName)
    {
        if(pkgName != null)
            packageName = pkgName;
    }

    public void replaceCode(Vector codeParts)
    {
        if(codeParts == null)
            return;
        Code code = null;
        for(int i = 0; i < codeParts.size(); i++)
        {
            try
            {
                code = (Code)codeParts.elementAt(i);
                if((code instanceof ActionCode) && code != null)
                {
                    actionCode = (ActionCode)code.clone();
                    continue;
                }
                if((code instanceof InitCode) && code != null)
                {
                    initCode = (InitCode)code.clone();
                    continue;
                }
                if((code instanceof ParserCode) && code != null)
                {
                    parserCode = (ParserCode)code.clone();
                    continue;
                }
                if(code != null)
                    scanCode = (ScanCode)code.clone();
                continue;
            }
            catch(Exception e)
            {
                System.err.println("ppg:  Spec::replaceCode(): not a code segment found in code Vector: " + (code != null ? code.toString() : "null"));
            }
            System.exit(1);
        }

    }

    public void addImports(Vector imp)
    {
        if(imp == null)
            return;
        for(int i = 0; i < imp.size(); i++)
            imports.addElement(imp.elementAt(i));

    }

    public void setChild(PPGSpec childSpec)
    {
        child = childSpec;
    }

    public void parseChain(String s)
    {
    }

    public abstract CUPSpec coalesce()
        throws PPGError;

    protected String packageName;
    protected Vector imports;
    protected Vector symbols;
    protected Vector prec;
    protected InitCode initCode;
    protected ActionCode actionCode;
    protected ParserCode parserCode;
    protected ScanCode scanCode;
    protected PPGSpec child;
}
