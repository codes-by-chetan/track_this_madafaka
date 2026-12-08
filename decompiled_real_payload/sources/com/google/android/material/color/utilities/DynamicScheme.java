package com.google.android.material.color.utilities;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.nodes.MethodNode.getBasicBlocks()" is null
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.processMth(ProcessKotlinInternals.java:93)
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.visit(ProcessKotlinInternals.java:84)
    */
/* loaded from: classes.dex */
public class DynamicScheme {
    public final double contrastLevel;
    public final TonalPalette errorPalette;
    public final boolean isDark;
    public final TonalPalette neutralPalette;
    public final TonalPalette neutralVariantPalette;
    public final TonalPalette primaryPalette;
    public final TonalPalette secondaryPalette;
    public final int sourceColorArgb;
    public final Hct sourceColorHct;
    public final TonalPalette tertiaryPalette;
    public final Variant variant;

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-1574897377 < 0) in method: com.google.android.material.color.utilities.DynamicScheme.<init>(com.google.android.material.color.utilities.Hct, com.google.android.material.color.utilities.Variant, boolean, double, com.google.android.material.color.utilities.TonalPalette, com.google.android.material.color.utilities.TonalPalette, com.google.android.material.color.utilities.TonalPalette, com.google.android.material.color.utilities.TonalPalette, com.google.android.material.color.utilities.TonalPalette):void, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-1574897377 < 0)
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
    public DynamicScheme(com.google.android.material.color.utilities.Hct r1, com.google.android.material.color.utilities.Variant r2, boolean r3, double r4, com.google.android.material.color.utilities.TonalPalette r6, com.google.android.material.color.utilities.TonalPalette r7, com.google.android.material.color.utilities.TonalPalette r8, com.google.android.material.color.utilities.TonalPalette r9, com.google.android.material.color.utilities.TonalPalette r10) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-1574897377 < 0) in method: com.google.android.material.color.utilities.DynamicScheme.<init>(com.google.android.material.color.utilities.Hct, com.google.android.material.color.utilities.Variant, boolean, double, com.google.android.material.color.utilities.TonalPalette, com.google.android.material.color.utilities.TonalPalette, com.google.android.material.color.utilities.TonalPalette, com.google.android.material.color.utilities.TonalPalette, com.google.android.material.color.utilities.TonalPalette):void, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.utilities.DynamicScheme.<init>(com.google.android.material.color.utilities.Hct, com.google.android.material.color.utilities.Variant, boolean, double, com.google.android.material.color.utilities.TonalPalette, com.google.android.material.color.utilities.TonalPalette, com.google.android.material.color.utilities.TonalPalette, com.google.android.material.color.utilities.TonalPalette, com.google.android.material.color.utilities.TonalPalette):void");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (1423805146 > 10664496) in method: com.google.android.material.color.utilities.DynamicScheme.getRotatedHue(com.google.android.material.color.utilities.Hct, double[], double[]):double, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition > limit: (1423805146 > 10664496)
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
    public static double getRotatedHue(com.google.android.material.color.utilities.Hct r0, double[] r1, double[] r2) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (1423805146 > 10664496) in method: com.google.android.material.color.utilities.DynamicScheme.getRotatedHue(com.google.android.material.color.utilities.Hct, double[], double[]):double, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.utilities.DynamicScheme.getRotatedHue(com.google.android.material.color.utilities.Hct, double[], double[]):double");
    }
}
