# ETHIX Core — Al Rajhi Bank Rollout

**Customer:** Al Rajhi Bank (Saudi Arabia)
**Product:** ETHIX Core — Islamic Banking Core System
**Phase:** 2 — UAT + Go-Live
**Target Go-Live:** ~3 weeks
**Delivery Lead:** Yousef Al-Sabah
**Technical Lead:** Mariam Al-Fahd

Tracking Epic: [KAN-59](https://dib-test1.atlassian.net/browse/KAN-59)

## Modules

| Path | Purpose |
|---|---|
| `src/main/java/ws/its/ethix/core/payments` | SWIFT MT/MX + local ACH + Sarie |
| `src/main/java/ws/its/ethix/core/accounts` | Retail + corporate account management |
| `src/main/java/ws/its/ethix/core/kyc` | KYC data, UBO tracking, migration |
| `src/main/java/ws/its/ethix/core/statements` | PDF + email statement generation |
| `src/main/java/ws/its/ethix/integrations/sama` | SAMA regulatory reporting |
| `src/main/java/ws/its/ethix/integrations/bloomberg` | Forex rate feed |
| `src/main/java/ws/its/ethix/integrations/simah` | Credit bureau |
| `src/main/java/ws/its/ethix/islamic/murabaha` | Murabaha auto-approval engine |
| `src/main/java/ws/its/ethix/islamic/zakat` | Zakat calculation |
| `src/main/java/ws/its/ethix/islamic/profit` | Islamic profit distribution |
| `src/main/java/ws/its/ethix/regulatory` | SAMA reporting templates |
| `mobile/` | React Native customer app |

## Release process

- `main` — production-mirror; only release-ready code
- `release/2026.7-al-rajhi` — the Al Rajhi go-live release branch
- Feature branches: `feat/KAN-XX-slug` or `fix/KAN-XX-slug`
- All PRs must reference a Jira key in the title
- CODEOWNERS enforces review by module SME

## UAT status

- 47 test cases executed
- 3 open blockers (SWIFT MT103, KYC UBO migration, Arabic RTL PDF)
- 3 UAT defects logged in the last 3 days
- 2 stories release-ready
- Go-live: pending blocker resolution

## Team

| Role | Person |
|---|---|
| Delivery Lead | Yousef Al-Sabah |
| Technical Lead | Mariam Al-Fahd |
| Payments SME | Ahmed Al-Rashid |
| Islamic Products SME | Ali Al-Zahrani |
| Mobile Lead | Deepak Nair |
| Regulatory SME | Khalid Al-Mutairi |
| Al Rajhi UAT Lead | Nawaf Al-Harbi |
| Al Rajhi Compliance | Reem Al-Otaibi |
| Al Rajhi Sponsor | Faisal Al-Ghamdi |
