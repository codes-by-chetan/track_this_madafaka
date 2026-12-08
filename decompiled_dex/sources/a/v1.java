package a;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ListAdapter;

/* compiled from: r8-map-id-0b6e002f8ccc1d874fab9e2dcd4b38c9f4b73a0b74d10db2d054ded0a15c9805 */
/* loaded from: C:\Users\cheta\Downloads\track this madafaka\classes.dex */
public final class v1 {

    /* renamed from: a, reason: collision with root package name */
    public final ContextThemeWrapper f351a;
    public final LayoutInflater b;
    public Drawable c;
    public CharSequence d;
    public View e;
    public sg f;
    public ListAdapter g;
    public DialogInterface.OnClickListener h;
    public boolean i;
    public int j;

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-1486184810 < 0) in method: a.v1.<init>(android.view.ContextThemeWrapper):void, file: C:\Users\cheta\Downloads\track this madafaka\classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-1486184810 < 0)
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
    public v1(android.view.ContextThemeWrapper r1) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-1486184810 < 0) in method: a.v1.<init>(android.view.ContextThemeWrapper):void, file: C:\Users\cheta\Downloads\track this madafaka\classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: a.v1.<init>(android.view.ContextThemeWrapper):void");
    }
}
