// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DebugInfo.java

package org.jf.dexlib2.dexbacked.util;

import com.google.common.collect.ImmutableSet;
import java.util.Arrays;
import java.util.Iterator;
import org.jf.dexlib2.AccessFlags;
import org.jf.dexlib2.dexbacked.*;
import org.jf.dexlib2.iface.debug.*;
import org.jf.dexlib2.immutable.debug.*;

// Referenced classes of package org.jf.dexlib2.dexbacked.util:
//            ParameterIterator, VariableSizeLookaheadIterator, VariableSizeIterator

public abstract class DebugInfo
    implements Iterable
{
    private static class DebugInfoImpl extends DebugInfo
    {

        public Iterator iterator()
        {
            DexReader reader = dexFile.getDataBuffer().readerAt(debugInfoOffset);
            int lineNumberStart = reader.readBigUleb128();
            int registerCount = methodImpl.getRegisterCount();
            LocalInfo locals[] = new LocalInfo[registerCount];
            Arrays.fill(locals, EMPTY_LOCAL_INFO);
            DexBackedMethod method = methodImpl.method;
            Iterator parameterIterator = new ParameterIterator(method.getParameterTypes(), method.getParameterAnnotations(), getParameterNames(reader));
            int parameterIndex = 0;
            if(!AccessFlags.STATIC.isSet(methodImpl.method.getAccessFlags()))
                locals[parameterIndex++] = new LocalInfo() {

                    public String getName()
                    {
                        return "this";
                    }

                    public String getType()
                    {
                        return methodImpl.method.getDefiningClass();
                    }

                    public String getSignature()
                    {
                        return null;
                    }

                    final DebugInfoImpl this$0;

                
                {
                    this.this$0 = DebugInfoImpl.this;
                    super();
                }
                }
;
            while(parameterIterator.hasNext()) 
                locals[parameterIndex++] = (LocalInfo)parameterIterator.next();
            if(parameterIndex < registerCount)
            {
                int localIndex = registerCount - 1;
                do
                {
                    if(--parameterIndex <= -1)
                        break;
                    LocalInfo currentLocal = locals[parameterIndex];
                    String type = currentLocal.getType();
                    if(type != null && (type.equals("J") || type.equals("D")) && --localIndex == parameterIndex)
                        break;
                    locals[localIndex] = currentLocal;
                    locals[parameterIndex] = EMPTY_LOCAL_INFO;
                    localIndex--;
                } while(true);
            }
            return new VariableSizeLookaheadIterator(lineNumberStart, locals) {

                protected DebugItem readNextItem(DexReader reader)
                {
                    do
                    {
                        int next = reader.readUbyte();
                        switch(next)
                        {
                        case 0: // '\0'
                        {
                            return (DebugItem)endOfData();
                        }

                        case 1: // '\001'
                        {
                            int addressDiff = reader.readSmallUleb128();
                            codeAddress += addressDiff;
                            break;
                        }

                        case 2: // '\002'
                        {
                            int lineDiff = reader.readSleb128();
                            lineNumber += lineDiff;
                            break;
                        }

                        case 3: // '\003'
                        {
                            int register = reader.readSmallUleb128();
                            String name = (String)dexFile.getStringSection().getOptional(reader.readSmallUleb128() - 1);
                            String type = (String)dexFile.getTypeSection().getOptional(reader.readSmallUleb128() - 1);
                            ImmutableStartLocal startLocal = new ImmutableStartLocal(codeAddress, register, name, type, null);
                            if(register >= 0 && register < locals.length)
                                locals[register] = startLocal;
                            return startLocal;
                        }

                        case 4: // '\004'
                        {
                            int register = reader.readSmallUleb128();
                            String name = (String)dexFile.getStringSection().getOptional(reader.readSmallUleb128() - 1);
                            String type = (String)dexFile.getTypeSection().getOptional(reader.readSmallUleb128() - 1);
                            String signature = (String)dexFile.getStringSection().getOptional(reader.readSmallUleb128() - 1);
                            ImmutableStartLocal startLocal = new ImmutableStartLocal(codeAddress, register, name, type, signature);
                            if(register >= 0 && register < locals.length)
                                locals[register] = startLocal;
                            return startLocal;
                        }

                        case 5: // '\005'
                        {
                            int register = reader.readSmallUleb128();
                            boolean replaceLocalInTable = true;
                            LocalInfo localInfo;
                            if(register >= 0 && register < locals.length)
                            {
                                localInfo = locals[register];
                            } else
                            {
                                localInfo = DebugInfoImpl.EMPTY_LOCAL_INFO;
                                replaceLocalInTable = false;
                            }
                            if(localInfo instanceof EndLocal)
                            {
                                localInfo = DebugInfoImpl.EMPTY_LOCAL_INFO;
                                replaceLocalInTable = false;
                            }
                            ImmutableEndLocal endLocal = new ImmutableEndLocal(codeAddress, register, localInfo.getName(), localInfo.getType(), localInfo.getSignature());
                            if(replaceLocalInTable)
                                locals[register] = endLocal;
                            return endLocal;
                        }

                        case 6: // '\006'
                        {
                            int register = reader.readSmallUleb128();
                            LocalInfo localInfo;
                            if(register >= 0 && register < locals.length)
                                localInfo = locals[register];
                            else
                                localInfo = DebugInfoImpl.EMPTY_LOCAL_INFO;
                            ImmutableRestartLocal restartLocal = new ImmutableRestartLocal(codeAddress, register, localInfo.getName(), localInfo.getType(), localInfo.getSignature());
                            if(register >= 0 && register < locals.length)
                                locals[register] = restartLocal;
                            return restartLocal;
                        }

                        case 7: // '\007'
                        {
                            return new ImmutablePrologueEnd(codeAddress);
                        }

                        case 8: // '\b'
                        {
                            return new ImmutableEpilogueBegin(codeAddress);
                        }

                        case 9: // '\t'
                        {
                            String sourceFile = (String)dexFile.getStringSection().getOptional(reader.readSmallUleb128() - 1);
                            return new ImmutableSetSourceFile(codeAddress, sourceFile);
                        }

                        default:
                        {
                            int adjusted = next - 10;
                            codeAddress += adjusted / 15;
                            lineNumber += adjusted % 15 - 4;
                            return new ImmutableLineNumber(codeAddress, lineNumber);
                        }
                        }
                    } while(true);
                }

                protected volatile Object readNextItem(DexReader dexreader)
                {
                    return readNextItem(dexreader);
                }

                private int codeAddress;
                private int lineNumber;
                final int val$lineNumberStart;
                final LocalInfo val$locals[];
                final DebugInfoImpl this$0;

                
                {
                    this.this$0 = DebugInfoImpl.this;
                    lineNumberStart = i;
                    locals = alocalinfo;
                    super(buffer, offset);
                    codeAddress = 0;
                    lineNumber = lineNumberStart;
                }
            }
;
        }

        public VariableSizeIterator getParameterNames(DexReader reader)
        {
            if(reader == null)
            {
                reader = dexFile.getDataBuffer().readerAt(debugInfoOffset);
                reader.skipUleb128();
            }
            int parameterNameCount = reader.readSmallUleb128();
            return new VariableSizeIterator(reader, parameterNameCount) {

                protected String readNextItem(DexReader reader, int index)
                {
                    return (String)dexFile.getStringSection().getOptional(reader.readSmallUleb128() - 1);
                }

                protected volatile Object readNextItem(DexReader dexreader, int i)
                {
                    return readNextItem(dexreader, i);
                }

                final DebugInfoImpl this$0;

                
                {
                    this.this$0 = DebugInfoImpl.this;
                    super(reader, size);
                }
            }
;
        }

        public int getSize()
        {
            Iterator iter;
            for(iter = iterator(); iter.hasNext(); iter.next());
            return ((VariableSizeLookaheadIterator)iter).getReaderOffset() - debugInfoOffset;
        }

        public volatile Iterator getParameterNames(DexReader dexreader)
        {
            return getParameterNames(dexreader);
        }

        public final DexBackedDexFile dexFile;
        private final int debugInfoOffset;
        private final DexBackedMethodImplementation methodImpl;
        private static final LocalInfo EMPTY_LOCAL_INFO = new LocalInfo() {

            public String getName()
            {
                return null;
            }

            public String getType()
            {
                return null;
            }

            public String getSignature()
            {
                return null;
            }

        }
;




        public DebugInfoImpl(DexBackedDexFile dexFile, int debugInfoOffset, DexBackedMethodImplementation methodImpl)
        {
            this.dexFile = dexFile;
            this.debugInfoOffset = debugInfoOffset;
            this.methodImpl = methodImpl;
        }
    }

    private static class EmptyDebugInfo extends DebugInfo
    {

        public Iterator iterator()
        {
            return ImmutableSet.of().iterator();
        }

        public Iterator getParameterNames(DexReader reader)
        {
            return ImmutableSet.of().iterator();
        }

        public int getSize()
        {
            return 0;
        }

        public static final EmptyDebugInfo INSTANCE = new EmptyDebugInfo();


        private EmptyDebugInfo()
        {
        }
    }


    public DebugInfo()
    {
    }

    public abstract Iterator getParameterNames(DexReader dexreader);

    public abstract int getSize();

    public static DebugInfo newOrEmpty(DexBackedDexFile dexFile, int debugInfoOffset, DexBackedMethodImplementation methodImpl)
    {
        if(debugInfoOffset == 0)
            return EmptyDebugInfo.INSTANCE;
        else
            return new DebugInfoImpl(dexFile, debugInfoOffset, methodImpl);
    }
}
