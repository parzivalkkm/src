// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TemplatePrinter.java

package soot.sootify;

import java.io.PrintWriter;
import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.util.Chain;

// Referenced classes of package soot.sootify:
//            StmtTemplatePrinter

public class TemplatePrinter
{

    public TemplatePrinter(soot.Singletons.Global g)
    {
        indentationLevel = 0;
    }

    public static TemplatePrinter v()
    {
        return G.v().soot_sootify_TemplatePrinter();
    }

    public void printTo(SootClass c, PrintWriter out)
    {
        this.out = out;
        printTo(c);
    }

    private void printTo(SootClass c)
    {
        println("import java.util.*;");
        println("import soot.*;");
        println("import soot.jimple.*;");
        println("import soot.util.*;");
        println("");
        print("public class ");
        print((new StringBuilder()).append(c.getName().replace('.', '_')).append("_Maker").toString());
        println(" {");
        println("private static Local localByName(Body b, String name) {");
        println("\tfor(Local l: b.getLocals()) {");
        println("\t\tif(l.getName().equals(name))");
        println("\t\t\treturn l;");
        println("\t}");
        println("\tthrow new IllegalArgumentException(\"No such local: \"+name);");
        println("}");
        indent();
        println("public void create() {");
        indent();
        println((new StringBuilder()).append("SootClass c = new SootClass(\"").append(c.getName()).append("\");").toString());
        println("c.setApplicationClass();");
        println("Scene.v().addClass(c);");
        int i;
        for(i = 0; i < c.getMethodCount(); i++)
            println((new StringBuilder()).append("createMethod").append(i).append("(c);").toString());

        closeMethod();
        i = 0;
        Iterator iterator = c.getMethods().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootMethod m = (SootMethod)iterator.next();
            newMethod((new StringBuilder()).append("createMethod").append(i).toString());
            println((new StringBuilder()).append("SootMethod m = new SootMethod(\"").append(m.getName()).append("\",null,null);").toString());
            println("Body b = Jimple.v().newBody(m);");
            println("m.setActiveBody(b);");
            if(m.hasActiveBody())
            {
                Body b = m.getActiveBody();
                println("Chain<Local> locals = b.getLocals();");
                Local l;
                for(Iterator iterator1 = b.getLocals().iterator(); iterator1.hasNext(); println((new StringBuilder()).append("locals.add(Jimple.v().newLocal(\"").append(l.getName()).append("\", RefType.v(\"").append(l.getType()).append("\")));").toString()))
                    l = (Local)iterator1.next();

                println("Chain<Unit> units = b.getUnits();");
                StmtTemplatePrinter sw = new StmtTemplatePrinter(this, b.getUnits());
                Unit u;
                for(Iterator iterator2 = b.getUnits().iterator(); iterator2.hasNext(); u.apply(sw))
                    u = (Unit)iterator2.next();

                closeMethod();
                i++;
            }
        } while(true);
        println("}");
    }

    private void closeMethod()
    {
        unindent();
        println("}");
        unindent();
        println("");
    }

    private void newMethod(String name)
    {
        indent();
        println((new StringBuilder()).append("public void ").append(name).append("(SootClass c) {").toString());
        indent();
    }

    public void printlnNoIndent(String s)
    {
        printNoIndent(s);
        print("\n");
    }

    public void println(String s)
    {
        print(s);
        print("\n");
    }

    public void printNoIndent(String s)
    {
        out.print(s);
    }

    public void print(String s)
    {
        for(int i = 0; i < indentationLevel; i++)
            out.print("  ");

        out.print(s);
    }

    public void indent()
    {
        indentationLevel++;
    }

    public void unindent()
    {
        indentationLevel--;
    }

    public void openBlock()
    {
        println("{");
        indent();
    }

    public void closeBlock()
    {
        unindent();
        println("}");
    }

    private PrintWriter out;
    private int indentationLevel;
}
