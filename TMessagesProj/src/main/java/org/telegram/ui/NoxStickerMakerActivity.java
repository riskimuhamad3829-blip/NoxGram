package org.telegram.ui;

import static org.telegram.messenger.AndroidUtilities.dp;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.BackDrawable;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.LayoutHelper;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

public class NoxStickerMakerActivity extends BaseFragment implements NotificationCenter.NotificationCenterDelegate {

    private static final int REQ_PICK_IMAGE = 9051;

    private ImageView previewImage;
    private TextView statusLabel;
    private EditText packNameInput;
    private EditText emojiInput;
    private TextView createButton;

    private Bitmap selectedBitmap;
    private String pendingUploadPath;
    private String pendingPackTitle;
    private String pendingEmoji;
    private boolean busy = false;

    @Override
    public boolean onFragmentCreate() {
        NotificationCenter.getInstance(currentAccount).addObserver(this, NotificationCenter.fileUploaded);
        NotificationCenter.getInstance(currentAccount).addObserver(this, NotificationCenter.fileUploadFailed);
        return super.onFragmentCreate();
    }

    @Override
    public void onFragmentDestroy() {
        NotificationCenter.getInstance(currentAccount).removeObserver(this, NotificationCenter.fileUploaded);
        NotificationCenter.getInstance(currentAccount).removeObserver(this, NotificationCenter.fileUploadFailed);
        super.onFragmentDestroy();
    }

    @Override
    public View createView(Context context) {
        actionBar.setBackButtonDrawable(new BackDrawable(false));
        actionBar.setAllowOverlayTitle(true);
        actionBar.setTitle("Nox Sticker Maker");
        actionBar.setBackgroundColor(0xFF0E0B1A);
        actionBar.setTitleColor(0xFFFFFFFF);
        actionBar.setItemsColor(0xFFFFFFFF, false);
        actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() {
            @Override
            public void onItemClick(int id) {
                if (id == -1) {
                    finishFragment();
                }
            }
        });

        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        scrollView.setBackgroundColor(0xFF0A0B0F);

        LinearLayout root = new LinearLayout(context);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(20), dp(20), dp(32));
        scrollView.addView(root, LayoutHelper.createScroll(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.TOP));

        TextView heading = new TextView(context);
        heading.setText("Buat Paket Stiker Sendiri");
        heading.setTextColor(0xFFFFFFFF);
        heading.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 20);
        heading.setTypeface(Typeface.DEFAULT_BOLD);
        root.addView(heading, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 0, 0, 0, 6));

        TextView sub = new TextView(context);
        sub.setText("Pilih gambar dari galeri, beri nama paket stiker, lalu langsung terbitkan ke server agar bisa dipakai dan dibagikan ke semua pengguna.");
        sub.setTextColor(0xFF9A9DB8);
        sub.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 13.5f);
        root.addView(sub, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 0, 0, 0, 18));

        // Preview container
        previewImage = new ImageView(context);
        previewImage.setScaleType(ImageView.ScaleType.FIT_CENTER);
        GradientDrawable previewBg = new GradientDrawable();
        previewBg.setColor(0xFF141622);
        previewBg.setCornerRadius(dp(16));
        previewBg.setStroke(dp(1), 0xFF282C45);
        previewImage.setBackground(previewBg);
        previewImage.setPadding(dp(12), dp(12), dp(12), dp(12));
        previewImage.setOnClickListener(v -> openGallery());
        root.addView(previewImage, LayoutHelper.createLinear(180, 180, Gravity.CENTER_HORIZONTAL, 0, 0, 0, 12));

        TextView pickBtn = createGradientButton(context, "Pilih Gambar dari Galeri", 0xFF252942, 0xFF1B1E33);
        pickBtn.setOnClickListener(v -> openGallery());
        root.addView(pickBtn, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, 46, 0, 0, 0, 18));

        // Pack Title Input
        root.addView(createFieldLabel(context, "Nama Paket Stiker"), LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 0, 0, 0, 6));
        packNameInput = createInputField(context, "Contoh: Stiker NoxGram");
        root.addView(packNameInput, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, 48, 0, 0, 0, 14));

        // Emoji Input
        root.addView(createFieldLabel(context, "Emoji Stiker"), LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 0, 0, 0, 6));
        emojiInput = createInputField(context, "Contoh: :) atau 1 emoji");
        emojiInput.setText("\uD83D\uDE0E");
        root.addView(emojiInput, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, 48, 0, 0, 0, 20));

        createButton = createGradientButton(context, "Buat Paket Stiker Sekarang", 0xFF7B3FE4, 0xFF4776E6);
        createButton.setOnClickListener(v -> startCreateStickerPack());
        root.addView(createButton, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, 50, 0, 0, 0, 14));

        statusLabel = new TextView(context);
        statusLabel.setText("Belum ada gambar dipilih. Ketuk tombol di atas untuk memilih gambar.");
        statusLabel.setTextColor(0xFFA7A3C8);
        statusLabel.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 13);
        statusLabel.setGravity(Gravity.CENTER);
        root.addView(statusLabel, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));

        fragmentView = scrollView;
        return fragmentView;
    }

    private TextView createFieldLabel(Context context, String text) {
        TextView tv = new TextView(context);
        tv.setText(text);
        tv.setTextColor(0xFFD0CEE6);
        tv.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 13);
        tv.setTypeface(Typeface.DEFAULT_BOLD);
        return tv;
    }

    private EditText createInputField(Context context, String hint) {
        EditText et = new EditText(context);
        et.setHint(hint);
        et.setHintTextColor(0xFF6B6F8C);
        et.setTextColor(0xFFFFFFFF);
        et.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 15);
        et.setSingleLine(true);
        et.setPadding(dp(14), dp(10), dp(14), dp(10));
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(0xFF141622);
        bg.setCornerRadius(dp(12));
        bg.setStroke(dp(1), 0xFF282C45);
        et.setBackground(bg);
        return et;
    }

    private TextView createGradientButton(Context context, String text, int startColor, int endColor) {
        TextView btn = new TextView(context);
        btn.setText(text);
        btn.setTextColor(0xFFFFFFFF);
        btn.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 15);
        btn.setTypeface(Typeface.DEFAULT_BOLD);
        btn.setGravity(Gravity.CENTER);
        GradientDrawable bg = new GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{startColor, endColor}
        );
        bg.setCornerRadius(dp(12));
        btn.setBackground(bg);
        return btn;
    }

    private void openGallery() {
        if (busy) {
            return;
        }
        try {
            Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
            intent.setType("image/*");
            startActivityForResult(Intent.createChooser(intent, "Pilih Gambar Stiker"), REQ_PICK_IMAGE);
        } catch (Exception e) {
            setStatus("Gagal membuka galeri: " + e.getMessage());
        }
    }

    @Override
    public void onActivityResultFragment(int requestCode, int resultCode, Intent data) {
        super.onActivityResultFragment(requestCode, resultCode, data);
        if (requestCode == REQ_PICK_IMAGE && resultCode == Activity.RESULT_OK && data != null && data.getData() != null) {
            Uri uri = data.getData();
            Context ctx = getParentActivity();
            if (ctx == null) {
                return;
            }
            Utilities.globalQueue.postRunnable(() -> {
                try {
                    BitmapFactory.Options bounds = new BitmapFactory.Options();
                    bounds.inJustDecodeBounds = true;
                    try (InputStream is1 = ctx.getContentResolver().openInputStream(uri)) {
                        if (is1 != null) {
                            BitmapFactory.decodeStream(is1, null, bounds);
                        }
                    }
                    int sample = 1;
                    int maxDim = Math.max(bounds.outWidth, bounds.outHeight);
                    while (maxDim / sample > 1024) {
                        sample *= 2;
                    }
                    BitmapFactory.Options opts = new BitmapFactory.Options();
                    opts.inSampleSize = sample;
                    Bitmap raw;
                    try (InputStream is2 = ctx.getContentResolver().openInputStream(uri)) {
                        raw = is2 != null ? BitmapFactory.decodeStream(is2, null, opts) : null;
                    }
                    if (raw == null) {
                        AndroidUtilities.runOnUIThread(() -> setStatus("Gambar tidak dapat dibaca."));
                        return;
                    }
                    Bitmap scaled = scaleToSticker512(raw);
                    if (scaled != raw) {
                        raw.recycle();
                    }
                    AndroidUtilities.runOnUIThread(() -> {
                        selectedBitmap = scaled;
                        if (previewImage != null) {
                            previewImage.setImageBitmap(scaled);
                        }
                        setStatus("Gambar siap (" + scaled.getWidth() + "x" + scaled.getHeight() + " px). Isi nama paket lalu tekan Buat.");
                    });
                } catch (Throwable e) {
                    AndroidUtilities.runOnUIThread(() -> setStatus("Gagal memuat gambar: " + e.getMessage()));
                }
            });
        }
    }

    private static Bitmap scaleToSticker512(Bitmap src) {
        int w = src.getWidth();
        int h = src.getHeight();
        if (w <= 0 || h <= 0) {
            return src;
        }
        int targetW;
        int targetH;
        if (w >= h) {
            targetW = 512;
            targetH = Math.max(1, Math.round(512f * h / w));
        } else {
            targetH = 512;
            targetW = Math.max(1, Math.round(512f * w / h));
        }
        return Bitmap.createScaledBitmap(src, targetW, targetH, true);
    }

    private void startCreateStickerPack() {
        if (busy) {
            return;
        }
        if (selectedBitmap == null) {
            setStatus("Pilih gambar terlebih dahulu.");
            return;
        }
        String title = packNameInput != null ? packNameInput.getText().toString().trim() : "";
        if (TextUtils.isEmpty(title)) {
            setStatus("Nama paket stiker tidak boleh kosong.");
            return;
        }
        String emoji = emojiInput != null ? emojiInput.getText().toString().trim() : "";
        if (TextUtils.isEmpty(emoji)) {
            emoji = "\uD83D\uDE0E";
        }
        Context ctx = getParentActivity();
        if (ctx == null) {
            return;
        }

        busy = true;
        pendingPackTitle = title;
        pendingEmoji = emoji;
        setStatus("Mengonversi gambar ke WebP 512px dan mengunggah...");

        final Bitmap bmp = selectedBitmap;
        Utilities.globalQueue.postRunnable(() -> {
            try {
                File outFile = new File(ctx.getCacheDir(), "nox_sticker_" + System.currentTimeMillis() + ".webp");
                try (FileOutputStream fos = new FileOutputStream(outFile)) {
                    bmp.compress(Bitmap.CompressFormat.WEBP, 90, fos);
                }
                pendingUploadPath = outFile.getAbsolutePath();
                AndroidUtilities.runOnUIThread(() -> FileLoader.getInstance(currentAccount)
                        .uploadFile(pendingUploadPath, false, true, ConnectionsManager.FileTypeFile));
            } catch (Exception e) {
                AndroidUtilities.runOnUIThread(() -> {
                    busy = false;
                    setStatus("Gagal menyimpan file stiker: " + e.getMessage());
                });
            }
        });
    }

    @Override
    public void didReceivedNotification(int id, int account, Object... args) {
        if (pendingUploadPath == null || args == null || args.length == 0) {
            return;
        }
        String location = args[0] instanceof String ? (String) args[0] : null;
        if (!pendingUploadPath.equals(location)) {
            return;
        }
        if (id == NotificationCenter.fileUploaded && args.length >= 2 && args[1] instanceof TLRPC.InputFile) {
            TLRPC.InputFile inputFile = (TLRPC.InputFile) args[1];
            pendingUploadPath = null;
            uploadStickerDocument(inputFile);
        } else if (id == NotificationCenter.fileUploadFailed) {
            pendingUploadPath = null;
            busy = false;
            setStatus("Upload gagal. Pastikan koneksi internet stabil dan coba lagi.");
        }
    }

    private void uploadStickerDocument(TLRPC.InputFile inputFile) {
        setStatus("Mendaftarkan stiker ke server...");
        TLRPC.TL_messages_uploadMedia req = new TLRPC.TL_messages_uploadMedia();
        req.peer = new TLRPC.TL_inputPeerSelf();
        TLRPC.TL_inputMediaUploadedDocument media = new TLRPC.TL_inputMediaUploadedDocument();
        media.file = inputFile;
        media.mime_type = "image/webp";
        TLRPC.TL_documentAttributeSticker attr = new TLRPC.TL_documentAttributeSticker();
        attr.alt = pendingEmoji;
        attr.stickerset = new TLRPC.TL_inputStickerSetEmpty();
        media.attributes.add(attr);
        req.media = media;

        ConnectionsManager.getInstance(currentAccount).sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
            if (response instanceof TLRPC.TL_messageMediaDocument) {
                TLRPC.TL_messageMediaDocument docMedia = (TLRPC.TL_messageMediaDocument) response;
                createStickerSet(docMedia.document);
            } else {
                busy = false;
                setStatus("Gagal upload media: " + (error != null ? error.text : "unknown error"));
            }
        }), ConnectionsManager.RequestFlagFailOnServerErrors);
    }

    private void createStickerSet(TLRPC.Document document) {
        setStatus("Membuat paket stiker \"" + pendingPackTitle + "\"...");
        TLRPC.TL_stickers_createStickerSet req = new TLRPC.TL_stickers_createStickerSet();
        req.user_id = new TLRPC.TL_inputUserSelf();
        req.title = pendingPackTitle;
        req.short_name = "";
        req.stickers.add(MediaDataController.getInputStickerSetItem(document, pendingEmoji));

        ConnectionsManager.getInstance(currentAccount).sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
            busy = false;
            if (response instanceof TLRPC.TL_messages_stickerSet) {
                TLRPC.TL_messages_stickerSet set = (TLRPC.TL_messages_stickerSet) response;
                MediaDataController.getInstance(currentAccount).putStickerSet(set);
                MediaDataController.getInstance(currentAccount).toggleStickerSet(null, response, 2, null, false, false);
                String shortLink = (set.set != null && !TextUtils.isEmpty(set.set.short_name))
                        ? "https://t.me/addstickers/" + set.set.short_name
                        : "";
                setStatus("Berhasil! Paket \"" + pendingPackTitle + "\" sudah ditambahkan ke daftar stiker."
                        + (shortLink.isEmpty() ? "" : "\nLink: " + shortLink));
                if (getParentActivity() != null) {
                    Toast.makeText(getParentActivity(), "Paket stiker berhasil dibuat!", Toast.LENGTH_LONG).show();
                }
            } else {
                setStatus("Gagal membuat paket: " + (error != null ? error.text : "unknown error"));
            }
        }));
    }

    private void setStatus(String text) {
        if (statusLabel != null) {
            statusLabel.setText(text);
        }
    }
}
