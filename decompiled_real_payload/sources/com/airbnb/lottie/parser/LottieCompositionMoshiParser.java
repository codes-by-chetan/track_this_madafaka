package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.JsonReader;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes.dex */
public class LottieCompositionMoshiParser {
    static JsonReader.Options ASSETS_NAMES;
    private static final JsonReader.Options FONT_NAMES = null;
    private static final JsonReader.Options MARKER_NAMES = null;
    private static final JsonReader.Options NAMES = null;

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (1493664320 > 10664496) in method: com.airbnb.lottie.parser.LottieCompositionMoshiParser.parse(com.airbnb.lottie.parser.moshi.JsonReader):com.airbnb.lottie.LottieComposition, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:109)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition > limit: (1493664320 > 10664496)
        	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
        	at java.base/java.nio.Buffer.position(Unknown Source)
        	at java.base/java.nio.ByteBuffer.position(Unknown Source)
        	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
        	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
        	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
        	... 6 more
        */
    public static com.airbnb.lottie.LottieComposition parse(com.airbnb.lottie.parser.moshi.JsonReader r0) throws java.io.IOException {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (1493664320 > 10664496) in method: com.airbnb.lottie.parser.LottieCompositionMoshiParser.parse(com.airbnb.lottie.parser.moshi.JsonReader):com.airbnb.lottie.LottieComposition, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.LottieCompositionMoshiParser.parse(com.airbnb.lottie.parser.moshi.JsonReader):com.airbnb.lottie.LottieComposition");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-964007494 < 0) in method: com.airbnb.lottie.parser.LottieCompositionMoshiParser.parseAssets(com.airbnb.lottie.parser.moshi.JsonReader, com.airbnb.lottie.LottieComposition, java.util.Map<java.lang.String, java.util.List<com.airbnb.lottie.model.layer.Layer>>, java.util.Map<java.lang.String, com.airbnb.lottie.LottieImageAsset>):void, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:109)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-964007494 < 0)
        	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
        	at java.base/java.nio.Buffer.position(Unknown Source)
        	at java.base/java.nio.ByteBuffer.position(Unknown Source)
        	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
        	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
        	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
        	... 6 more
        */
    private static void parseAssets(com.airbnb.lottie.parser.moshi.JsonReader r0, com.airbnb.lottie.LottieComposition r1, java.util.Map<java.lang.String, java.util.List<com.airbnb.lottie.model.layer.Layer>> r2, java.util.Map<java.lang.String, com.airbnb.lottie.LottieImageAsset> r3) throws java.io.IOException {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-964007494 < 0) in method: com.airbnb.lottie.parser.LottieCompositionMoshiParser.parseAssets(com.airbnb.lottie.parser.moshi.JsonReader, com.airbnb.lottie.LottieComposition, java.util.Map<java.lang.String, java.util.List<com.airbnb.lottie.model.layer.Layer>>, java.util.Map<java.lang.String, com.airbnb.lottie.LottieImageAsset>):void, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.LottieCompositionMoshiParser.parseAssets(com.airbnb.lottie.parser.moshi.JsonReader, com.airbnb.lottie.LottieComposition, java.util.Map, java.util.Map):void");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-1787448886 < 0) in method: com.airbnb.lottie.parser.LottieCompositionMoshiParser.parseChars(com.airbnb.lottie.parser.moshi.JsonReader, com.airbnb.lottie.LottieComposition, androidx.collection.SparseArrayCompat<com.airbnb.lottie.model.FontCharacter>):void, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:109)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-1787448886 < 0)
        	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
        	at java.base/java.nio.Buffer.position(Unknown Source)
        	at java.base/java.nio.ByteBuffer.position(Unknown Source)
        	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
        	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
        	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
        	... 6 more
        */
    private static void parseChars(com.airbnb.lottie.parser.moshi.JsonReader r0, com.airbnb.lottie.LottieComposition r1, androidx.collection.SparseArrayCompat<com.airbnb.lottie.model.FontCharacter> r2) throws java.io.IOException {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-1787448886 < 0) in method: com.airbnb.lottie.parser.LottieCompositionMoshiParser.parseChars(com.airbnb.lottie.parser.moshi.JsonReader, com.airbnb.lottie.LottieComposition, androidx.collection.SparseArrayCompat<com.airbnb.lottie.model.FontCharacter>):void, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.LottieCompositionMoshiParser.parseChars(com.airbnb.lottie.parser.moshi.JsonReader, com.airbnb.lottie.LottieComposition, androidx.collection.SparseArrayCompat):void");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-1751616078 < 0) in method: com.airbnb.lottie.parser.LottieCompositionMoshiParser.parseFonts(com.airbnb.lottie.parser.moshi.JsonReader, java.util.Map<java.lang.String, com.airbnb.lottie.model.Font>):void, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:109)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-1751616078 < 0)
        	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
        	at java.base/java.nio.Buffer.position(Unknown Source)
        	at java.base/java.nio.ByteBuffer.position(Unknown Source)
        	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
        	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
        	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
        	... 6 more
        */
    private static void parseFonts(com.airbnb.lottie.parser.moshi.JsonReader r0, java.util.Map<java.lang.String, com.airbnb.lottie.model.Font> r1) throws java.io.IOException {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-1751616078 < 0) in method: com.airbnb.lottie.parser.LottieCompositionMoshiParser.parseFonts(com.airbnb.lottie.parser.moshi.JsonReader, java.util.Map<java.lang.String, com.airbnb.lottie.model.Font>):void, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.LottieCompositionMoshiParser.parseFonts(com.airbnb.lottie.parser.moshi.JsonReader, java.util.Map):void");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-1897268188 < 0) in method: com.airbnb.lottie.parser.LottieCompositionMoshiParser.parseLayers(com.airbnb.lottie.parser.moshi.JsonReader, com.airbnb.lottie.LottieComposition, java.util.List<com.airbnb.lottie.model.layer.Layer>, androidx.collection.LongSparseArray<com.airbnb.lottie.model.layer.Layer>):void, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:109)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-1897268188 < 0)
        	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
        	at java.base/java.nio.Buffer.position(Unknown Source)
        	at java.base/java.nio.ByteBuffer.position(Unknown Source)
        	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
        	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
        	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
        	... 6 more
        */
    private static void parseLayers(com.airbnb.lottie.parser.moshi.JsonReader r0, com.airbnb.lottie.LottieComposition r1, java.util.List<com.airbnb.lottie.model.layer.Layer> r2, androidx.collection.LongSparseArray<com.airbnb.lottie.model.layer.Layer> r3) throws java.io.IOException {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-1897268188 < 0) in method: com.airbnb.lottie.parser.LottieCompositionMoshiParser.parseLayers(com.airbnb.lottie.parser.moshi.JsonReader, com.airbnb.lottie.LottieComposition, java.util.List<com.airbnb.lottie.model.layer.Layer>, androidx.collection.LongSparseArray<com.airbnb.lottie.model.layer.Layer>):void, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.LottieCompositionMoshiParser.parseLayers(com.airbnb.lottie.parser.moshi.JsonReader, com.airbnb.lottie.LottieComposition, java.util.List, androidx.collection.LongSparseArray):void");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (1565822816 > 10664496) in method: com.airbnb.lottie.parser.LottieCompositionMoshiParser.parseMarkers(com.airbnb.lottie.parser.moshi.JsonReader, java.util.List<com.airbnb.lottie.model.Marker>):void, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:109)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition > limit: (1565822816 > 10664496)
        	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
        	at java.base/java.nio.Buffer.position(Unknown Source)
        	at java.base/java.nio.ByteBuffer.position(Unknown Source)
        	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
        	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
        	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
        	... 6 more
        */
    private static void parseMarkers(com.airbnb.lottie.parser.moshi.JsonReader r0, java.util.List<com.airbnb.lottie.model.Marker> r1) throws java.io.IOException {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (1565822816 > 10664496) in method: com.airbnb.lottie.parser.LottieCompositionMoshiParser.parseMarkers(com.airbnb.lottie.parser.moshi.JsonReader, java.util.List<com.airbnb.lottie.model.Marker>):void, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.LottieCompositionMoshiParser.parseMarkers(com.airbnb.lottie.parser.moshi.JsonReader, java.util.List):void");
    }
}
