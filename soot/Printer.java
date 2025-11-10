// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Printer.java

package soot;

import java.io.PrintWriter;
import java.util.*;
import java.util.function.Function;
import soot.options.Options;
import soot.tagkit.Host;
import soot.tagkit.JimpleLineNumberTag;
import soot.tagkit.Tag;
import soot.toolkits.graph.BriefUnitGraph;
import soot.toolkits.graph.UnitGraph;
import soot.util.Chain;
import soot.util.DeterministicHashMap;

// Referenced classes of package soot:
//            SootClass, SootField, SootMethod, AttributesUnitPrinter, 
//            LabeledUnitPrinter, BriefUnitPrinter, NormalUnitPrinter, Unit, 
//            Trap, Local, Type, Body, 
//            UnitPrinter, G, Modifier, Scene, 
//            Singletons

public class Printer
{

    public Printer(Singletons.Global g)
    {
        options = 0;
        jimpleLnNum = 0;
    }

    public static Printer v()
    {
        return G.v().soot_Printer();
    }

    public boolean useAbbreviations()
    {
        return (options & 1) != 0;
    }

    public boolean addJimpleLn()
    {
        return (options & 0x10) != 0;
    }

    public void setOption(int opt)
    {
        options |= opt;
    }

    public void clearOption(int opt)
    {
        options &= ~opt;
    }

    public int getJimpleLnNum()
    {
        return jimpleLnNum;
    }

    public void setJimpleLnNum(int newVal)
    {
        jimpleLnNum = newVal;
    }

    public void incJimpleLnNum()
    {
        jimpleLnNum++;
    }

    public void printTo(SootClass cl, PrintWriter out)
    {
        setJimpleLnNum(1);
        StringBuilder sb = new StringBuilder();
        StringTokenizer st = new StringTokenizer(Modifier.toString(cl.getModifiers()));
        do
        {
            if(!st.hasMoreTokens())
                break;
            String tok = st.nextToken();
            if(!cl.isInterface() || !"abstract".equals(tok))
                sb.append(tok).append(' ');
        } while(true);
        sb.append(cl.isInterface() ? " " : "class ").append(printSignature(cl));
        out.print(sb.toString());
        if(cl.hasSuperclass())
            out.print((new StringBuilder()).append(" extends ").append(printSignature(cl.getSuperclass())).toString());
        Iterator interfaceIt = cl.getInterfaces().iterator();
        if(interfaceIt.hasNext())
        {
            out.print((new StringBuilder()).append(" implements ").append(printSignature((SootClass)interfaceIt.next())).toString());
            for(; interfaceIt.hasNext(); out.print((new StringBuilder()).append(", ").append(printSignature((SootClass)interfaceIt.next())).toString()));
        }
        out.println();
        incJimpleLnNum();
        out.println('{');
        incJimpleLnNum();
        boolean printTagsInOutput = Options.v().print_tags_in_output();
        if(printTagsInOutput)
        {
            Tag t;
            for(st = cl.getTags().iterator(); st.hasNext(); out.println((new StringBuilder()).append("/*").append(t.toString()).append("*/").toString()))
                t = (Tag)st.next();

        }
        st = cl.getFields().iterator();
        do
        {
            if(!st.hasNext())
                break;
            SootField f = (SootField)st.next();
            if(!f.isPhantom())
            {
                if(printTagsInOutput)
                {
                    Tag t;
                    for(Iterator iterator = f.getTags().iterator(); iterator.hasNext(); out.println((new StringBuilder()).append("/*").append(t.toString()).append("*/").toString()))
                        t = (Tag)iterator.next();

                }
                out.println((new StringBuilder()).append("    ").append(f.getDeclaration()).append(";").toString());
                if(addJimpleLn())
                    setJimpleLnNum(addJimpleLnTags(getJimpleLnNum(), f));
            }
        } while(true);
        Iterator methodIt = cl.methodIterator();
        if(methodIt.hasNext())
        {
            if(cl.getMethodCount() != 0)
            {
                out.println();
                incJimpleLnNum();
            }
            do
            {
                SootMethod method = (SootMethod)methodIt.next();
                if(!method.isPhantom())
                {
                    if(!Modifier.isAbstract(method.getModifiers()) && !Modifier.isNative(method.getModifiers()))
                    {
                        Body body = method.retrieveActiveBody();
                        if(body == null)
                            throw new RuntimeException((new StringBuilder()).append("method ").append(method.getName()).append(" has no active body!").toString());
                        if(printTagsInOutput)
                        {
                            Tag t;
                            for(Iterator iterator2 = method.getTags().iterator(); iterator2.hasNext(); out.println((new StringBuilder()).append("/*").append(t.toString()).append("*/").toString()))
                                t = (Tag)iterator2.next();

                        }
                        printTo(body, out);
                    } else
                    {
                        if(printTagsInOutput)
                        {
                            Tag t;
                            for(Iterator iterator1 = method.getTags().iterator(); iterator1.hasNext(); out.println((new StringBuilder()).append("/*").append(t.toString()).append("*/").toString()))
                                t = (Tag)iterator1.next();

                        }
                        out.println((new StringBuilder()).append("    ").append(method.getDeclaration()).append(";").toString());
                        incJimpleLnNum();
                    }
                    if(methodIt.hasNext())
                    {
                        out.println();
                        incJimpleLnNum();
                    }
                }
            } while(methodIt.hasNext());
        }
        out.println("}");
        incJimpleLnNum();
    }

    public void printTo(Body b, PrintWriter out)
    {
        out.println((new StringBuilder()).append("    ").append(printSignature(b.getMethod())).toString());
        if(addJimpleLn())
            setJimpleLnNum(addJimpleLnTags(getJimpleLnNum(), b.getMethod()));
        out.println("    {");
        incJimpleLnNum();
        LabeledUnitPrinter up = getUnitPrinter(b);
        if(addJimpleLn())
            up.setPositionTagger(new AttributesUnitPrinter(getJimpleLnNum()));
        printLocalsInBody(b, up);
        printStatementsInBody(b, out, up, new BriefUnitGraph(b));
        out.println("    }");
        incJimpleLnNum();
    }

    public void setCustomUnitPrinter(Function customUnitPrinter)
    {
        this.customUnitPrinter = customUnitPrinter;
    }

    public void setCustomClassSignaturePrinter(Function customPrinter)
    {
        customClassSignaturePrinter = customPrinter;
    }

    public void setCustomMethodSignaturePrinter(Function customPrinter)
    {
        customMethodSignaturePrinter = customPrinter;
    }

    private LabeledUnitPrinter getUnitPrinter(Body b)
    {
        if(customUnitPrinter != null)
            return (LabeledUnitPrinter)customUnitPrinter.apply(b);
        if(useAbbreviations())
            return new BriefUnitPrinter(b);
        else
            return new NormalUnitPrinter(b);
    }

    private String printSignature(SootClass sootClass)
    {
        if(customClassSignaturePrinter != null)
            return (String)customClassSignaturePrinter.apply(sootClass);
        else
            return Scene.v().quotedNameOf(sootClass.getName());
    }

    private String printSignature(SootMethod sootMethod)
    {
        if(customMethodSignaturePrinter != null)
            return (String)customMethodSignaturePrinter.apply(sootMethod);
        else
            return sootMethod.getDeclaration();
    }

    private void printStatementsInBody(Body body, PrintWriter out, LabeledUnitPrinter up, UnitGraph unitGraph)
    {
        Chain units = body.getUnits();
        Unit firstUnit = (Unit)units.getFirst();
        Iterator trapIt = units.iterator();
        do
        {
            if(!trapIt.hasNext())
                break;
            Unit currentStmt = (Unit)trapIt.next();
            if(currentStmt != firstUnit)
            {
                List succs = unitGraph.getSuccsOf(currentStmt);
                if(succs.size() != 1 || succs.get(0) != currentStmt || unitGraph.getPredsOf(currentStmt).size() != 1 || up.labels().containsKey(currentStmt))
                    up.newline();
            }
            if(up.labels().containsKey(currentStmt))
            {
                up.unitRef(currentStmt, true);
                up.literal(":");
                up.newline();
            }
            if(up.references().containsKey(currentStmt))
                up.unitRef(currentStmt, false);
            up.startUnit(currentStmt);
            currentStmt.toString(up);
            up.endUnit(currentStmt);
            up.literal(";");
            up.newline();
            if(Options.v().print_tags_in_output())
            {
                Iterator iterator = currentStmt.getTags().iterator();
                while(iterator.hasNext()) 
                {
                    Tag t = (Tag)iterator.next();
                    up.noIndent();
                    up.literal("/*");
                    up.literal(t.toString());
                    up.literal("*/");
                    up.newline();
                }
            }
        } while(true);
        out.print(up.toString());
        if(addJimpleLn())
            setJimpleLnNum(up.getPositionTagger().getEndLn());
        trapIt = body.getTraps().iterator();
        if(trapIt.hasNext())
        {
            out.println();
            incJimpleLnNum();
            do
            {
                Trap trap = (Trap)trapIt.next();
                Map lbls = up.labels();
                out.println((new StringBuilder()).append("        catch ").append(printSignature(trap.getException())).append(" from ").append((String)lbls.get(trap.getBeginUnit())).append(" to ").append((String)lbls.get(trap.getEndUnit())).append(" with ").append((String)lbls.get(trap.getHandlerUnit())).append(";").toString());
                incJimpleLnNum();
            } while(trapIt.hasNext());
        }
    }

    private int addJimpleLnTags(int lnNum, Host h)
    {
        h.addTag(new JimpleLineNumberTag(lnNum));
        return lnNum + 1;
    }

    private void printLocalsInBody(Body body, UnitPrinter up)
    {
        Map typeToLocals = new DeterministicHashMap(body.getLocalCount() * 2 + 1, 0.7F);
        Local local;
        List localList;
        for(Iterator iterator = body.getLocals().iterator(); iterator.hasNext(); localList.add(local))
        {
            local = (Local)iterator.next();
            Type t = local.getType();
            localList = (List)typeToLocals.get(t);
            if(localList == null)
                typeToLocals.put(t, localList = new ArrayList());
        }

        for(Iterator iterator1 = typeToLocals.entrySet().iterator(); iterator1.hasNext(); up.newline())
        {
            java.util.Map.Entry e = (java.util.Map.Entry)iterator1.next();
            up.type((Type)e.getKey());
            up.literal(" ");
            Iterator it = ((List)e.getValue()).iterator();
            do
            {
                if(!it.hasNext())
                    break;
                Local l = (Local)it.next();
                up.local(l);
                if(it.hasNext())
                    up.literal(", ");
            } while(true);
            up.literal(";");
        }

        if(!typeToLocals.isEmpty())
            up.newline();
    }

    public static final int USE_ABBREVIATIONS = 1;
    public static final int ADD_JIMPLE_LN = 16;
    private int options;
    private int jimpleLnNum;
    private Function customUnitPrinter;
    private Function customClassSignaturePrinter;
    private Function customMethodSignaturePrinter;
}
