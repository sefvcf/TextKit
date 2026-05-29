
package com.droid.textkit;

import android.app.Activity;
import android.os.Bundle;
import android.text.ClipboardManager;
import android.widget.*;
import android.view.*;
import java.security.MessageDigest;
import android.util.Base64;

public class MainActivity extends Activity {
    private EditText input, output;
    private Spinner action;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        setTitle("TextKit");
        LinearLayout ll = new LinearLayout(this);
        ll.setOrientation(LinearLayout.VERTICAL);
        ll.setPadding(20,20,20,20);
        ll.setBackgroundColor(0xFF0D1117);

        TextView title = new TextView(this);
        title.setText("📝 TextKit\n");
        title.setTextSize(20); title.setTextColor(0xFFE6EDF3);
        ll.addView(title);

        action = new Spinner(this);
        ArrayAdapter<String> ad = new ArrayAdapter<>(this,
            android.R.layout.simple_spinner_item,
            new String[]{"Base64编码","Base64解码","MD5哈希","SHA256哈希","大写","小写","反转","字符计数"});
        ad.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        action.setAdapter(ad);
        ll.addView(action);

        input = new EditText(this);
        input.setHint("输入文本...");
        input.setBackgroundColor(0xFF21262D);
        input.setTextColor(0xFFE6EDF3);
        input.setHintTextColor(0xFF484F58);
        input.setMinLines(3);
        ll.addView(input);

        LinearLayout btnRow = new LinearLayout(this);
        btnRow.setOrientation(LinearLayout.HORIZONTAL);

        Button runBtn = new Button(this);
        runBtn.setText("执行");
        runBtn.setBackgroundColor(0xFF58A6FF);
        runBtn.setTextColor(0xFFFFFFFF);
        btnRow.addView(runBtn);

        Button copyBtn = new Button(this);
        copyBtn.setText("复制");
        btnRow.addView(copyBtn);

        ll.addView(btnRow);

        output = new EditText(this);
        output.setBackgroundColor(0xFF161B22);
        output.setTextColor(0xFFE6EDF3);
        output.setMinLines(5);
        output.setKeyListener(null);
        ll.addView(output);

        setContentView(ll);

        runBtn.setOnClickListener(v -> process());
        copyBtn.setOnClickListener(v -> {
            ClipboardManager cm = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
            cm.setText(output.getText());
            Toast.makeText(this, "已复制", Toast.LENGTH_SHORT).show();
        });
    }

    private void process() {
        String text = input.getText().toString();
        if (text.isEmpty()) return;
        try {
            switch (action.getSelectedItemPosition()) {
                case 0: output.setText(Base64.encodeToString(text.getBytes(), Base64.DEFAULT)); break;
                case 1: output.setText(new String(Base64.decode(text, Base64.DEFAULT))); break;
                case 2: output.setText(md5(text)); break;
                case 3: output.setText(sha256(text)); break;
                case 4: output.setText(text.toUpperCase()); break;
                case 5: output.setText(text.toLowerCase()); break;
                case 6: output.setText(new StringBuilder(text).reverse().toString()); break;
                case 7: output.setText("字符数: " + text.length() + "\n单词数: " + text.split("\\s+").length); break;
            }
        } catch (Exception e) {
            output.setText("错误: " + e.getMessage());
        }
    }

    private String md5(String s) throws Exception {
        byte[] h = MessageDigest.getInstance("MD5").digest(s.getBytes());
        StringBuilder sb = new StringBuilder();
        for (byte b : h) sb.append(String.format("%02x", b));
        return sb.toString();
    }

    private String sha256(String s) throws Exception {
        byte[] h = MessageDigest.getInstance("SHA-256").digest(s.getBytes());
        StringBuilder sb = new StringBuilder();
        for (byte b : h) sb.append(String.format("%02x", b));
        return sb.toString();
    }
}
