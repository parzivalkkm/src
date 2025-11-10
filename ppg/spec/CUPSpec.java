// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CUPSpec.java

package ppg.spec;

import java.io.PrintStream;
import java.util.Hashtable;
import java.util.Vector;
import ppg.PPGError;
import ppg.atoms.*;
import ppg.code.*;
import ppg.util.CodeWriter;

// Referenced classes of package ppg.spec:
//            Spec

public class CUPSpec extends Spec
{

    public CUPSpec(String pkg, Vector imp, Vector codeParts, Vector syms, Vector precedence, String startSym, Vector prods)
    {
        packageName = pkg;
        imports = imp;
        replaceCode(codeParts);
        symbols = syms;
        prec = precedence;
        start = startSym;
        productions = prods;
        ntProds = new Hashtable();
        hashNonterminals();
    }

    public void setStart(String startSym)
    {
        if(startSym != null)
            start = startSym;
    }

    private void hashNonterminals()
    {
        ntProds.clear();
        if(productions == null)
            return;
        for(int i = 0; i < productions.size(); i++)
        {
            Production prod = (Production)productions.elementAt(i);
            ntProds.put(prod.getLHS().getName(), new Integer(i));
        }

    }

    public CUPSpec coalesce()
    {
        return this;
    }

    public Production findProduction(Production p)
    {
        Nonterminal nt = p.getLHS();
        int pos = errorNotFound(findNonterminal(nt), nt);
        Production sourceProd = (Production)productions.elementAt(pos);
        Vector sourceRHSList = sourceProd.getRHS();
        Vector rhs = p.getRHS();
        Production result = new Production(nt, new Vector());
label0:
        for(int i = 0; i < rhs.size(); i++)
        {
            Vector toMatch = (Vector)rhs.elementAt(i);
            int j = 0;
            do
            {
                if(j >= sourceRHSList.size())
                    continue label0;
                Vector source = (Vector)sourceRHSList.elementAt(j);
                if(Production.isSameProduction(toMatch, source))
                {
                    Vector clone = new Vector();
                    for(int k = 0; k < source.size(); k++)
                        clone.addElement(((GrammarPart)source.elementAt(k)).clone());

                    result.addToRHS(clone);
                    continue label0;
                }
                j++;
            } while(true);
        }

        return result;
    }

    public void removeEmptyProductions()
    {
        for(int i = 0; i < productions.size(); i++)
        {
            Production prod = (Production)productions.elementAt(i);
            if(prod.getRHS().size() == 0)
            {
                productions.removeElementAt(i);
                i--;
            }
        }

    }

    public Object clone()
    {
        String newPkgName = packageName != null ? packageName.toString() : null;
        Vector newImports = new Vector();
        for(int i = 0; i < imports.size(); i++)
            newImports.addElement(((String)imports.elementAt(i)).toString());

        Vector newCode = new Vector();
        if(actionCode != null)
            newCode.addElement(actionCode);
        if(initCode != null)
            newCode.addElement(initCode);
        if(parserCode != null)
            newCode.addElement(parserCode);
        if(scanCode != null)
            newCode.addElement(scanCode);
        Vector newSymbols = new Vector();
        for(int i = 0; i < symbols.size(); i++)
            newSymbols.addElement(((SymbolList)symbols.elementAt(i)).clone());

        Vector newPrec = new Vector();
        for(int i = 0; i < prec.size(); i++)
            newPrec.addElement(((Precedence)prec.elementAt(i)).clone());

        String newStart = start != null ? start.toString() : null;
        Vector newProductions = new Vector();
        for(int i = 0; i < productions.size(); i++)
            newProductions.addElement(((Production)productions.elementAt(i)).clone());

        return new CUPSpec(newPkgName, newImports, newCode, newSymbols, newPrec, newStart, newProductions);
    }

    public void addSymbols(Vector syms)
    {
        if(syms == null)
            return;
        for(int i = 0; i < syms.size(); i++)
            symbols.addElement(syms.elementAt(i));

    }

    public void dropSymbol(String gs)
        throws PPGError
    {
        boolean dropped = false;
        for(int i = 0; i < symbols.size(); i++)
        {
            SymbolList list = (SymbolList)symbols.elementAt(i);
            dropped = dropped || list.dropSymbol(gs);
        }

    }

    public void dropProductions(Production p)
    {
        Nonterminal nt = p.getLHS();
        int pos = errorNotFound(findNonterminal(nt), nt);
        Production prod = (Production)productions.elementAt(pos);
        prod.drop(p);
    }

    public void dropProductions(Nonterminal nt)
    {
        int pos = errorNotFound(findNonterminal(nt), nt);
        Production prod = (Production)productions.elementAt(pos);
        prod.drop((Production)prod.clone());
    }

    public void dropAllProductions(String nt)
    {
        int pos = findNonterminal(nt);
        if(pos == -1)
        {
            return;
        } else
        {
            productions.removeElementAt(pos);
            hashNonterminals();
            return;
        }
    }

    public void addProductions(Production p)
    {
        Nonterminal nt = p.getLHS();
        int pos = findNonterminal(nt);
        if(pos == -1)
        {
            ntProds.put(nt.getName(), new Integer(productions.size()));
            productions.addElement(p);
        } else
        {
            Production prod = (Production)productions.elementAt(pos);
            prod.add(p);
        }
    }

    private int findNonterminal(Nonterminal nt)
    {
        return findNonterminal(nt.getName());
    }

    private int findNonterminal(String nt)
    {
        Integer pos = (Integer)ntProds.get(nt);
        if(pos == null)
            return -1;
        else
            return pos.intValue();
    }

    private int errorNotFound(int i, Nonterminal nt)
    {
        if(i == -1)
        {
            System.err.println("ppg: nonterminal " + nt + " not found.");
            System.exit(1);
        }
        return i;
    }

    public void unparse(CodeWriter cw)
    {
        cw.begin(0);
        if(packageName != null)
        {
            cw.write("package " + packageName + ";");
            cw.newline();
            cw.newline();
        }
        for(int i = 0; i < imports.size(); i++)
        {
            cw.write("import " + (String)imports.elementAt(i) + ";");
            cw.newline();
        }

        if(imports.size() > 0)
            cw.newline();
        if(actionCode != null)
            cw.write(actionCode.toString());
        if(initCode != null)
            cw.write(initCode.toString());
        if(parserCode != null)
            cw.write(parserCode.toString());
        if(scanCode != null)
            cw.write(scanCode.toString());
        cw.newline();
        for(int i = 0; i < symbols.size(); i++)
        {
            cw.write(((SymbolList)symbols.elementAt(i)).toString());
            cw.newline();
        }

        cw.newline();
        for(int i = 0; i < prec.size(); i++)
        {
            cw.write(((Precedence)prec.elementAt(i)).toString());
            cw.newline();
        }

        cw.newline();
        if(start != null)
        {
            cw.write("start with " + start + ";");
            cw.newline();
            cw.newline();
        }
        for(int i = 0; i < productions.size(); i++)
            ((Production)productions.elementAt(i)).unparse(cw);

        cw.newline();
        cw.end();
    }

    public void export(PrintStream out)
        throws Exception
    {
        out.println("package " + packageName + ";");
        out.println();
        for(int i = 0; i < imports.size(); i++)
            out.println("import " + (String)imports.elementAt(i) + ";");

        out.println();
        if(actionCode != null)
            out.println(actionCode.toString());
        if(initCode != null)
            out.println(initCode.toString());
        if(parserCode != null)
            out.println(parserCode.toString());
        if(scanCode != null)
            out.println(scanCode.toString());
        out.println();
        for(int i = 0; i < symbols.size(); i++)
            out.println(((SymbolList)symbols.elementAt(i)).toString());

        out.println();
        for(int i = 0; i < prec.size(); i++)
            out.println(((Precedence)prec.elementAt(i)).toString());

        out.println();
        out.println("start with " + start + ";");
        out.println();
        for(int i = 0; i < productions.size(); i++)
            out.println(((Production)productions.elementAt(i)).toString());

        out.println();
        out.flush();
        out.close();
    }

    private Vector productions;
    private Hashtable ntProds;
    private String start;
    private final int NT_NOT_FOUND = -1;
}
