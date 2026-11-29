# Ibn Sino Academy

## AI Mentor ulash (bir marta)

1. **Cloudflare Worker**: dash.cloudflare.com → Workers & Pages → Create → Worker →
   nom bering (masalan `ibn-sino-ai`) → Deploy → Edit code → `cloudflare/worker.js`
   ichidagini to'liq qo'ying → Deploy.
2. **Kalit**: Worker → Settings → Variables and Secrets → Add → turi **Secret**,
   nomi `DIFY_KEY`, qiymati Dify API kaliti (`app-...`). Deploy.
3. **Manzil**: Worker manzilini nusxalang (`https://ibn-sino-ai.<siz>.workers.dev`).
4. **GitHub**: repo → Settings → Secrets and variables → Actions → **Variables** →
   New repository variable: nomi `AI_URL`, qiymati Worker manzili.
5. Actions → "APK yigish" → Run workflow. Yangi APK'da AI ishlaydi.

Dify'da (ixtiyoriy, lekin tavsiya): Orchestrate → Variables → `app_context`
(Paragraph) qo'shing va Instructions ichiga `{{app_context}}` yozing — shunda AI
ilovadagi maqolalardan foydalanadi.

> Dify kalitini hech qachon `index.html` yoki repoga yozmang — faqat Cloudflare Secret'da.
