# Ibn Sino Akademiyasi

Tibbiyot talabalari uchun ta'lim ilovasi: savollar banki, testlar, kartochkalar, AI Mentor.
Android (Capacitor) va veb. Faqat ta'lim uchun — tibbiy maslahat emas.

## Tuzilishi
| Papka | Nima |
|---|---|
| `src/index.html` | Sahifa qobig'i; qismlar shu yerga ulanadi |
| `src/core/` | Navigatsiya, tillar, boshlang'ich mavzu |
| `src/styles/` | Umumiy ranglar va uslublar |
| `src/features/` | Har bo'lim alohida: **onboarding** (kirish qismi), dashboard, quiz, practice, ai-mentor, settings, lectures |
| `assets/` | Ikonkalar |
| `design/` | Dizayn manbalari va do'kon rasmlari |
| `public/` | Manifest, maxfiylik siyosati |
| `tests/` | `unit/` (har push'da), `e2e/` (brauzer testi) |
| `scripts/` | Yig'ish va Android tayyorlash |
| `cloudflare/` | Server qismi |
| `docs/` | Play Market va reja |

## Ishlatish (Node 22+)
```bash
npm test         # tekshiruvlar (kutubxona o'rnatish shart emas)
npm run build    # www/index.html yig'iladi
```
**`www/` ni qo'lda tahrirlamang** — faqat `src/` ni o'zgartiring.

Yangi qism qo'shish: faylni yarating va `src/index.html` ichida `/* @include src/... */` bilan ulang.
Fayllar hozircha oddiy skriptlar bo'lib, tartibi muhim (global funksiyalar orqali bog'langan).

## GitHub Actions
- **Tekshiruv** — har push va PR.
- **APK (sinov uchun)** — telefonda sinash.
- **Play Market AAB** — qo'lda ishga tushiriladi, imzolangan `.aab` beradi.

Variables: `AI_URL` (bo'sh bo'lsa koddagi manzil ishlatiladi), `REPORT_URL`.
Secrets va Play Market qadamlari: [docs/PLAY_STORE.md](docs/PLAY_STORE.md).

## Litsenziya
Barcha huquqlar himoyalangan — [LICENSE](LICENSE).
