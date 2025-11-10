// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ComplexSymbolFactory.java

package java_cup.runtime;

import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;

// Referenced classes of package java_cup.runtime:
//            SymbolFactory, Symbol

public class ComplexSymbolFactory
    implements SymbolFactory
{
    public static class ComplexSymbol extends Symbol
    {

        public String toString()
        {
            if(xleft == null || xright == null)
                return (new StringBuilder("Symbol: ")).append(name).toString();
            else
                return (new StringBuilder("Symbol: ")).append(name).append(" (").append(xleft).append(" - ").append(xright).append(")").toString();
        }

        public String getName()
        {
            return name;
        }

        public Location getLeft()
        {
            return xleft;
        }

        public Location getRight()
        {
            return xright;
        }

        protected String name;
        public Location xleft;
        public Location xright;

        public ComplexSymbol(String name, int id)
        {
            super(id);
            this.name = name;
        }

        public ComplexSymbol(String name, int id, Object value)
        {
            super(id, value);
            this.name = name;
        }

        public ComplexSymbol(String name, int id, int state)
        {
            super(id, state);
            this.name = name;
        }

        public ComplexSymbol(String name, int id, Symbol left, Symbol right)
        {
            super(id, left, right);
            this.name = name;
            if(left != null)
                xleft = ((ComplexSymbol)left).xleft;
            if(right != null)
                xright = ((ComplexSymbol)right).xright;
        }

        public ComplexSymbol(String name, int id, Location left, Location right)
        {
            super(id, left.offset, right.offset);
            this.name = name;
            xleft = left;
            xright = right;
        }

        public ComplexSymbol(String name, int id, Symbol left, Symbol right, Object value)
        {
            super(id, left.left, right.right, value);
            this.name = name;
            if(left != null)
                xleft = ((ComplexSymbol)left).xleft;
            if(right != null)
                xright = ((ComplexSymbol)right).xright;
        }

        public ComplexSymbol(String name, int id, Symbol left, Object value)
        {
            super(id, left.right, left.right, value);
            this.name = name;
            if(left != null)
            {
                xleft = ((ComplexSymbol)left).xright;
                xright = ((ComplexSymbol)left).xright;
            }
        }

        public ComplexSymbol(String name, int id, Location left, Location right, Object value)
        {
            super(id, left.offset, right.offset, value);
            this.name = name;
            xleft = left;
            xright = right;
        }
    }

    public static class Location
    {

        public int getColumn()
        {
            return column;
        }

        public int getLine()
        {
            return line;
        }

        public void move(int linediff, int coldiff, int offsetdiff)
        {
            if(line >= 0)
                line += linediff;
            if(column >= 0)
                column += coldiff;
            if(offset >= 0)
                offset += offsetdiff;
        }

        public static Location clone(Location other)
        {
            return new Location(other);
        }

        public String getUnit()
        {
            return unit;
        }

        public String toString()
        {
            return (new StringBuilder(String.valueOf(getUnit()))).append(":").append(getLine()).append("/").append(getColumn()).append("(").append(offset).append(")").toString();
        }

        public void toXML(XMLStreamWriter writer, String orientation)
            throws XMLStreamException
        {
            writer.writeStartElement("location");
            writer.writeAttribute("compilationunit", unit);
            writer.writeAttribute("orientation", orientation);
            writer.writeAttribute("linenumber", (new StringBuilder(String.valueOf(line))).toString());
            writer.writeAttribute("columnnumber", (new StringBuilder(String.valueOf(column))).toString());
            writer.writeAttribute("offset", (new StringBuilder(String.valueOf(offset))).toString());
            writer.writeEndElement();
        }

        public int getOffset()
        {
            return offset;
        }

        private String unit;
        private int line;
        private int column;
        private int offset;


        public Location(Location other)
        {
            this(other.unit, other.line, other.column, other.offset);
        }

        public Location(String unit, int line, int column, int offset)
        {
            this(unit, line, column);
            this.offset = offset;
        }

        public Location(String unit, int line, int column)
        {
            this.unit = "unknown";
            offset = -1;
            this.unit = unit;
            this.line = line;
            this.column = column;
        }

        public Location(int line, int column, int offset)
        {
            this(line, column);
            this.offset = offset;
        }

        public Location(int line, int column)
        {
            unit = "unknown";
            offset = -1;
            this.line = line;
            this.column = column;
        }
    }


    public ComplexSymbolFactory()
    {
    }

    public Symbol newSymbol(String name, int id, Location left, Location right, Object value)
    {
        return new ComplexSymbol(name, id, left, right, value);
    }

    public Symbol newSymbol(String name, int id, Location left, Location right)
    {
        return new ComplexSymbol(name, id, left, right);
    }

    public Symbol newSymbol(String name, int id, Symbol left, Object value)
    {
        return new ComplexSymbol(name, id, left, value);
    }

    public Symbol newSymbol(String name, int id, Symbol left, Symbol right, Object value)
    {
        return new ComplexSymbol(name, id, left, right, value);
    }

    public Symbol newSymbol(String name, int id, Symbol left, Symbol right)
    {
        return new ComplexSymbol(name, id, left, right);
    }

    public Symbol newSymbol(String name, int id)
    {
        return new ComplexSymbol(name, id);
    }

    public Symbol newSymbol(String name, int id, Object value)
    {
        return new ComplexSymbol(name, id, value);
    }

    public Symbol startSymbol(String name, int id, int state)
    {
        return new ComplexSymbol(name, id, state);
    }
}
