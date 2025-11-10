// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DebugInfoItem.java

package org.jf.dexlib2.dexbacked.raw;

import org.jf.dexlib2.dexbacked.*;
import org.jf.dexlib2.dexbacked.raw.util.DexAnnotator;
import org.jf.dexlib2.util.AnnotatedBytes;

// Referenced classes of package org.jf.dexlib2.dexbacked.raw:
//            MapItem, SectionAnnotator, StringIdItem, TypeIdItem

public class DebugInfoItem
{

    public DebugInfoItem()
    {
    }

    public static SectionAnnotator makeAnnotator(DexAnnotator annotator, MapItem mapItem)
    {
        return new SectionAnnotator(annotator, mapItem) {

            public String getItemName()
            {
                return "debug_info_item";
            }

            public void annotateItem(AnnotatedBytes out, int itemIndex, String itemIdentity)
            {
                DexReader reader = dexFile.getBuffer().readerAt(out.getCursor());
                int lineStart = reader.readBigUleb128();
                out.annotateTo(reader.getOffset(), "line_start = %d", new Object[] {
                    Long.valueOf((long)lineStart & 0xffffffffL)
                });
                int parametersSize = reader.readSmallUleb128();
                out.annotateTo(reader.getOffset(), "parameters_size = %d", new Object[] {
                    Integer.valueOf(parametersSize)
                });
                if(parametersSize > 0)
                {
                    out.annotate(0, "parameters:", new Object[0]);
                    out.indent();
                    for(int i = 0; i < parametersSize; i++)
                    {
                        int paramaterIndex = reader.readSmallUleb128() - 1;
                        out.annotateTo(reader.getOffset(), "%s", new Object[] {
                            StringIdItem.getOptionalReferenceAnnotation(dexFile, paramaterIndex, true)
                        });
                    }

                    out.deindent();
                }
                out.annotate(0, "debug opcodes:", new Object[0]);
                out.indent();
                int codeAddress = 0;
                int lineNumber = lineStart;
label0:
                do
                {
                    int opcode = reader.readUbyte();
                    switch(opcode)
                    {
                    case 0: // '\0'
                    {
                        out.annotateTo(reader.getOffset(), "DBG_END_SEQUENCE", new Object[0]);
                        break label0;
                    }

                    case 1: // '\001'
                    {
                        out.annotateTo(reader.getOffset(), "DBG_ADVANCE_PC", new Object[0]);
                        out.indent();
                        int addressDiff = reader.readSmallUleb128();
                        codeAddress += addressDiff;
                        out.annotateTo(reader.getOffset(), "addr_diff = +0x%x: 0x%x", new Object[] {
                            Integer.valueOf(addressDiff), Integer.valueOf(codeAddress)
                        });
                        out.deindent();
                        break;
                    }

                    case 2: // '\002'
                    {
                        out.annotateTo(reader.getOffset(), "DBG_ADVANCE_LINE", new Object[0]);
                        out.indent();
                        int lineDiff = reader.readSleb128();
                        lineNumber += lineDiff;
                        out.annotateTo(reader.getOffset(), "line_diff = +%d: %d", new Object[] {
                            Integer.valueOf(Math.abs(lineDiff)), Integer.valueOf(lineNumber)
                        });
                        out.deindent();
                        break;
                    }

                    case 3: // '\003'
                    {
                        out.annotateTo(reader.getOffset(), "DBG_START_LOCAL", new Object[0]);
                        out.indent();
                        int registerNum = reader.readSmallUleb128();
                        out.annotateTo(reader.getOffset(), "register_num = v%d", new Object[] {
                            Integer.valueOf(registerNum)
                        });
                        int nameIndex = reader.readSmallUleb128() - 1;
                        out.annotateTo(reader.getOffset(), "name_idx = %s", new Object[] {
                            StringIdItem.getOptionalReferenceAnnotation(dexFile, nameIndex, true)
                        });
                        int typeIndex = reader.readSmallUleb128() - 1;
                        out.annotateTo(reader.getOffset(), "type_idx = %s", new Object[] {
                            TypeIdItem.getOptionalReferenceAnnotation(dexFile, typeIndex)
                        });
                        out.deindent();
                        break;
                    }

                    case 4: // '\004'
                    {
                        out.annotateTo(reader.getOffset(), "DBG_START_LOCAL_EXTENDED", new Object[0]);
                        out.indent();
                        int registerNum = reader.readSmallUleb128();
                        out.annotateTo(reader.getOffset(), "register_num = v%d", new Object[] {
                            Integer.valueOf(registerNum)
                        });
                        int nameIndex = reader.readSmallUleb128() - 1;
                        out.annotateTo(reader.getOffset(), "name_idx = %s", new Object[] {
                            StringIdItem.getOptionalReferenceAnnotation(dexFile, nameIndex, true)
                        });
                        int typeIndex = reader.readSmallUleb128() - 1;
                        out.annotateTo(reader.getOffset(), "type_idx = %s", new Object[] {
                            TypeIdItem.getOptionalReferenceAnnotation(dexFile, typeIndex)
                        });
                        int sigIndex = reader.readSmallUleb128() - 1;
                        out.annotateTo(reader.getOffset(), "sig_idx = %s", new Object[] {
                            StringIdItem.getOptionalReferenceAnnotation(dexFile, sigIndex, true)
                        });
                        out.deindent();
                        break;
                    }

                    case 5: // '\005'
                    {
                        out.annotateTo(reader.getOffset(), "DBG_END_LOCAL", new Object[0]);
                        out.indent();
                        int registerNum = reader.readSmallUleb128();
                        out.annotateTo(reader.getOffset(), "register_num = v%d", new Object[] {
                            Integer.valueOf(registerNum)
                        });
                        out.deindent();
                        break;
                    }

                    case 6: // '\006'
                    {
                        out.annotateTo(reader.getOffset(), "DBG_RESTART_LOCAL", new Object[0]);
                        out.indent();
                        int registerNum = reader.readSmallUleb128();
                        out.annotateTo(reader.getOffset(), "register_num = v%d", new Object[] {
                            Integer.valueOf(registerNum)
                        });
                        out.deindent();
                        break;
                    }

                    case 7: // '\007'
                    {
                        out.annotateTo(reader.getOffset(), "DBG_SET_PROLOGUE_END", new Object[0]);
                        break;
                    }

                    case 8: // '\b'
                    {
                        out.annotateTo(reader.getOffset(), "DBG_SET_EPILOGUE_BEGIN", new Object[0]);
                        break;
                    }

                    case 9: // '\t'
                    {
                        out.annotateTo(reader.getOffset(), "DBG_SET_FILE", new Object[0]);
                        out.indent();
                        int nameIdx = reader.readSmallUleb128() - 1;
                        out.annotateTo(reader.getOffset(), "name_idx = %s", new Object[] {
                            StringIdItem.getOptionalReferenceAnnotation(dexFile, nameIdx)
                        });
                        out.deindent();
                        break;
                    }

                    default:
                    {
                        int adjusted = opcode - 10;
                        int addressDiff = adjusted / 15;
                        int lineDiff = adjusted % 15 - 4;
                        codeAddress += addressDiff;
                        lineNumber += lineDiff;
                        out.annotateTo(reader.getOffset(), "address_diff = +0x%x:0x%x, line_diff = +%d:%d, ", new Object[] {
                            Integer.valueOf(addressDiff), Integer.valueOf(codeAddress), Integer.valueOf(lineDiff), Integer.valueOf(lineNumber)
                        });
                        break;
                    }
                    }
                } while(true);
                out.deindent();
            }

        }
;
    }
}
