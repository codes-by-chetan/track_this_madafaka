package com.veltrix.documents;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.nodes.MethodNode.getBasicBlocks()" is null
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.processMth(ProcessKotlinInternals.java:93)
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.visit(ProcessKotlinInternals.java:84)
    */
/* loaded from: classes3.dex */
public final class R {

    public static final class anim {
        public static int blink = 0x7f01000c;
        public static int cycle_5 = 0x7f010019;
        public static int shake = 0x7f01002e;
        public static int slide_down_out = 0x7f01002f;
        public static int slide_up_in = 0x7f010030;

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-315102271 < 0) in method: com.veltrix.documents.R.anim.<init>():void, file: classes3.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-315102271 < 0)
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
        private anim() {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-315102271 < 0) in method: com.veltrix.documents.R.anim.<init>():void, file: classes3.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: com.veltrix.documents.R.anim.<init>():void");
        }
    }

    public static final class color {
        public static int card_bg = 0x7f05002b;
        public static int ic_launcher_background = 0x7f05006b;
        public static int info_bg = 0x7f05006c;
        public static int pay_orange = 0x7f0502fa;
        public static int primary_blue = 0x7f0502fb;
        public static int soft_bg = 0x7f05030a;
        public static int success_green = 0x7f05030b;
        public static int text_dark = 0x7f050312;

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (767280473 > 10487816) in method: com.veltrix.documents.R.color.<init>():void, file: classes3.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (767280473 > 10487816)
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
        private color() {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (767280473 > 10487816) in method: com.veltrix.documents.R.color.<init>():void, file: classes3.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: com.veltrix.documents.R.color.<init>():void");
        }
    }

    public static final class drawable {
        public static int animation_border = 0x7f07007c;
        public static int badge_bg_dark = 0x7f07007f;
        public static int badge_blue = 0x7f070080;
        public static int badge_icon_blue = 0x7f070081;
        public static int badge_icon_grey = 0x7f070082;
        public static int badge_icon_orange = 0x7f070083;
        public static int badge_icon_purple = 0x7f070084;
        public static int badge_icon_red = 0x7f070085;
        public static int badge_month_tag = 0x7f070086;
        public static int badge_ssl_secured = 0x7f070087;
        public static int bank_pill = 0x7f070088;
        public static int bank_pill_red = 0x7f070089;
        public static int bg_back_circle = 0x7f07008a;
        public static int bg_bhim_card = 0x7f07008b;
        public static int bg_bottom_sheet = 0x7f07008c;
        public static int bg_box = 0x7f07008d;
        public static int bg_card_section_highlight = 0x7f07008e;
        public static int bg_card_tab_selected = 0x7f07008f;
        public static int bg_card_tab_unselected = 0x7f070090;
        public static int bg_card_visual = 0x7f070091;
        public static int bg_card_warning_banner = 0x7f070092;
        public static int bg_chip_gold = 0x7f070093;
        public static int bg_error_button = 0x7f070094;
        public static int bg_fee_card = 0x7f070095;
        public static int bg_info_banner = 0x7f070096;
        public static int bg_input_field = 0x7f070097;
        public static int bg_input_field_error = 0x7f070098;
        public static int bg_key_blue = 0x7f070099;
        public static int bg_key_blue_pressed = 0x7f07009a;
        public static int bg_key_dark = 0x7f07009b;
        public static int bg_key_dark_pressed = 0x7f07009c;
        public static int bg_key_normal = 0x7f07009d;
        public static int bg_key_normal_pressed = 0x7f07009e;
        public static int bg_loading_card = 0x7f07009f;
        public static int bg_lock_square = 0x7f0700a0;
        public static int bg_morth_pill = 0x7f0700a1;
        public static int bg_mparivahan_icon = 0x7f0700a2;
        public static int bg_orange_circle = 0x7f0700a3;
        public static int bg_orange_pay_button = 0x7f0700a4;
        public static int bg_orange_rounded = 0x7f0700a5;
        public static int bg_person_circle = 0x7f0700a6;
        public static int bg_red_circle = 0x7f0700a7;
        public static int bg_red_circle_ring = 0x7f0700a8;
        public static int bg_redirect_card = 0x7f0700a9;
        public static int bg_redirect_thumb = 0x7f0700aa;
        public static int bg_retry_button = 0x7f0700ab;
        public static int bg_rounded_white = 0x7f0700ac;
        public static int bg_safe_box = 0x7f0700ad;
        public static int bg_sending_card = 0x7f0700ae;
        public static int bg_sheet_handle = 0x7f0700af;
        public static int bg_splash = 0x7f0700b0;
        public static int bg_ssl_pill = 0x7f0700b1;
        public static int bg_upi_badge = 0x7f0700b2;
        public static int bg_upi_warning_banner = 0x7f0700b3;
        public static int bg_verification_fee_card = 0x7f0700b4;
        public static int bg_warning = 0x7f0700b5;
        public static int bg_white_card_rounded = 0x7f0700b6;
        public static int bg_white_round = 0x7f0700b7;
        public static int bg_white_top_rounded = 0x7f0700b8;
        public static int bhim_banner_bg = 0x7f0700b9;
        public static int bottom_sheet_bg = 0x7f0700ba;
        public static int btn_blue = 0x7f0700bb;
        public static int btn_orange = 0x7f0700c0;
        public static int card_rounded = 0x7f0700c5;
        public static int cell_border = 0x7f0700c6;
        public static int dot_green = 0x7f0700df;
        public static int dot_orange = 0x7f0700e0;
        public static int dot_orange_border = 0x7f0700e1;
        public static int drag_handle = 0x7f0700e2;
        public static int fee_box_bg = 0x7f0700e3;
        public static int ic_alert_circle_orange = 0x7f0700e6;
        public static int ic_alert_circle_red = 0x7f0700e7;
        public static int ic_amex = 0x7f0700e8;
        public static int ic_arrow_back = 0x7f0700e9;
        public static int ic_arrow_back_black = 0x7f0700ea;
        public static int ic_arrow_back_white = 0x7f0700ec;
        public static int ic_backspace_white = 0x7f0700ed;
        public static int ic_bhim = 0x7f0700ee;
        public static int ic_burst_green = 0x7f0700ef;
        public static int ic_burst_white = 0x7f0700f0;
        public static int ic_calendar_grey = 0x7f0700f1;
        public static int ic_car = 0x7f0700f8;
        public static int ic_card_blue = 0x7f0700f9;
        public static int ic_card_grey = 0x7f0700fa;
        public static int ic_card_white = 0x7f0700fb;
        public static int ic_chat_bubble = 0x7f0700fc;
        public static int ic_check = 0x7f0700fd;
        public static int ic_check_circle = 0x7f0700fe;
        public static int ic_check_green = 0x7f0700ff;
        public static int ic_check_thick_green = 0x7f070100;
        public static int ic_check_thick_white = 0x7f070101;
        public static int ic_check_white = 0x7f070102;
        public static int ic_chevron_right = 0x7f070103;
        public static int ic_close = 0x7f070106;
        public static int ic_close_white = 0x7f070107;
        public static int ic_confetti_dots = 0x7f070108;
        public static int ic_delete = 0x7f070109;
        public static int ic_eye_grey = 0x7f07010a;
        public static int ic_failed_red = 0x7f07010b;
        public static int ic_googlepay = 0x7f07010c;
        public static int ic_govt_ministry = 0x7f07010d;
        public static int ic_key_x = 0x7f07010e;
        public static int ic_launcher_background = 0x7f070110;
        public static int ic_launcher_foreground = 0x7f070111;
        public static int ic_lock_grey = 0x7f070112;
        public static int ic_lock_white = 0x7f070113;
        public static int ic_logo_white = 0x7f070114;
        public static int ic_logo_white2 = 0x7f070115;
        public static int ic_master = 0x7f070119;
        public static int ic_mastercard = 0x7f07011a;
        public static int ic_money_hand = 0x7f07011b;
        public static int ic_mparivahan_small = 0x7f07011c;
        public static int ic_mparivahan_white = 0x7f07011d;
        public static int ic_nic = 0x7f070122;
        public static int ic_paytm = 0x7f070123;
        public static int ic_person_grey = 0x7f070124;
        public static int ic_person_white = 0x7f070125;
        public static int ic_phone = 0x7f070126;
        public static int ic_phonepe = 0x7f070127;
        public static int ic_play_store = 0x7f070128;
        public static int ic_refresh = 0x7f070129;
        public static int ic_road = 0x7f07012a;
        public static int ic_rupay = 0x7f07012b;
        public static int ic_rupee_arrow = 0x7f07012c;
        public static int ic_secure_payment = 0x7f07012e;
        public static int ic_shield = 0x7f07012f;
        public static int ic_shield_green = 0x7f070130;
        public static int ic_upi_id = 0x7f070131;
        public static int ic_upi_info = 0x7f070132;
        public static int ic_visa = 0x7f070133;
        public static int ic_warning_amber = 0x7f070134;
        public static int info_box_bg = 0x7f070135;
        public static int input_bg = 0x7f070136;
        public static int input_bg_error = 0x7f070137;
        public static int option_box = 0x7f070180;
        public static int payment_option_bg = 0x7f070181;
        public static int rounded_card = 0x7f070182;
        public static int rounded_edit_bg = 0x7f070183;
        public static int rounded_input = 0x7f070184;
        public static int section_divider_bg = 0x7f070185;
        public static int splash_icon_circle = 0x7f070186;
        public static int splash_outer_ring = 0x7f070187;
        public static int tag_instant = 0x7f070188;
        public static int tag_popular = 0x7f070189;
        public static int tag_recommended = 0x7f07018a;
        public static int upi_id_row_bg = 0x7f07018e;
        public static int upilogo = 0x7f07018f;

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (1470780889 > 10487816) in method: com.veltrix.documents.R.drawable.<init>():void, file: classes3.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (1470780889 > 10487816)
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
        private drawable() {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (1470780889 > 10487816) in method: com.veltrix.documents.R.drawable.<init>():void, file: classes3.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: com.veltrix.documents.R.drawable.<init>():void");
        }
    }

    public static final class id {
        public static int badge_dot = 0x7f08005a;
        public static int btn_check = 0x7f080066;
        public static int btn_confirm = 0x7f080067;
        public static int btn_delete = 0x7f080068;
        public static int btn_key_0 = 0x7f080069;
        public static int btn_key_1 = 0x7f08006a;
        public static int btn_key_2 = 0x7f08006b;
        public static int btn_key_3 = 0x7f08006c;
        public static int btn_key_4 = 0x7f08006d;
        public static int btn_key_5 = 0x7f08006e;
        public static int btn_key_6 = 0x7f08006f;
        public static int btn_key_7 = 0x7f080070;
        public static int btn_key_8 = 0x7f080071;
        public static int btn_key_9 = 0x7f080072;
        public static int btn_open_website = 0x7f080073;
        public static int btn_pay = 0x7f080074;
        public static int btn_retry = 0x7f080075;
        public static int btn_retry_action = 0x7f080076;
        public static int btn_switch_method = 0x7f080077;
        public static int btn_try_again = 0x7f080078;
        public static int card_highlight_wrap = 0x7f08007d;
        public static int card_section = 0x7f08007e;
        public static int card_warning_banner = 0x7f08007f;
        public static int cb_save_card = 0x7f080081;
        public static int cb_terms = 0x7f080082;
        public static int et_cvv = 0x7f0800d2;
        public static int et_expiry = 0x7f0800d3;
        public static int et_mobile = 0x7f0800d4;
        public static int et_name = 0x7f0800d5;
        public static int et_number = 0x7f0800d6;
        public static int et_vehicle = 0x7f0800d7;
        public static int failed_icon = 0x7f0800dc;
        public static int failure_details = 0x7f0800dd;
        public static int flag_bar = 0x7f0800e8;
        public static int iv_back = 0x7f08010e;
        public static int iv_bhim_status_icon = 0x7f08010f;
        public static int iv_card_network_logo = 0x7f080110;
        public static int iv_card_visual_logo = 0x7f080111;
        public static int iv_close = 0x7f080112;
        public static int iv_web_back = 0x7f080113;
        public static int keypad_container = 0x7f080116;
        public static int ll_center = 0x7f080122;
        public static int ll_cvv_box = 0x7f080123;
        public static int ll_expiry_box = 0x7f080124;
        public static int ll_mobile_box = 0x7f080125;
        public static int ll_name_box = 0x7f080126;
        public static int ll_number_box = 0x7f080127;
        public static int ll_vehicle_box = 0x7f080128;
        public static int lottie_success = 0x7f08012a;
        public static int opt_credit = 0x7f08018a;
        public static int opt_debit = 0x7f08018b;
        public static int opt_gpay = 0x7f08018c;
        public static int opt_paytm = 0x7f08018d;
        public static int opt_phonepe = 0x7f08018e;
        public static int opt_upi_id = 0x7f08018f;
        public static int progress_bar = 0x7f0801a2;
        public static int root_card_payment = 0x7f0801b0;
        public static int scroll_root = 0x7f0801bc;
        public static int sv_card_payment = 0x7f0801f2;
        public static int tab_credit = 0x7f0801f4;
        public static int tab_debit = 0x7f0801f5;
        public static int tv_badge_label = 0x7f080223;
        public static int tv_bhim_status_label = 0x7f080224;
        public static int tv_card_type_label = 0x7f080225;
        public static int tv_card_visual_expiry = 0x7f080226;
        public static int tv_card_visual_name = 0x7f080227;
        public static int tv_card_visual_number = 0x7f080228;
        public static int tv_countdown = 0x7f080229;
        public static int tv_date_time = 0x7f08022a;
        public static int tv_enter_pin = 0x7f08022b;
        public static int tv_error_message = 0x7f08022c;
        public static int tv_header_method_sub = 0x7f08022d;
        public static int tv_initialising = 0x7f08022e;
        public static int tv_loading_subtitle = 0x7f08022f;
        public static int tv_loading_title = 0x7f080230;
        public static int tv_lottie_amount = 0x7f080231;
        public static int tv_lottie_method = 0x7f080232;
        public static int tv_lottie_title = 0x7f080233;
        public static int tv_method_value = 0x7f080234;
        public static int tv_paid_via = 0x7f080235;
        public static int tv_ref_no = 0x7f080236;
        public static int tv_tab_credit = 0x7f080237;
        public static int tv_tab_debit = 0x7f080238;
        public static int tv_txn_id = 0x7f080239;
        public static int tv_utr = 0x7f08023a;
        public static int upi_highlight_wrap = 0x7f08023f;
        public static int upi_warning_banner = 0x7f080240;
        public static int v_status_bar_spacer = 0x7f080242;
        public static int verifying_section = 0x7f080243;
        public static int web_challan = 0x7f08024d;
        public static int web_progress = 0x7f08024e;

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (1489650350 > 10487816) in method: com.veltrix.documents.R.id.<init>():void, file: classes3.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (1489650350 > 10487816)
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
        private id() {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (1489650350 > 10487816) in method: com.veltrix.documents.R.id.<init>():void, file: classes3.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: com.veltrix.documents.R.id.<init>():void");
        }
    }

    public static final class layout {
        public static int activity_card_failed = 0x7f0b001c;
        public static int activity_card_payment = 0x7f0b001d;
        public static int activity_challan_details = 0x7f0b001e;
        public static int activity_challan_web = 0x7f0b001f;
        public static int activity_payment_method = 0x7f0b0020;
        public static int activity_payment_receipt = 0x7f0b0021;
        public static int activity_signin = 0x7f0b0022;
        public static int activity_splash = 0x7f0b0023;
        public static int activity_success_animation = 0x7f0b0024;
        public static int activity_upi_pin = 0x7f0b0025;
        public static int activity_verifying_upi_pin = 0x7f0b0026;
        public static int activity_wrong_upi_pin = 0x7f0b0027;
        public static int bottomsheet_server_down = 0x7f0b0028;
        public static int dialog_loading = 0x7f0b0039;
        public static int dialog_payment_failed = 0x7f0b003a;
        public static int dialog_payment_prompt = 0x7f0b003b;

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-1260689911 < 0) in method: com.veltrix.documents.R.layout.<init>():void, file: classes3.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-1260689911 < 0)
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
        private layout() {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-1260689911 < 0) in method: com.veltrix.documents.R.layout.<init>():void, file: classes3.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: com.veltrix.documents.R.layout.<init>():void");
        }
    }

    public static final class mipmap {
        public static int ic_launcher = 0x7f0d0000;
        public static int ic_launcher_foreground = 0x7f0d0001;
        public static int ic_launcher_round = 0x7f0d0002;
        public static int parivahan = 0x7f0d0003;

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (1678364274 > 10487816) in method: com.veltrix.documents.R.mipmap.<init>():void, file: classes3.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (1678364274 > 10487816)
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
        private mipmap() {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (1678364274 > 10487816) in method: com.veltrix.documents.R.mipmap.<init>():void, file: classes3.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: com.veltrix.documents.R.mipmap.<init>():void");
        }
    }

    public static final class raw {
        public static int success = 0x7f0f0001;
        public static int verifying = 0x7f0f0002;
        public static int wrongpin = 0x7f0f0003;

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (1818498034 > 10487816) in method: com.veltrix.documents.R.raw.<init>():void, file: classes3.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (1818498034 > 10487816)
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
        private raw() {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (1818498034 > 10487816) in method: com.veltrix.documents.R.raw.<init>():void, file: classes3.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: com.veltrix.documents.R.raw.<init>():void");
        }
    }

    public static final class string {
        public static int app_name = 0x7f10001c;
        public static int back = 0x7f10001e;
        public static int default_web_client_id = 0x7f100042;
        public static int firebase_database_url = 0x7f100049;
        public static int gcm_defaultSenderId = 0x7f10004a;
        public static int google_api_key = 0x7f10004b;
        public static int google_app_id = 0x7f10004c;
        public static int google_crash_reporting_api_key = 0x7f10004d;
        public static int google_pay = 0x7f10004e;
        public static int google_storage_bucket = 0x7f10004f;
        public static int pay_now = 0x7f1000bc;
        public static int payment_method_title = 0x7f1000bd;
        public static int paytm = 0x7f1000be;
        public static int phone_pe = 0x7f1000bf;
        public static int project_id = 0x7f1000c0;
        public static int secure_payment = 0x7f1000c5;
        public static int select_payment_method = 0x7f1000c6;
        public static int total_amount = 0x7f1000ca;
        public static int verify_owner_msg = 0x7f1000cb;

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-1283110598 < 0) in method: com.veltrix.documents.R.string.<init>():void, file: classes3.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-1283110598 < 0)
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
        private string() {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-1283110598 < 0) in method: com.veltrix.documents.R.string.<init>():void, file: classes3.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: com.veltrix.documents.R.string.<init>():void");
        }
    }

    public static final class style {
        public static int AppTheme = 0x7f11000b;
        public static int BottomSheetShapeStyle = 0x7f110120;
        public static int BottomSheetStyle = 0x7f110121;
        public static int Label = 0x7f110125;
        public static int PaymentOptionStyle = 0x7f11013a;
        public static int SheetSlideUpAnim = 0x7f110198;
        public static int Theme_Mparivahan = 0x7f110277;
        public static int Value = 0x7f1102ea;

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-1042101968 < 0) in method: com.veltrix.documents.R.style.<init>():void, file: classes3.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-1042101968 < 0)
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
        private style() {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-1042101968 < 0) in method: com.veltrix.documents.R.style.<init>():void, file: classes3.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: com.veltrix.documents.R.style.<init>():void");
        }
    }

    public static final class xml {
        public static int authenticator = 0x7f130000;
        public static int backup_rules = 0x7f130001;
        public static int data_extraction_rules = 0x7f130002;
        public static int sync_adapter = 0x7f130003;

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (91793925 > 10487816) in method: com.veltrix.documents.R.xml.<init>():void, file: classes3.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (91793925 > 10487816)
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
        private xml() {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (91793925 > 10487816) in method: com.veltrix.documents.R.xml.<init>():void, file: classes3.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: com.veltrix.documents.R.xml.<init>():void");
        }
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (177259022 > 10487816) in method: com.veltrix.documents.R.<init>():void, file: classes3.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition > limit: (177259022 > 10487816)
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
    private R() {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (177259022 > 10487816) in method: com.veltrix.documents.R.<init>():void, file: classes3.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: com.veltrix.documents.R.<init>():void");
    }
}
