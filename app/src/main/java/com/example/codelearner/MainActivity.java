package com.example.codelearner;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private SharedPreferences preferences;

    private TextView headerTitle;
    private TextView headerSubtitle;
    private TextView settingsTitle;
    private TextView lessonLabel;
    private TextView titleText;
    private TextView lessonText;
    private TextView languageLabel;
    private TextView sizeLabel;
    private TextView footerText;

    private Spinner languageSpinner;
    private Spinner sizeSpinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        preferences = getSharedPreferences("MySettings", MODE_PRIVATE);

        headerTitle = findViewById(R.id.headerTitle);
        headerSubtitle = findViewById(R.id.headerSubtitle);
        settingsTitle = findViewById(R.id.settingsTitle);
        lessonLabel = findViewById(R.id.lessonLabel);
        titleText = findViewById(R.id.titleText);
        lessonText = findViewById(R.id.lessonText);
        languageLabel = findViewById(R.id.languageLabel);
        sizeLabel = findViewById(R.id.sizeLabel);
        footerText = findViewById(R.id.footerText);

        languageSpinner = findViewById(R.id.languageSpinner);
        sizeSpinner = findViewById(R.id.sizeSpinner);

        String savedLanguage = preferences.getString("language", "English");
        String savedSize = preferences.getString("size", "Medium");
        boolean isArabic = savedLanguage.equals("العربية");

        int direction = isArabic
                ? View.LAYOUT_DIRECTION_RTL
                : View.LAYOUT_DIRECTION_LTR;

        findViewById(R.id.rootScroll).setLayoutDirection(direction);
        findViewById(R.id.mainLayout).setLayoutDirection(direction);

        setupSpinners(isArabic);

        languageSpinner.setSelection(isArabic ? 1 : 0);

        if (savedSize.equals("Small")) {
            sizeSpinner.setSelection(0);
        } else if (savedSize.equals("Large")) {
            sizeSpinner.setSelection(2);
        } else {
            sizeSpinner.setSelection(1);
        }

        updateText(isArabic);
        updateSize();

        languageSpinner.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {

                        String language =
                                position == 1 ? "العربية" : "English";
                        String currentLanguage =
                                preferences.getString("language", "English");

                        if (!language.equals(currentLanguage)) {
                            preferences.edit()
                                    .putString("language", language)
                                    .apply();
                            recreate();
                        }
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                });

        sizeSpinner.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {

                        String[] sizes = {"Small", "Medium", "Large"};

                        preferences.edit()
                                .putString("size", sizes[position])
                                .apply();

                        updateSize();
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                });
    }

    private void setupSpinners(boolean isArabic) {
        String[] languages = {"English", "العربية"};

        ArrayAdapter<String> languageAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                languages
        );
        languageAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );
        languageSpinner.setAdapter(languageAdapter);

        String[] sizes;

        if (isArabic) {
            sizes = new String[]{"صغير", "متوسط", "كبير"};
        } else {
            sizes = new String[]{"Small", "Medium", "Large"};
        }

        ArrayAdapter<String> sizeAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                sizes
        );
        sizeAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );
        sizeSpinner.setAdapter(sizeAdapter);
    }

    private void updateText(boolean isArabic) {
        if (isArabic) {
            headerTitle.setText("تعلّم على راحتك");
            headerSubtitle.setText("اختار الإعدادات المناسبة إلك.");
            settingsTitle.setText("خصّص تجربة التعلّم");
            lessonLabel.setText("درس اليوم");
            titleText.setText("لغات البرمجة");

            lessonText.setText(
                    "لغة البرمجة هي طريقة نعطي فيها الحاسوب تعليمات واضحة. " +
                            "يكتب المبرمج هذه التعليمات على شكل كود، ثم تساعد أدوات " +
                            "مثل المترجم أو المفسّر الحاسوب على تنفيذها. تختلف اللغات " +
                            "حسب استخدامها؛ فـJava تُستخدم في تطبيقات أندرويد وبرامج " +
                            "أخرى، وPython مناسبة للتعلّم وتحليل البيانات، أما " +
                            "JavaScript فتضيف التفاعل إلى مواقع الويب. ولكل لغة قواعد " +
                            "كتابة تُسمى syntax. اختيار اللغة يعتمد على المشروع الذي " +
                            "نريد بناءه، لكن مهارات حل المشكلات التي نتعلمها تفيدنا " +
                            "مع لغات كثيرة."
            );

            languageLabel.setText("اللغة");
            sizeLabel.setText("حجم النص");
            footerText.setText("إعداداتك محفوظة على هذا الجهاز.");
        } else {
            headerTitle.setText("Learn at your own pace");
            headerSubtitle.setText("Choose the settings that work for you.");
            settingsTitle.setText("Personalize your learning");
            lessonLabel.setText("TODAY'S LESSON");
            titleText.setText("Programming Languages");

            lessonText.setText(
                    "A programming language is a way to give clear instructions " +
                            "to a computer. Programmers write these instructions as code, " +
                            "and tools such as a compiler or interpreter help the computer " +
                            "run them. Languages have different uses: Java is used for " +
                            "Android apps and other programs, Python is useful for learning " +
                            "and data analysis, and JavaScript adds interaction to websites. " +
                            "Each language has its own writing rules, called syntax. The " +
                            "best language depends on the project, but the problem-solving " +
                            "skills we learn can help us with many languages."
            );

            languageLabel.setText("Language");
            sizeLabel.setText("Text size");
            footerText.setText("Your preferences are saved on this device.");
        }
    }

    private void updateSize() {
        int selectedSize = sizeSpinner.getSelectedItemPosition();

        if (selectedSize == 0) {
            lessonText.setTextSize(16);
        } else if (selectedSize == 2) {
            lessonText.setTextSize(24);
        } else {
            lessonText.setTextSize(20);
        }
    }
}