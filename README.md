# 🎹 Piano Vision - AI Hand Tracking Virtual Piano

ဒီ Project လေးကတော့ Computer Vision နည်းပညာကို အသုံးပြုထားတဲ့ **Virtual Piano** ဆော့ဖ်ဝဲတစ်ခု ဖြစ်ပါတယ်။ လက်ချောင်းတွေကို တိကျစွာ ဖမ်းယူနိုင်ဖို့ **Python (MediaPipe)** ကို အသုံးပြုထားပြီး၊ UI နဲ့ အသံပိုင်းဆိုင်ရာအတွက် **Java** ကို အသုံးပြုကာ **UDP Networking** ဖြင့် ချိတ်ဆက်ထားတဲ့ Hybrid System တစ်ခုဖြစ်ပါတယ်။

## ✨ လုပ်ဆောင်ချက်များ 

- 🎵 **Music Families:** C Major, G Major, A Minor စတဲ့ Scale တွေကို Dropdown ကနေ ရွေးချယ်ပြီး တီးခတ်နိုင်ပါတယ်။
- 🚀 **Real-time Performance:** Latency မရှိသလောက် နည်းပါးအောင် UDP protocol ကို သုံးထားပါတယ်။
- 🎹 **Visual Feedback:** လက်ချောင်းလေးတွေက "Trigger Line" ကို ဖြတ်လိုက်တာနဲ့ မျက်နှာပြင်မှာ မီးလင်းသွားပြီး သက်ဆိုင်ရာ Note အသံထွက်လာမှာပါ။

---

## 🛠 စနစ်အလုပ်လုပ်ပုံ 

ဒီ Project ကို အပိုင်း (၂) ပိုင်း ခွဲခြားထားပါတယ် -

1.  **Python (The Eye):** Webcam ကနေ ပုံရိပ်ကိုယူပြီး MediaPipe AI ကိုသုံးကာ လက်ချောင်းထိပ် (Fingertips) တွေကို ရှာဖွေပါတယ်။ ရလာတဲ့ Coordinates တွေကို JSON format ပြောင်းပြီး UDP Port `5005` ကနေတဆင့် Java ဆီကို ပို့ပေးပါတယ်။
2.  **Java (The Brain):** Python က ပို့လိုက်တဲ့ Data တွေကို လက်ခံပြီး မျက်နှာပြင် (UI) ပေါ်မှာ ပြသပေးပါတယ်။ လက်ချောင်းတွေက သတ်မှတ်ထားတဲ့ မျဉ်းကြောင်း (Line) အောက်ကို ရောက်သွားရင် သက်ဆိုင်ရာ စန္ဒရားအသံ file (`.wav`) ကို ချက်ချင်း ဖွင့်ပေးပါတယ်။

---

## 📋 Prerequisites

- **Java Development Kit (JDK):** Version 17 သို့မဟုတ် အထက်
- **IntelliJ IDEA** (Community Edition is fine)
- **Python:** Version 3.10+
- **Maven** (Dependency Management အတွက်)

