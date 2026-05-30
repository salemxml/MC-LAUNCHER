# 🎮 MC-Launcher

مُشغّل ماينكرافت احترافي مكتوب بـ Java و JavaFX

## ✨ المميزات الرئيسية

- 🎮 **تشغيل متعدد الإصدارات** - شغّل أي إصدار من Minecraft
- 👤 **إدارة الحسابات** - حفظ وإدارة حسابات متعددة
- 📦 **إدارة Mods** - تثبيت وتعطيل المودات بسهولة
- ⚙️ **إعدادات متقدمة** - تحكم كامل برام الذاكرة والإعدادات
- 🌐 **واجهة رسومية حديثة** - تصميم احترافي وسهل الاستخدام

## 🚀 البدء السريع

### المتطلبات
- Java 17 أو أحدث
- Gradle 8.0+

### التثبيت والتشغيل

```bash
# نسخ المشروع
git clone https://github.com/salemxml/MC-Launcher.git
cd MC-Launcher

# بناء المشروع
./gradlew build

# تشغيل التطبيق
./gradlew run
```

## 📁 هيكل المشروع

```
MC-Launcher/
├── src/
│   └── main/
│       ├── java/com/salemxml/mclauncher/
│       │   ├── Main.java                 # نقطة البداية
│       │   ├── ui/
│       │   │   └── MainWindow.java       # الواجهة الرسومية
│       │   └── managers/
│       │       ├── GameManager.java      # إدارة تشغيل اللعبة
│       │       ├── AccountManager.java   # إدارة الحسابات
│       │       └── ModManager.java       # إدارة الـ Mods
│       └── resources/
│           └── logback.xml               # إعدادات السجلات
├── build.gradle                          # إعدادات Gradle
└── README.md
```

## 🛠️ الإعدادات المتقدمة

### تخصيص الذاكرة
استخدم الـ Slider في الإعدادات لتحديد كمية الذاكرة (RAM) للعبة

### تثبيت الـ Mods
1. اذهب إلى مجلد الـ Mods: `~/.mclauncher/mods`
2. انسخ ملفات الـ Mods (.jar) للمجلد
3. فعّل أو عطّل المودات من الواجهة

## 🔐 ا��أمان

- جميع بيانات الحسابات مشفرة محليًا
- لا يتم إرسال أي بيانات إلى خوادم خارجية بدون إذن

## 📝 سجل الإصدارات

### الإصدار 1.0.0
- إطلاق الإصدار الأول
- واجهة رسومية كاملة
- إدارة الحسابات والإصدارات
- إدارة الـ Mods الأساسية

## 🤝 المساهمة

نرحب بمساهماتكم! يرجى اتباع هذه الخطوات:

1. Fork المشروع
2. إنشاء فرع للميزة (`git checkout -b feature/AmazingFeature`)
3. Commit التغييرات (`git commit -m 'Add some AmazingFeature'`)
4. Push للفرع (`git push origin feature/AmazingFeature`)
5. فتح Pull Request

## 📄 الترخيص

هذا المشروع مرخص تحت رخصة MIT - انظر ملف [LICENSE](LICENSE) للتفاصيل

## 👨‍💻 المطور

**Salem XML** - [@salemxml](https://github.com/salemxml)

## 💬 التواصل والدعم

- 🐛 الإبلاغ عن الأخطاء: استخدم GitHub Issues
- 💡 الاقتراحات: فتح Discussion جديد

## 🙏 شكر خاص

شكرًا لمجتمع Minecraft والمطورين الذين يدعمون هذا المشروع!

---

**ملاحظة:** هذا المشروع مستقل وغير مرتبط رسميًا بـ Minecraft أو Mojang Studios.
