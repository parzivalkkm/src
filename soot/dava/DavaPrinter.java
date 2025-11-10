// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DavaPrinter.java

package soot.dava;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.*;
import soot.*;
import soot.dava.internal.AST.ASTNode;
import soot.dava.toolkits.base.renamer.RemoveFullyQualifiedName;
import soot.options.Options;
import soot.tagkit.*;
import soot.util.Chain;
import soot.util.IterableSet;

// Referenced classes of package soot.dava:
//            DavaUnitPrinter, DavaBody, DecompilationException, Dava

public class DavaPrinter
{

    public DavaPrinter(soot.Singletons.Global g)
    {
    }

    public static DavaPrinter v()
    {
        return G.v().soot_dava_DavaPrinter();
    }

    private void printStatementsInBody(Body body, PrintWriter out)
    {
        if(Options.v().verbose())
            System.out.println((new StringBuilder()).append("Printing ").append(body.getMethod().getName()).toString());
        Chain units = body.getUnits();
        if(units.size() != 1)
        {
            throw new RuntimeException("DavaBody AST doesn't have single root.");
        } else
        {
            soot.UnitPrinter up = new DavaUnitPrinter((DavaBody)body);
            ((ASTNode)units.getFirst()).toString(up);
            out.print(up.toString());
            return;
        }
    }

    public void printTo(SootClass cl, PrintWriter out)
    {
        IterableSet importList = new IterableSet();
        String curPackage = cl.getJavaPackageName();
        if(!curPackage.isEmpty())
        {
            out.println((new StringBuilder()).append("package ").append(curPackage).append(';').toString());
            out.println();
        }
        if(cl.hasSuperclass())
        {
            SootClass superClass = cl.getSuperclass();
            importList.add(superClass.toString());
        }
        Iterator methodIt = cl.getInterfaces().iterator();
        do
        {
            if(!methodIt.hasNext())
                break;
            SootClass sc = (SootClass)methodIt.next();
            String interfacePackage = sc.toString();
            if(!importList.contains(interfacePackage))
                importList.add(interfacePackage);
        } while(true);
        methodIt = cl.methodIterator();
        do
        {
            if(!methodIt.hasNext())
                break;
            SootMethod dm = (SootMethod)methodIt.next();
            if(dm.hasActiveBody())
                importList = importList.union(((DavaBody)dm.getActiveBody()).getImportList());
            Type t = dm.getExceptions().iterator();
            do
            {
                if(!t.hasNext())
                    break;
                SootClass sc = (SootClass)t.next();
                String thrownPackage = sc.toString();
                if(!importList.contains(thrownPackage))
                    importList.add(thrownPackage);
            } while(true);
            t = dm.getParameterTypes().iterator();
            do
            {
                if(!t.hasNext())
                    break;
                Type t = (Type)t.next();
                if(t instanceof RefType)
                {
                    String paramPackage = ((RefType)t).getSootClass().toString();
                    if(!importList.contains(paramPackage))
                        importList.add(paramPackage);
                }
            } while(true);
            t = dm.getReturnType();
            if(t instanceof RefType)
            {
                String returnPackage = ((RefType)t).getSootClass().toString();
                if(!importList.contains(returnPackage))
                    importList.add(returnPackage);
            }
        } while(true);
        methodIt = cl.getFields().iterator();
        do
        {
            if(!methodIt.hasNext())
                break;
            SootField f = (SootField)methodIt.next();
            if(!f.isPhantom())
            {
                Type t = f.getType();
                if(t instanceof RefType)
                {
                    String fieldPackage = ((RefType)t).getSootClass().toString();
                    if(!importList.contains(fieldPackage))
                        importList.add(fieldPackage);
                }
            }
        } while(true);
        List toImport = new ArrayList();
        Iterator iterator = importList.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String temp = (String)iterator.next();
            if(temp.contains("java.lang"))
            {
                String tempClassName = RemoveFullyQualifiedName.getClassName(temp);
                if(temp.equals((new StringBuilder()).append("java.lang.").append(tempClassName).toString()))
                    continue;
            }
            if((curPackage.isEmpty() || !temp.contains(curPackage)) && !cl.toString().equals(temp))
                toImport.add(temp);
        } while(true);
        iterator = toImport.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String temp = (String)iterator.next();
            if(RemoveFullyQualifiedName.containsMultiple(toImport.iterator(), temp, null))
            {
                if(temp.lastIndexOf('.') > -1)
                {
                    temp = temp.substring(0, temp.lastIndexOf('.'));
                    out.println((new StringBuilder()).append("import ").append(temp).append(".*;").toString());
                } else
                {
                    throw new DecompilationException("Cant find the DOT . for fullyqualified name");
                }
            } else
            if(temp.lastIndexOf('.') != -1)
                out.println((new StringBuilder()).append("import ").append(temp).append(';').toString());
        } while(true);
        out.println();
        Dava.v().set_CurrentPackageContext(importList);
        Dava.v().set_CurrentPackage(curPackage);
        String classPrefix = Modifier.toString(cl.getModifiers()).trim();
        if(!cl.isInterface())
            classPrefix = (new StringBuilder()).append(classPrefix).append(" class").toString().trim();
        out.print((new StringBuilder()).append(classPrefix).append(" ").append(cl.getShortJavaStyleName()).toString());
        if(cl.hasSuperclass())
        {
            String superClassName = cl.getSuperclass().getName();
            if(!"java.lang.Object".equals(superClassName))
                out.print((new StringBuilder()).append(" extends ").append(RemoveFullyQualifiedName.getReducedName(importList, superClassName, cl.getType())).toString());
        }
        Iterator interfaceIt = cl.getInterfaces().iterator();
        if(interfaceIt.hasNext())
        {
            if(cl.isInterface())
                out.print(" extends ");
            else
                out.print(" implements ");
            out.print(((SootClass)interfaceIt.next()).getName());
            for(; interfaceIt.hasNext(); out.print((new StringBuilder()).append(", ").append(((SootClass)interfaceIt.next()).getName()).toString()));
        }
        out.println();
        out.println("{");
        interfaceIt = cl.getFields().iterator();
        do
        {
            if(!interfaceIt.hasNext())
                break;
            SootField f = (SootField)interfaceIt.next();
            if(!f.isPhantom())
            {
                Type fieldType = f.getType();
                String qualifiers = (new StringBuilder()).append(Modifier.toString(f.getModifiers())).append(" ").append(RemoveFullyQualifiedName.getReducedName(importList, fieldType.toString(), fieldType)).toString().trim();
                String declaration;
                if(qualifiers.isEmpty())
                    declaration = Scene.v().quotedNameOf(f.getName());
                else
                    declaration = (new StringBuilder()).append(qualifiers).append(" ").append(Scene.v().quotedNameOf(f.getName())).toString();
                if(f.isFinal() && f.isStatic())
                    printTags(f, declaration, out);
                else
                    out.println((new StringBuilder()).append("    ").append(declaration).append(';').toString());
            }
        } while(true);
        Iterator methodIt = cl.methodIterator();
        if(methodIt.hasNext())
        {
            if(cl.getMethodCount() != 0)
                out.println();
            do
            {
                SootMethod method = (SootMethod)methodIt.next();
                if(!method.isPhantom())
                    if(!Modifier.isAbstract(method.getModifiers()) && !Modifier.isNative(method.getModifiers()))
                    {
                        if(!method.hasActiveBody())
                            throw new RuntimeException((new StringBuilder()).append("method ").append(method.getName()).append(" has no active body!").toString());
                        printTo(method.getActiveBody(), out);
                        if(methodIt.hasNext())
                            out.println();
                    } else
                    {
                        out.print("    ");
                        out.print(method.getDavaDeclaration());
                        out.println(";");
                        if(methodIt.hasNext())
                            out.println();
                    }
            } while(methodIt.hasNext());
        }
        if(G.v().SootClassNeedsDavaSuperHandlerClass.contains(cl))
        {
            out.println("\n    private static class DavaSuperHandler{");
            out.println("         java.util.Vector myVector = new java.util.Vector();");
            out.println("\n         public Object get(int pos){");
            out.println("            return myVector.elementAt(pos);");
            out.println("         }");
            out.println("\n         public void store(Object obj){");
            out.println("            myVector.add(obj);");
            out.println("         }");
            out.println("    }");
        }
        out.println("}");
    }

    private void printTags(SootField f, String declaration, PrintWriter out)
    {
        Type fieldType = f.getType();
        if(fieldType instanceof DoubleType)
        {
            DoubleConstantValueTag t = (DoubleConstantValueTag)f.getTag("DoubleConstantValueTag");
            if(t != null)
            {
                out.println((new StringBuilder()).append("    ").append(declaration).append(" = ").append(t.getDoubleValue()).append(';').toString());
                return;
            }
        } else
        if(fieldType instanceof FloatType)
        {
            FloatConstantValueTag t = (FloatConstantValueTag)f.getTag("FloatConstantValueTag");
            if(t != null)
            {
                out.println((new StringBuilder()).append("    ").append(declaration).append(" = ").append(t.getFloatValue()).append("f;").toString());
                return;
            }
        } else
        if(fieldType instanceof LongType)
        {
            LongConstantValueTag t = (LongConstantValueTag)f.getTag("LongConstantValueTag");
            if(t != null)
            {
                out.println((new StringBuilder()).append("    ").append(declaration).append(" = ").append(t.getLongValue()).append("l;").toString());
                return;
            }
        } else
        if(fieldType instanceof CharType)
        {
            IntegerConstantValueTag t = (IntegerConstantValueTag)f.getTag("IntegerConstantValueTag");
            if(t != null)
            {
                out.println((new StringBuilder()).append("    ").append(declaration).append(" = '").append((char)t.getIntValue()).append("';").toString());
                return;
            }
        } else
        if(fieldType instanceof BooleanType)
        {
            IntegerConstantValueTag t = (IntegerConstantValueTag)f.getTag("IntegerConstantValueTag");
            if(t != null)
            {
                out.println((new StringBuilder()).append("    ").append(declaration).append(t.getIntValue() != 0 ? " = true;" : " = false;").toString());
                return;
            }
        } else
        if((fieldType instanceof IntType) || (fieldType instanceof ByteType) || (fieldType instanceof ShortType))
        {
            IntegerConstantValueTag t = (IntegerConstantValueTag)f.getTag("IntegerConstantValueTag");
            if(t != null)
            {
                out.println((new StringBuilder()).append("    ").append(declaration).append(" = ").append(t.getIntValue()).append(';').toString());
                return;
            }
        } else
        {
            StringConstantValueTag t = (StringConstantValueTag)f.getTag("StringConstantValueTag");
            if(t != null)
            {
                out.println((new StringBuilder()).append("    ").append(declaration).append(" = \"").append(t.getStringValue()).append("\";").toString());
                return;
            }
        }
        out.println((new StringBuilder()).append("    ").append(declaration).append(';').toString());
    }

    private void printTo(Body b, PrintWriter out)
    {
        b.validate();
        out.println((new StringBuilder()).append("    ").append(b.getMethod().getDavaDeclaration()).toString());
        if(Options.v().print_tags_in_output())
        {
            Tag t;
            for(Iterator iterator = b.getMethod().getTags().iterator(); iterator.hasNext(); out.println(t))
                t = (Tag)iterator.next();

        }
        out.println("    {");
        printStatementsInBody(b, out);
        out.println("    }");
    }
}
