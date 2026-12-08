package com.google.protobuf;

import com.google.protobuf.MapEntryLite;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@CheckReturnValue
/* loaded from: classes3.dex */
interface Writer {

    /*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.nodes.MethodNode.getBasicBlocks()" is null
        	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.processMth(ProcessKotlinInternals.java:93)
        	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.visit(ProcessKotlinInternals.java:84)
        */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class FieldOrder {
        private static final /* synthetic */ FieldOrder[] $VALUES = null;
        public static final FieldOrder ASCENDING = null;
        public static final FieldOrder DESCENDING = null;

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-182998207 < 0) in method: com.google.protobuf.Writer.FieldOrder.<init>(java.lang.String, int):void, file: classes3.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:109)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-182998207 < 0)
            	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
            	at java.base/java.nio.Buffer.position(Unknown Source)
            	at java.base/java.nio.ByteBuffer.position(Unknown Source)
            	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
            	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
            	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
            	... 7 more
            */
        private FieldOrder(java.lang.String r1, int r2) {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-182998207 < 0) in method: com.google.protobuf.Writer.FieldOrder.<init>(java.lang.String, int):void, file: classes3.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Writer.FieldOrder.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (51926046 > 10487816) in method: com.google.protobuf.Writer.FieldOrder.valueOf(java.lang.String):com.google.protobuf.Writer$FieldOrder, file: classes3.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:109)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (51926046 > 10487816)
            	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
            	at java.base/java.nio.Buffer.position(Unknown Source)
            	at java.base/java.nio.ByteBuffer.position(Unknown Source)
            	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
            	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
            	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
            	... 7 more
            */
        public static com.google.protobuf.Writer.FieldOrder valueOf(java.lang.String r0) {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (51926046 > 10487816) in method: com.google.protobuf.Writer.FieldOrder.valueOf(java.lang.String):com.google.protobuf.Writer$FieldOrder, file: classes3.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Writer.FieldOrder.valueOf(java.lang.String):com.google.protobuf.Writer$FieldOrder");
        }

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-1252292358 < 0) in method: com.google.protobuf.Writer.FieldOrder.values():com.google.protobuf.Writer$FieldOrder[], file: classes3.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:109)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-1252292358 < 0)
            	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
            	at java.base/java.nio.Buffer.position(Unknown Source)
            	at java.base/java.nio.ByteBuffer.position(Unknown Source)
            	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
            	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
            	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
            	... 7 more
            */
        public static com.google.protobuf.Writer.FieldOrder[] values() {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-1252292358 < 0) in method: com.google.protobuf.Writer.FieldOrder.values():com.google.protobuf.Writer$FieldOrder[], file: classes3.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Writer.FieldOrder.values():com.google.protobuf.Writer$FieldOrder[]");
        }
    }

    FieldOrder fieldOrder();

    void writeBool(int fieldNumber, boolean value) throws IOException;

    void writeBoolList(int fieldNumber, List<Boolean> value, boolean packed) throws IOException;

    void writeBytes(int fieldNumber, ByteString value) throws IOException;

    void writeBytesList(int fieldNumber, List<ByteString> value) throws IOException;

    void writeDouble(int fieldNumber, double value) throws IOException;

    void writeDoubleList(int fieldNumber, List<Double> value, boolean packed) throws IOException;

    @Deprecated
    void writeEndGroup(int fieldNumber) throws IOException;

    void writeEnum(int fieldNumber, int value) throws IOException;

    void writeEnumList(int fieldNumber, List<Integer> value, boolean packed) throws IOException;

    void writeFixed32(int fieldNumber, int value) throws IOException;

    void writeFixed32List(int fieldNumber, List<Integer> value, boolean packed) throws IOException;

    void writeFixed64(int fieldNumber, long value) throws IOException;

    void writeFixed64List(int fieldNumber, List<Long> value, boolean packed) throws IOException;

    void writeFloat(int fieldNumber, float value) throws IOException;

    void writeFloatList(int fieldNumber, List<Float> value, boolean packed) throws IOException;

    @Deprecated
    void writeGroup(int fieldNumber, Object value) throws IOException;

    @Deprecated
    void writeGroup(int fieldNumber, Object value, Schema schema) throws IOException;

    @Deprecated
    void writeGroupList(int fieldNumber, List<?> value) throws IOException;

    @Deprecated
    void writeGroupList(int fieldNumber, List<?> value, Schema schema) throws IOException;

    void writeInt32(int fieldNumber, int value) throws IOException;

    void writeInt32List(int fieldNumber, List<Integer> value, boolean packed) throws IOException;

    void writeInt64(int fieldNumber, long value) throws IOException;

    void writeInt64List(int fieldNumber, List<Long> value, boolean packed) throws IOException;

    <K, V> void writeMap(int fieldNumber, MapEntryLite.Metadata<K, V> metadata, Map<K, V> map) throws IOException;

    void writeMessage(int fieldNumber, Object value) throws IOException;

    void writeMessage(int fieldNumber, Object value, Schema schema) throws IOException;

    void writeMessageList(int fieldNumber, List<?> value) throws IOException;

    void writeMessageList(int fieldNumber, List<?> value, Schema schema) throws IOException;

    void writeMessageSetItem(int fieldNumber, Object value) throws IOException;

    void writeSFixed32(int fieldNumber, int value) throws IOException;

    void writeSFixed32List(int fieldNumber, List<Integer> value, boolean packed) throws IOException;

    void writeSFixed64(int fieldNumber, long value) throws IOException;

    void writeSFixed64List(int fieldNumber, List<Long> value, boolean packed) throws IOException;

    void writeSInt32(int fieldNumber, int value) throws IOException;

    void writeSInt32List(int fieldNumber, List<Integer> value, boolean packed) throws IOException;

    void writeSInt64(int fieldNumber, long value) throws IOException;

    void writeSInt64List(int fieldNumber, List<Long> value, boolean packed) throws IOException;

    @Deprecated
    void writeStartGroup(int fieldNumber) throws IOException;

    void writeString(int fieldNumber, String value) throws IOException;

    void writeStringList(int fieldNumber, List<String> value) throws IOException;

    void writeUInt32(int fieldNumber, int value) throws IOException;

    void writeUInt32List(int fieldNumber, List<Integer> value, boolean packed) throws IOException;

    void writeUInt64(int fieldNumber, long value) throws IOException;

    void writeUInt64List(int fieldNumber, List<Long> value, boolean packed) throws IOException;
}
